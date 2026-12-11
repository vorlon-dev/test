package com.zen.music.zenmusic.dsp.controller;

import androidx.media3.common.audio.AudioProcessor;
import com.zen.music.zenmusic.dsp.audio.AutomixDuckAudioProcessor;
import com.zen.music.zenmusic.dsp.audio.CustomEqualizerAudioProcessor;
import com.zen.music.zenmusic.dsp.audio.StereoWidenerAudioProcessor;
import java.util.List;
import p000.i10;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PlayerDspProcessors {
    private final AutomixDuckAudioProcessor duckProcessor;
    private final CustomEqualizerAudioProcessor equalizer;
    private final StereoWidenerAudioProcessor stereoWidener;

    public PlayerDspProcessors(CustomEqualizerAudioProcessor customEqualizerAudioProcessor, AutomixDuckAudioProcessor automixDuckAudioProcessor, StereoWidenerAudioProcessor stereoWidenerAudioProcessor) {
        customEqualizerAudioProcessor.getClass();
        automixDuckAudioProcessor.getClass();
        stereoWidenerAudioProcessor.getClass();
        this.equalizer = customEqualizerAudioProcessor;
        this.duckProcessor = automixDuckAudioProcessor;
        this.stereoWidener = stereoWidenerAudioProcessor;
    }

    public static /* synthetic */ PlayerDspProcessors copy$default(PlayerDspProcessors playerDspProcessors, CustomEqualizerAudioProcessor customEqualizerAudioProcessor, AutomixDuckAudioProcessor automixDuckAudioProcessor, StereoWidenerAudioProcessor stereoWidenerAudioProcessor, int i, Object obj) {
        if ((i & 1) != 0) {
            customEqualizerAudioProcessor = playerDspProcessors.equalizer;
        }
        if ((i & 2) != 0) {
            automixDuckAudioProcessor = playerDspProcessors.duckProcessor;
        }
        if ((i & 4) != 0) {
            stereoWidenerAudioProcessor = playerDspProcessors.stereoWidener;
        }
        return playerDspProcessors.copy(customEqualizerAudioProcessor, automixDuckAudioProcessor, stereoWidenerAudioProcessor);
    }

    public final List<AudioProcessor> asList() {
        return i10.m4763p0(this.equalizer, this.duckProcessor, this.stereoWidener);
    }

    public final CustomEqualizerAudioProcessor component1() {
        return this.equalizer;
    }

    public final AutomixDuckAudioProcessor component2() {
        return this.duckProcessor;
    }

    public final StereoWidenerAudioProcessor component3() {
        return this.stereoWidener;
    }

    public final PlayerDspProcessors copy(CustomEqualizerAudioProcessor customEqualizerAudioProcessor, AutomixDuckAudioProcessor automixDuckAudioProcessor, StereoWidenerAudioProcessor stereoWidenerAudioProcessor) {
        customEqualizerAudioProcessor.getClass();
        automixDuckAudioProcessor.getClass();
        stereoWidenerAudioProcessor.getClass();
        return new PlayerDspProcessors(customEqualizerAudioProcessor, automixDuckAudioProcessor, stereoWidenerAudioProcessor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerDspProcessors)) {
            return false;
        }
        PlayerDspProcessors playerDspProcessors = (PlayerDspProcessors) obj;
        return nz1.m7903b(this.equalizer, playerDspProcessors.equalizer) && nz1.m7903b(this.duckProcessor, playerDspProcessors.duckProcessor) && nz1.m7903b(this.stereoWidener, playerDspProcessors.stereoWidener);
    }

    public final AutomixDuckAudioProcessor getDuckProcessor() {
        return this.duckProcessor;
    }

    public final CustomEqualizerAudioProcessor getEqualizer() {
        return this.equalizer;
    }

    public final StereoWidenerAudioProcessor getStereoWidener() {
        return this.stereoWidener;
    }

    public int hashCode() {
        return this.stereoWidener.hashCode() + ((this.duckProcessor.hashCode() + (this.equalizer.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "PlayerDspProcessors(equalizer=" + this.equalizer + ", duckProcessor=" + this.duckProcessor + ", stereoWidener=" + this.stereoWidener + ")";
    }
}
