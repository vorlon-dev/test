package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ng6 implements bl5 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f11148d = new byte[16];

    /* JADX INFO: renamed from: e */
    public static final byte[] f11149e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: f */
    public static final mw0 f11150f = new mw0(13);

    /* JADX INFO: renamed from: a */
    public final i76 f11151a;

    /* JADX INFO: renamed from: b */
    public final byte[] f11152b;

    /* JADX INFO: renamed from: c */
    public final byte[] f11153c;

    public ng6(byte[] bArr, e75 e75Var) throws GeneralSecurityException {
        if (!vc4.m10652e(1)) {
            nl5.m7797e("Can not use AES-SIV in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32 && bArr.length != 64) {
            throw new InvalidKeyException(vc4.m10662o(bArr.length, "invalid key size: ", " bytes; key must have 32 or 64 bytes"));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
        this.f11152b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
        this.f11151a = ym4.m11684Q(h76.m4442D0(f76.m3568b(bArrCopyOfRange.length), new v45(e75.m3328a(bArrCopyOfRange), 2)));
        this.f11153c = e75Var.m3329b();
    }
}
