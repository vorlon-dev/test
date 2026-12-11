package com.zen.music.zenmusic.dsp.controller;

import androidx.media3.common.audio.AudioProcessor;
import com.zen.music.zenmusic.dsp.audio.AutomixDuckAudioProcessor;
import com.zen.music.zenmusic.dsp.audio.CustomEqualizerAudioProcessor;
import com.zen.music.zenmusic.dsp.audio.StereoWidenerAudioProcessor;
import com.zen.music.zenmusic.dsp.core.models.SavedEQProfile;
import java.util.List;
import p000.c64;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface DspController {
    void addAudioProcessor(CustomEqualizerAudioProcessor customEqualizerAudioProcessor);

    void addDuckProcessor(AutomixDuckAudioProcessor automixDuckAudioProcessor);

    void addStereoWidener(StereoWidenerAudioProcessor stereoWidenerAudioProcessor);

    /* JADX INFO: renamed from: applyProfile-IoAF18A, reason: not valid java name */
    Object mo12155applyProfileIoAF18A(SavedEQProfile savedEQProfile);

    PlayerDspProcessors createProcessors();

    void disable();

    void disableEqualizer();

    c64 getActiveProfile();

    List<AudioProcessor> getAudioProcessors();

    c64 getStereoWidth();

    c64 isEnabled();

    boolean isInitialized();

    void release();

    void releaseProcessors(PlayerDspProcessors playerDspProcessors);

    void removeAudioProcessor(CustomEqualizerAudioProcessor customEqualizerAudioProcessor);

    void removeDuckProcessor(AutomixDuckAudioProcessor automixDuckAudioProcessor);

    void removeStereoWidener(StereoWidenerAudioProcessor stereoWidenerAudioProcessor);

    void setAutoMixDuck(float f);

    void setStereoWidth(float f);
}
