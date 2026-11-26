/*
 * This file is part of the Plume Client distribution.
 * Copyright (c) 2026 pivosos2007.
 *
 * Licensed under the GNU General Public License v3.0.
 */

package plume.client.util.wav;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.openal.AL10;
import org.lwjgl.openal.ALCCapabilities;
import plume.client.util.logging.DebugLog;

import java.io.InputStream;

/**
 * Minimal WAV sound engine that uses Minecraft's OpenAL context.
 * Must be called from a thread where the context is current (render thread).
 */
public final class CustomSoundEngine {

    private static final CustomSoundEngine INSTANCE = new CustomSoundEngine();

    private final WavBufferCache bufferCache = new WavBufferCache();
    private final SourcePool sourcePool = new SourcePool(24);

    private float masterGain = 1.0f;
    private volatile Boolean openAlAvailable;
    private boolean loggedUnavailable;

    private CustomSoundEngine() {
    }

    public static CustomSoundEngine get() {
        return INSTANCE;
    }

    /**
     * True when Minecraft actually initialized an OpenAL context. On machines
     * without a usable audio device the context is never created, and any AL10
     * call would throw during OpenAL class initialization, so sounds are
     * skipped instead of crashing the caller (e.g. opening the ClickGUI).
     */
    private boolean isOpenAlAvailable() {
        Boolean cached = openAlAvailable;
        if (cached == null) {
            try {
                ALCCapabilities capabilities = org.lwjgl.openal.ALC.getCapabilities();
                cached = capabilities != null && capabilities.OpenALC10;
            } catch (Throwable t) {
                cached = false;
            }
            openAlAvailable = cached;
        }
        if (!cached && !loggedUnavailable) {
            loggedUnavailable = true;
            DebugLog.warn("OpenAL unavailable: custom wav sounds are disabled");
        }
        return cached;
    }

    public void setMasterGain(double gain) {
        masterGain = (float) Math.max(0f, gain);
    }

    public void play(Identifier id, double gain, double pitch, boolean loop, boolean relative) {
        if (!isOpenAlAvailable()) return;
        try {
            int buffer = ensureBuffer(id);
            if (buffer == 0) return;

            int src = sourcePool.acquire();
            if (src == 0) {
                DebugLog.warn("No free OpenAL source for %s", id);
                return;
            }

            AL10.alSourcei(src, AL10.AL_BUFFER, buffer);
            AL10.alSourcef(src, AL10.AL_GAIN, masterGain * (float) gain);
            AL10.alSourcef(src, AL10.AL_PITCH, (float) pitch);
            AL10.alSourcei(src, AL10.AL_LOOPING, loop ? AL10.AL_TRUE : AL10.AL_FALSE);
            AL10.alSourcei(src, AL10.AL_SOURCE_RELATIVE, relative ? AL10.AL_TRUE : AL10.AL_FALSE);
            AL10.alSource3f(src, AL10.AL_POSITION, 0f, 0f, 0f);
            AL10.alSourcePlay(src);
        } catch (Throwable t) {
            DebugLog.error("Failed to play wav %s", t, id);
        }
    }


    private int ensureBuffer(Identifier id) throws Exception {
        int existing = bufferCache.get(id.toString());
        if (existing != 0) return existing;

        InputStream is = getResourceStream(id);
        if (is == null) {
            DebugLog.warn("WAV not found: %s", id);
            return 0;
        }
        try (is) {
            return bufferCache.load(id.toString(), is);
        }
    }


    private InputStream getResourceStream(Identifier id) {
        return Minecraft.getInstance()
                .getResourceManager()
                .getResource(id)
                .map(r -> {
                    try {
                        return r.open();
                    } catch (Exception e) {
                        return null;
                    }
                })
                .orElse(null);
    }

    /**
     * Should be called when audio resets.
     */
    public void reset() {
        if (!isOpenAlAvailable()) return;
        sourcePool.stopAll();
        sourcePool.clear();
        bufferCache.clear();
    }
}
