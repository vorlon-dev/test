package androidx.media;

import android.media.AudioAttributes;
import p000.hr4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(hr4 hr4Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.mAudioAttributes = (AudioAttributes) hr4Var.m4543g(audioAttributesImplApi26.mAudioAttributes, 1);
        audioAttributesImplApi26.mLegacyStreamType = hr4Var.m4542f(audioAttributesImplApi26.mLegacyStreamType, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, hr4 hr4Var) {
        hr4Var.getClass();
        hr4Var.m4547k(audioAttributesImplApi26.mAudioAttributes, 1);
        hr4Var.m4546j(audioAttributesImplApi26.mLegacyStreamType, 2);
    }
}
