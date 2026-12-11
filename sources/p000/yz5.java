package p000;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yz5 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f20163a = m11821b(1, 0);

    /* JADX INFO: renamed from: b */
    public static final byte[] f20164b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f20165c;

    /* JADX INFO: renamed from: d */
    public static final byte[] f20166d;

    /* JADX INFO: renamed from: e */
    public static final byte[] f20167e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f20168f;

    /* JADX INFO: renamed from: g */
    public static final byte[] f20169g;

    /* JADX INFO: renamed from: h */
    public static final byte[] f20170h;

    /* JADX INFO: renamed from: i */
    public static final byte[] f20171i;

    /* JADX INFO: renamed from: j */
    public static final byte[] f20172j;

    /* JADX INFO: renamed from: k */
    public static final byte[] f20173k;

    /* JADX INFO: renamed from: l */
    public static final byte[] f20174l;

    /* JADX INFO: renamed from: m */
    public static final byte[] f20175m;

    /* JADX INFO: renamed from: n */
    public static final byte[] f20176n;

    /* JADX INFO: renamed from: o */
    public static final byte[] f20177o;

    static {
        m11821b(1, 2);
        f20164b = m11821b(2, 32);
        f20165c = m11821b(2, 16);
        f20166d = m11821b(2, 17);
        f20167e = m11821b(2, 18);
        m11821b(2, 25722);
        f20168f = m11821b(2, 1);
        f20169g = m11821b(2, 2);
        f20170h = m11821b(2, 3);
        f20171i = m11821b(2, 1);
        f20172j = m11821b(2, 2);
        f20173k = m11821b(2, 3);
        f20174l = new byte[0];
        Charset charset = m56.f10359a;
        f20175m = "KEM".getBytes(charset);
        f20176n = "HPKE".getBytes(charset);
        f20177o = "HPKE-v1".getBytes(charset);
    }

    /* JADX INFO: renamed from: a */
    public static int m11820a(bx5 bx5Var) {
        if (bx5Var == bx5.f1850g) {
            return 32;
        }
        if (bx5Var == bx5.f1847d) {
            return 65;
        }
        if (bx5Var == bx5.f1848e) {
            return 97;
        }
        if (bx5Var == bx5.f1849f) {
            return 133;
        }
        if (bx5Var == bx5.f1851h) {
            return 1120;
        }
        C0522cg.m1952l("Unable to determine KEM-encoding length for ".concat(String.valueOf(bx5Var)));
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m11821b(int i, int i2) {
        if (i > 4 || i < 0) {
            C0522cg.m1952l("capacity must be between 0 and 4");
            return null;
        }
        if (i2 < 0 || (i < 4 && i2 >= (1 << (i << 3)))) {
            C0522cg.m1952l("value too large");
            return null;
        }
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) (i2 >> (((i - i3) - 1) * 8));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static int m11822c(bx5 bx5Var) throws GeneralSecurityException {
        if (bx5Var == bx5.f1850g || bx5Var == bx5.f1847d) {
            return 32;
        }
        if (bx5Var == bx5.f1848e) {
            return 48;
        }
        if (bx5Var == bx5.f1849f) {
            return 66;
        }
        if (bx5Var == bx5.f1851h) {
            return 32;
        }
        nl5.m7797e("Unrecognized HPKE KEM identifier");
        return 0;
    }
}
