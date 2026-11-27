/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.features.module.modules.visuals;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.Vec3;
import plume.client.config.values.BindMode;
import plume.client.config.values.BooleanValue;
import plume.client.config.values.BooleanMapValue;
import plume.client.config.values.NumberValue;
import plume.client.events.EventHandler;
import plume.client.events.impl.GameTickEvent;
import plume.client.events.impl.LightmapModifyEvent;
import plume.client.features.module.Module;
import plume.client.features.module.ModuleCategory;
import plume.client.features.module.ModuleInfo;
import plume.client.features.module.Notifier;
import plume.client.features.module.Modules;
import plume.client.util.entity.FreecamEntity;

import java.util.Map;

//todo Description
@ModuleInfo(id = "freecam", displayName = "Freecam", aliases = {"camera", "spectator"}, category = ModuleCategory.VISUALS)
public class Freecam extends Module {

    private static final String SETTING_TOGGLES = "toggles";
    private static final String SETTING_HORIZONTAL_SPEED = "horizontal_speed";
    private static final String SETTING_VERTICAL_SPEED = "vertical_speed";
    private static final String SETTING_CHUNK_DISTANCE = "chunk_distance";
    private static final float SCROLL_FACTOR = 1.2f;
    private static final int CHUNK_CAP = 32;
    private static final String SETTING_TOGGLE_INPUT = "toggle_input";
    private static final Input NO_INPUT = new Input(false, false, false, false, false, false, false);
    private final BooleanMapValue toggles = group(
            "freecamToggles",
            SETTING_TOGGLES,
            Map.of(
                    "Allow interact", false,
                    "Render hand", false,
                    "Disable on damage", true,
                    "Use FullBright", false
            )
    );
    private final NumberValue<Double> horizontalSpeed =
            num("horizontalSpeed", SETTING_HORIZONTAL_SPEED, 0.8, 0.1, 5.0);
    private final NumberValue<Double> verticalSpeed =
            num("verticalSpeed", SETTING_VERTICAL_SPEED, 0.8, 0.1, 5.0);
    private final NumberValue<Integer> chunkDistance =
            num("freecamChunkDistance", SETTING_CHUNK_DISTANCE, 12, 2, CHUNK_CAP);
    private final BooleanValue smoothing = bool("freecamSmoothing", "smoothing", true);
    private final BooleanValue showOwnBody = bool("freecamShowOwnBody", "show_own_body", true);
    private final BooleanValue showHands = bool("freecamShowHands", "show_hands", true);
    private final BooleanValue bodyUsesMovementKeys = bool("freecamBodyUsesMovementKeys", "body_uses_movement_keys", false);
    private final BooleanValue keepWalking = bool("freecamKeepWalking", "keep_walking", true);
    private final BooleanValue scrollSpeed = bool("freecamScrollSpeed", "scroll_speed", true);
    private final BooleanValue scrollResets =
            visibleWhen(bool("freecamScrollResets", "reset_scroll_speed", true), scrollSpeed::get);
    public CameraType prevPerspective;
    public FreecamEntity camEntity;

    public float camYaw;
    public float camPitch;

    public Vec3 camPos = Vec3.ZERO;
    public Vec3 camPosPrev = Vec3.ZERO;
    private boolean cameraInput = true;
    private double scrolled = 1.0;
    private Input capturedBodyInput;
    private int bodyInputLearnTicks;
    private ChunkPos chunkFocus;
    private int chunkRadius = -1;

    {
        setDefaultBind("F4");
        action(SETTING_TOGGLE_INPUT, "H", BindMode.PRESS).hudToggle(() -> !cameraInput);
    }

    public boolean isCameraInput() {
        return cameraInput;
    }


    @Override
    public void onEnable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            toggle();
            return;
        }

        scrolled = 1.0;
        prevPerspective = mc.options.getCameraType();
        mc.options.setCameraType(CameraType.FIRST_PERSON);

        camYaw = mc.player.getYRot();
        camPitch = mc.player.getXRot();

        camPos = new Vec3(mc.player.getX(), mc.player.getEyeY(), mc.player.getZ());
        camPosPrev = camPos;
        capturedBodyInput = mc.player.input == null ? NO_INPUT : mc.player.input.keyPresses;
        bodyInputLearnTicks = 40;

        camEntity = new FreecamEntity(mc.level);
        syncCameraEntity(camPos, camPos);
        mc.setCameraEntity(camEntity);
        updateChunkView(mc);
    }

    @Override
    public void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        scrolled = 1.0;
        if (prevPerspective != null) {
            mc.options.setCameraType(prevPerspective);
        }
        if (mc.player != null && mc.getCameraEntity() == camEntity) {
            mc.setCameraEntity(mc.player);
        }
        restoreChunkView(mc);
        camEntity = null;
        capturedBodyInput = null;
        bodyInputLearnTicks = 0;
    }

    @EventHandler
    private void onGameTick(GameTickEvent event) {
        if (isActionPressedOnce(SETTING_TOGGLE_INPUT)) {
            cameraInput = !cameraInput;
            notifyInputMode(cameraInput);
        }
        tickCameraMovement();
    }

    private void notifyInputMode(boolean cameraInput) {
        String msg = cameraInput
                ? "Freecam input: Camera"
                : "Freecam input: Player";

        Notifier.info(msg);
    }

    public boolean allowInteract() {
        return isEnabled() && toggles.get("Allow interact");
    }

    public boolean renderHand() {
        return toggles.get("Render hand");
    }

    public boolean disableOnDamage() {
        return toggles.get("Disable on damage");
    }

    public boolean useFullBright() {
        return isEnabled() && toggles.get("Use FullBright");
    }

    public boolean showOwnBody() {
        return isEnabled() && showOwnBody.get();
    }

    public boolean showHands() {
        return isEnabled() && showHands.get();
    }

    public boolean keepWalking() {
        return isEnabled() && keepWalking.get();
    }

    public boolean bodyUsesMovementKeys() {
        return isEnabled() && bodyUsesMovementKeys.get();
    }

    public Input getBodyInput(Input currentInput) {
        if (!isEnabled() || !cameraInput) {
            return currentInput == null ? NO_INPUT : currentInput;
        }
        if (bodyUsesMovementKeys.get()) {
            return currentInput == null ? NO_INPUT : currentInput;
        }
        return keepWalking.get() && capturedBodyInput != null ? capturedBodyInput : NO_INPUT;
    }

    public void learnBodyInput(Input currentInput) {
        if (!isEnabled() || !cameraInput || !keepWalking.get() || bodyUsesMovementKeys.get()
                || bodyInputLearnTicks <= 0 || currentInput == null) {
            return;
        }

        Input previous = capturedBodyInput == null ? NO_INPUT : capturedBodyInput;
        capturedBodyInput = new Input(
                previous.forward() || currentInput.forward(),
                previous.backward() || currentInput.backward(),
                previous.left() || currentInput.left(),
                previous.right() || currentInput.right(),
                previous.jump() || currentInput.jump(),
                previous.shift() || currentInput.shift(),
                previous.sprint() || currentInput.sprint()
        );
        bodyInputLearnTicks--;
    }

    public boolean hasBodyMovementInput(Input currentInput) {
        Input input = getBodyInput(currentInput);
        return input.forward() || input.backward() || input.left() || input.right();
    }

    @EventHandler
    private void onLightmapState(LightmapModifyEvent event) {
        if (useFullBright()) {
            event.raiseMinimumLight(1.0f);
        }
    }

    private void tickCameraMovement() {
        if (camEntity == null) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.options == null) return;

        camPosPrev = camPos;
        if (!cameraInput) {
            syncCameraEntity(camPos, camPosPrev);
            updateChunkView(mc);
            return;
        }

        var o = mc.options;

        double forward = 0;
        double strafe = 0;
        double vertical = 0;

        if (o.keyUp.isDown()) forward += 1;
        if (o.keyDown.isDown()) forward -= 1;

        if (o.keyLeft.isDown()) strafe += 1;
        if (o.keyRight.isDown()) strafe -= 1;

        if (o.keyJump.isDown()) vertical += 1;
        if (o.keyShift.isDown()) vertical -= 1;

        if (forward == 0 && strafe == 0 && vertical == 0) {
            syncCameraEntity(camPos, camPosPrev);
            updateChunkView(mc);
            return;
        }

        double yawRad = Math.toRadians(camYaw);

        Vec3 forwardVec = new Vec3(
                -Math.sin(yawRad),
                0,
                Math.cos(yawRad)
        );

        Vec3 rightVec = new Vec3(
                Math.cos(yawRad),
                0,
                Math.sin(yawRad)
        );

        Vec3 move = Vec3.ZERO
                .add(forwardVec.scale(forward))
                .add(rightVec.scale(strafe));

        if (move.lengthSqr() != 0) {
            double speed = effectiveHorizontalSpeed();
            if (o.keySprint.isDown()) speed *= 2.0;
            move = move.normalize().scale(speed);
        }

        move = move.add(0, vertical * effectiveVerticalSpeed(), 0);

        camPos = camPos.add(move);
        syncCameraEntity(camPos, camPosPrev);
        updateChunkView(mc);
    }

    public Vec3 getCameraPos(float tickDelta) {
        float t = Mth.clamp(tickDelta, 0.0f, 1.0f);
        return new Vec3(
                Mth.lerp(t, camPosPrev.x, camPos.x),
                Mth.lerp(t, camPosPrev.y, camPos.y),
                Mth.lerp(t, camPosPrev.z, camPos.z)
        );
    }

    public void syncCameraEntity(Vec3 current, Vec3 previous) {
        if (camEntity == null) return;

        camEntity.xo = previous.x;
        camEntity.yo = previous.y;
        camEntity.zo = previous.z;
        camEntity.xOld = previous.x;
        camEntity.yOld = previous.y;
        camEntity.zOld = previous.z;
        camEntity.absSnapTo(current.x, current.y, current.z);
        camEntity.setYRot(camYaw);
        camEntity.setXRot(camPitch);
        camEntity.setDeltaMovement(Vec3.ZERO);
    }

    public double hSpeed() {
        return horizontalSpeed.get();
    }

    public double vSpeed() {
        return verticalSpeed.get();
    }

    private double effectiveHorizontalSpeed() {
        double speed = horizontalSpeed.get();
        if (scrollResets.get()) {
            speed *= scrolled;
        }
        if (smoothing.get()) {
            speed *= 0.5;
        }
        return speed;
    }

    private double effectiveVerticalSpeed() {
        double speed = verticalSpeed.get();
        if (scrollResets.get()) {
            speed *= scrolled;
        }
        if (smoothing.get()) {
            speed *= 0.5;
        }
        return speed;
    }

    private void updateChunkView(Minecraft mc) {
        if (mc.level == null || mc.player == null) {
            return;
        }

        ClientChunkCache chunks = mc.level.getChunkSource();
        ChunkPos cameraChunk = new ChunkPos(Mth.floor(camPos.x) >> 4, Mth.floor(camPos.z) >> 4);
        ChunkPos playerChunk = mc.player.chunkPosition();
        int span = Math.max(Math.abs(cameraChunk.x() - playerChunk.x()), Math.abs(cameraChunk.z() - playerChunk.z()));
        int preferredDistance = Mth.clamp(chunkDistance.get(), 2, CHUNK_CAP);
        ChunkPos nextFocus = span > preferredDistance
                ? new ChunkPos(
                        playerChunk.x() + (cameraChunk.x() - playerChunk.x()) / 2,
                        playerChunk.z() + (cameraChunk.z() - playerChunk.z()) / 2
                )
                : cameraChunk;
        int requiredRadius = Mth.clamp(Math.max(preferredDistance, span / 2 + 3), 2, CHUNK_CAP);

        if (requiredRadius != chunkRadius) {
            chunks.updateViewRadius(requiredRadius);
            chunkRadius = requiredRadius;
        }
        if (!nextFocus.equals(chunkFocus)) {
            chunks.updateViewCenter(nextFocus.x(), nextFocus.z());
            chunkFocus = nextFocus;
            if (mc.levelRenderer != null) {
                mc.levelRenderer.clearVisibleSections();
            }
        }
    }

    private void restoreChunkView(Minecraft mc) {
        chunkFocus = null;
        chunkRadius = -1;
        if (mc.level == null) {
            return;
        }

        ClientChunkCache chunks = mc.level.getChunkSource();
        if (mc.player != null) {
            ChunkPos playerChunk = mc.player.chunkPosition();
            chunks.updateViewCenter(playerChunk.x(), playerChunk.z());
        }
        chunks.updateViewRadius(mc.options.renderDistance().get());
        if (mc.levelRenderer != null) {
            mc.levelRenderer.clearVisibleSections();
        }
    }

    public static boolean scroll(double amount) {
        Freecam freecam = Modules.get(Freecam.class);
        if (freecam == null || !freecam.isEnabled() || !freecam.scrollSpeed.get() || amount == 0.0) {
            return false;
        }

        double factor = amount > 0.0 ? SCROLL_FACTOR : 1.0 / SCROLL_FACTOR;
        if (freecam.scrollResets.get()) {
            freecam.scrolled = Mth.clamp(
                    freecam.scrolled * factor,
                    freecam.horizontalSpeed.getMin() / freecam.horizontalSpeed.get(),
                    freecam.horizontalSpeed.getMax() / freecam.horizontalSpeed.get()
            );
        } else {
            freecam.horizontalSpeed.set(Mth.clamp(
                    freecam.horizontalSpeed.get() * factor,
                    freecam.horizontalSpeed.getMin(),
                    freecam.horizontalSpeed.getMax()
            ));
            freecam.verticalSpeed.set(Mth.clamp(
                    freecam.verticalSpeed.get() * factor,
                    freecam.verticalSpeed.getMin(),
                    freecam.verticalSpeed.getMax()
            ));
        }
        return true;
    }

    public void turn(double deltaYaw, double deltaPitch) {
        camYaw += (float) (deltaYaw * 0.15);
        camPitch = Mth.clamp(camPitch + (float) (deltaPitch * 0.15), -90.0f, 90.0f);
    }

}
