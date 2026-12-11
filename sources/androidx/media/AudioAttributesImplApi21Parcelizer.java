package androidx.media;

import android.media.AudioAttributes;
import p000.hr4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(hr4 hr4Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.mAudioAttributes = (AudioAttributes) hr4Var.m4543g(audioAttributesImplApi21.mAudioAttributes, 1);
        audioAttributesImplApi21.mLegacyStreamType = hr4Var.m4542f(audioAttributesImplApi21.mLegacyStreamType, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, hr4 hr4Var) {
        hr4Var.getClass();
        hr4Var.m4547k(audioAttributesImplApi21.mAudioAttributes, 1);
        hr4Var.m4546j(audioAttributesImplApi21.mLegacyStreamType, 2);
    }
}
