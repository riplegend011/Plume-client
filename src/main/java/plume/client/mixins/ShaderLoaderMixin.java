/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import com.google.common.collect.ImmutableMap;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.shaders.ShaderType;
import net.minecraft.client.renderer.PostChainConfig;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import plume.client.mixins.accessors.ShaderLoaderDefinitionsAccessor;
import plume.client.mixins.accessors.ShaderSourceKeyAccessor;
import plume.client.render.engine.shader.PlumeShaderSources;
import plume.client.render.iris.IrisCompatibilityGuards;
import plume.client.util.logging.DebugLog;
import plume.client.util.resources.RenderResourceReadiness;
import plume.client.util.resources.ResourceReloadHooks;

import java.util.Map;

import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import java.util.Map;

@Mixin(ShaderManager.class)
public abstract class ShaderLoaderMixin {
    @Unique
    private static final Identifier PLUME_ENTITY_VERTEX = Identifier.fromNamespaceAndPath("plume", "shaders/core/entity_dither.vsh");
    @Unique
    private static final Identifier PLUME_ENTITY_FRAGMENT = Identifier.fromNamespaceAndPath("plume", "shaders/core/entity_dither.fsh");
    @Unique
    private static final Identifier VANILLA_ENTITY_ID = Identifier.withDefaultNamespace("core/entity");
    @Unique
    private static boolean plume$loggedEntityOverride;
    @Unique
    private static boolean plume$loggedExtendedShaderSources;
    @Unique
    private static Constructor<?> plume$shaderSourceKeyConstructor;

    @Unique
    private static boolean plume$addExtendedShaderSources(ResourceManager resourceManager, Map<Object, String> shaderSources) {
        Map<Identifier, Resource> resources = resourceManager.listResources("shaders", PlumeShaderSources::isPlumeExtendedSource);
        if (resources.isEmpty()) {
            return false;
        }

        int added = 0;
        for (Map.Entry<Identifier, Resource> entry : resources.entrySet()) {
            Identifier resourceId = entry.getKey();
            ShaderType type = PlumeShaderSources.typeByLocation(resourceId);
            if (type == null) continue;

            String source = PlumeShaderSources.load(resourceManager, resourceId, entry.getValue());
            shaderSources.put(plume$newShaderSourceKey(resourceId, type), source);
            added++;

            Identifier canonicalId = PlumeShaderSources.canonicalShaderId(resourceId);
            if (!canonicalId.equals(resourceId)) {
                shaderSources.put(plume$newShaderSourceKey(canonicalId, type), source);
                added++;
            }
        }

        if (added > 0 && !plume$loggedExtendedShaderSources) {
            plume$loggedExtendedShaderSources = true;
            DebugLog.renderThread("[ShaderSource] registered Plume .vert/.frag sources in ShaderManager: " + added + " keys");
        }
        return added > 0;
    }

    @Unique
    private static boolean plume$allowVanillaEntityShaderOverride() {
        if (IrisCompatibilityGuards.suppressPlumeTerrainShaderOverrides()) {
            return false;
        }

        return true;
    }

    @Unique
    private static boolean plume$applyEntityOverride(ResourceManager resourceManager, Map<Object, String> shaderSources) {
        String entityFragmentSrc = plume$loadShaderSource(resourceManager, PLUME_ENTITY_FRAGMENT);
        String entityVertexSrc = plume$loadShaderSource(resourceManager, PLUME_ENTITY_VERTEX);
        if (((entityFragmentSrc == null || entityFragmentSrc.isEmpty()) || (entityVertexSrc == null || entityVertexSrc.isEmpty())) && !plume$loggedEntityOverride) {
            plume$loggedEntityOverride = true;
            DebugLog.warn("[ShaderOverride] entity fade override skipped: plume entity_dither shader missing");
        }

        if ((entityFragmentSrc == null || entityFragmentSrc.isEmpty()) || (entityVertexSrc == null || entityVertexSrc.isEmpty())) {
            return false;
        }

        boolean entityFragmentChanged = false;
        boolean entityVertexChanged = false;

        for (Map.Entry<Object, String> entry : shaderSources.entrySet()) {
            Object key = entry.getKey();
            if (entityVertexSrc != null && !entityVertexSrc.isEmpty() && plume$isEntityVertexKey(key)) {
                entry.setValue(entityVertexSrc);
                entityVertexChanged = true;
                continue;
            }
            if (entityFragmentSrc != null && !entityFragmentSrc.isEmpty() && plume$isEntityFragmentKey(key)) {
                entry.setValue(entityFragmentSrc);
                entityFragmentChanged = true;
            }
        }

        if ((!entityFragmentChanged || !entityVertexChanged) && !plume$loggedEntityOverride) {
            plume$loggedEntityOverride = true;
            DebugLog.warn("[ShaderOverride] entity fade override skipped: entity shader key not found");
        }

        if (entityFragmentChanged && entityVertexChanged && !plume$loggedEntityOverride) {
            plume$loggedEntityOverride = true;
            DebugLog.renderThread("[ShaderOverride] override applied: core/entity -> plume entity_dither");
        }

        return entityFragmentChanged || entityVertexChanged;
    }

    @Unique
    private static boolean plume$isEntityFragmentKey(Object key) {
        if (!(key instanceof ShaderSourceKeyAccessor accessor)) return false;
        return VANILLA_ENTITY_ID.equals(accessor.plume$getId()) && accessor.plume$getType() == ShaderType.FRAGMENT;
    }

    @Unique
    private static boolean plume$isEntityVertexKey(Object key) {
        if (!(key instanceof ShaderSourceKeyAccessor accessor)) return false;
        return VANILLA_ENTITY_ID.equals(accessor.plume$getId()) && accessor.plume$getType() == ShaderType.VERTEX;
    }

    @Unique
    private static String plume$loadShaderSource(ResourceManager resourceManager, Identifier id) {
        try {
            return PlumeShaderSources.load(resourceManager, id);
        } catch (Exception e) {
            DebugLog.error("[ShaderOverride] read shader override failed: " + id, e);
            return null;
        }
    }

    @Unique
    private static Object plume$newShaderSourceKey(Identifier id, ShaderType type) {
        try {
            if (plume$shaderSourceKeyConstructor == null) {
                Class<?> keyClass = Class.forName("net.minecraft.client.renderer.ShaderManager$ShaderSourceKey");
                Constructor<?> constructor = keyClass.getDeclaredConstructor(Identifier.class, ShaderType.class);
                constructor.setAccessible(true);
                plume$shaderSourceKeyConstructor = constructor;
            }
            return plume$shaderSourceKeyConstructor.newInstance(id, type);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to create ShaderManager shader source key for " + type + " " + id, e);
        }
    }

    @Inject(method = "apply", at = @At("HEAD"))
    private void plume$beforeShaderReload(ShaderManager.Configs definitions,
                                              ResourceManager resourceManager,
                                              ProfilerFiller profiler,
                                              CallbackInfo ci) {
        RenderResourceReadiness.markReloading("shader reload");
    }

    @Inject(method = "apply", at = @At("TAIL"))
    private void plume$afterShaderReload(ShaderManager.Configs definitions,
                                             ResourceManager resourceManager,
                                             ProfilerFiller profiler,
                                             CallbackInfo ci) {
        ResourceReloadHooks.onReload(resourceManager);
    }

    /**
     * Vanilla's prepare() pre-processes every shader file in every namespace and lets a single
     * unresolvable #moj_import kill the entire resource reload (which Minecraft then retries in a
     * loop, clearing GPU caches each pass — visible as constant UI flicker). Guard the per-file
     * load so a broken shader source is skipped with a log line instead of failing the reload.
     */
    @WrapOperation(
            method = "prepare",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/ShaderManager;loadShader(Lnet/minecraft/resources/Identifier;Lnet/minecraft/server/packs/resources/Resource;Lcom/mojang/blaze3d/shaders/ShaderType;Ljava/util/Map;Lcom/google/common/collect/ImmutableMap$Builder;)V"
            )
    )
    private static void plume$guardShaderSourceLoad(Identifier id, Resource resource, ShaderType type,
                                                    Map<Identifier, Resource> files,
                                                    ImmutableMap.Builder<Object, String> builder,
                                                    Operation<Void> original) {
        try {
            original.call(id, resource, type, files, builder);
        } catch (Throwable t) {
            DebugLog.error("[ShaderGuard] Skipping shader source that failed to preprocess: " + id, t);
        }
    }

    @ModifyReturnValue(method = "prepare", at = @At("RETURN"))
    private ShaderManager.Configs plume$extendShaderSources(ShaderManager.Configs definitions,
                                                                ResourceManager resourceManager,
                                                                ProfilerFiller profiler) {
        ShaderLoaderDefinitionsAccessor accessor = (ShaderLoaderDefinitionsAccessor) (Object) definitions;
        Map<?, String> shaderSources = accessor.plume$getShaderSources();
        Map<Object, String> replaced = new LinkedHashMap<>(shaderSources.size() + 64);
        replaced.putAll(shaderSources);

        boolean changed = plume$addExtendedShaderSources(resourceManager, replaced);
        if (plume$allowVanillaEntityShaderOverride()) {
            changed |= plume$applyEntityOverride(resourceManager, replaced);
        }

        if (!changed) {
            return definitions;
        }

        Map<Identifier, PostChainConfig> postChains = accessor.plume$getPostChains();
        @SuppressWarnings({"rawtypes", "unchecked"})
        ShaderManager.Configs updated = new ShaderManager.Configs((Map) replaced, postChains);
        return updated;
    }
}
