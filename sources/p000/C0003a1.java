package p000;

/* JADX INFO: renamed from: a1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0003a1 {
    /* JADX INFO: renamed from: a */
    public static void m6a(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            C0522cg.m1952l(n32.m7628d(i, i2, "startIndex: ", " > endIndex: "));
        } else {
            throw new IndexOutOfBoundsException("startIndex: " + i + ", endIndex: " + i2 + ", size: " + i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7b(int i, int i2) {
        if (i < 0 || i >= i2) {
            C0522cg.m1949i(n32.m7628d(i, i2, "index: ", ", size: "));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8c(int i, int i2) {
        if (i < 0 || i > i2) {
            C0522cg.m1949i(n32.m7628d(i, i2, "index: ", ", size: "));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m9d(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            C0522cg.m1952l(n32.m7628d(i, i2, "fromIndex: ", " > toIndex: "));
        } else {
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m10e(int i, int i2) {
        int i3 = i + (i >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 > 0) {
            return i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        return i3;
    }
}
