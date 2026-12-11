package androidx.media;

import p000.hr4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(hr4 hr4Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.mUsage = hr4Var.m4542f(audioAttributesImplBase.mUsage, 1);
        audioAttributesImplBase.mContentType = hr4Var.m4542f(audioAttributesImplBase.mContentType, 2);
        audioAttributesImplBase.mFlags = hr4Var.m4542f(audioAttributesImplBase.mFlags, 3);
        audioAttributesImplBase.mLegacyStream = hr4Var.m4542f(audioAttributesImplBase.mLegacyStream, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, hr4 hr4Var) {
        hr4Var.getClass();
        hr4Var.m4546j(audioAttributesImplBase.mUsage, 1);
        hr4Var.m4546j(audioAttributesImplBase.mContentType, 2);
        hr4Var.m4546j(audioAttributesImplBase.mFlags, 3);
        hr4Var.m4546j(audioAttributesImplBase.mLegacyStream, 4);
    }
}
