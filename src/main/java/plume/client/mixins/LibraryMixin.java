/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.mixins;

import com.mojang.blaze3d.audio.DeviceList;
import com.mojang.blaze3d.audio.Library;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import plume.client.util.wav.CustomSoundEngine;

/**
 * Hooks into Minecraft SoundEngine lifecycle to reset our WAV caches
 * when audio is (re)initialized or closed.
 */
@Mixin(Library.class)
public class LibraryMixin {
    @Inject(method = "init", at = @At("RETURN"))
    private void plume$resetOnInit(@Nullable String deviceSpecifier, DeviceList deviceList, boolean directionalAudio, CallbackInfo ci) {
        CustomSoundEngine.get().reset();
    }

    @Inject(method = "cleanup", at = @At("HEAD"))
    private void plume$resetOnClose(CallbackInfo ci) {
        CustomSoundEngine.get().reset();
    }
}



