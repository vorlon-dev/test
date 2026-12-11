package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c02 {
    public static final b02 Companion = new b02();

    /* JADX INFO: renamed from: a */
    public final long[] f1925a;

    /* JADX INFO: renamed from: b */
    public final boolean[] f1926b;

    /* JADX INFO: renamed from: c */
    public final int[] f1927c;

    /* JADX INFO: renamed from: d */
    public boolean f1928d;

    public c02(int i) {
        this.f1925a = new long[i];
        this.f1926b = new boolean[i];
        this.f1927c = new int[i];
    }

    /* JADX INFO: renamed from: a */
    public final int[] m1734a() {
        synchronized (this) {
            try {
                if (!this.f1928d) {
                    return null;
                }
                long[] jArr = this.f1925a;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    boolean z = jArr[i] > 0;
                    boolean[] zArr = this.f1926b;
                    boolean z2 = zArr[i2];
                    int[] iArr = this.f1927c;
                    if (z != z2) {
                        iArr[i2] = z ? 1 : 2;
                    } else {
                        iArr[i2] = 0;
                    }
                    zArr[i2] = z;
                    i++;
                    i2 = i3;
                }
                this.f1928d = false;
                return (int[]) this.f1927c.clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
