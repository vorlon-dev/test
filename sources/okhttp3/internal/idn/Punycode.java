package okhttp3.internal.idn;

import p000.C1331du;
import p000.C1545hu;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Punycode {

    /* JADX INFO: renamed from: a */
    public static final C1545hu f12629a;

    static {
        C1545hu.Companion.getClass();
        f12629a = C1331du.m3192c("xn--");
    }

    /* JADX INFO: renamed from: a */
    public static int m8485a(int i, int i2, boolean z) {
        int i3 = z ? i / 700 : i / 2;
        int i4 = (i3 / i2) + i3;
        int i5 = 0;
        while (i4 > 455) {
            i4 /= 35;
            i5 += 36;
        }
        return ((i4 * 36) / (i4 + 38)) + i5;
    }

    /* JADX INFO: renamed from: b */
    public static int m8486b(int i) {
        if (i < 26) {
            return i + 97;
        }
        if (i < 36) {
            return i + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i).toString());
    }
}
