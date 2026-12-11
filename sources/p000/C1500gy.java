package p000;

/* JADX INFO: renamed from: gy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1500gy extends AbstractC1336dy {
    public static final C1458fy Companion = new C1458fy();

    static {
        new C1500gy((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1500gy)) {
            return false;
        }
        char c = this.f3956a;
        char c2 = this.f3957b;
        if (c > c2) {
            C1500gy c1500gy = (C1500gy) obj;
            if (c1500gy.f3956a > c1500gy.f3957b) {
                return true;
            }
        }
        C1500gy c1500gy2 = (C1500gy) obj;
        return c == c1500gy2.f3956a && c2 == c1500gy2.f3957b;
    }

    public final int hashCode() {
        char c = this.f3956a;
        char c2 = this.f3957b;
        if (c > c2) {
            return -1;
        }
        return (c * 31) + c2;
    }

    public final String toString() {
        return this.f3956a + ".." + this.f3957b;
    }
}
