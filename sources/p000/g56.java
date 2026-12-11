package p000;

import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g56 {

    /* JADX INFO: renamed from: a */
    public static final mw0 f5649a = new mw0(7);

    /* JADX INFO: renamed from: a */
    public static byte[] m4056a(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) f5649a.get()).nextBytes(bArr);
        return bArr;
    }
}
