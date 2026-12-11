package androidx.media;

import p000.hr4;
import p000.jr4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(hr4 hr4Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        jr4 jr4VarM4544h = audioAttributesCompat.mImpl;
        if (hr4Var.mo4541e(1)) {
            jr4VarM4544h = hr4Var.m4544h();
        }
        audioAttributesCompat.mImpl = (AudioAttributesImpl) jr4VarM4544h;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, hr4 hr4Var) {
        hr4Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.mImpl;
        hr4Var.mo4545i(1);
        hr4Var.m4548l(audioAttributesImpl);
    }
}
