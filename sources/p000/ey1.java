package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ey1 extends cy1 {
    public static final dy1 Companion = new dy1();

    /* JADX INFO: renamed from: d */
    public static final ey1 f4665d = new ey1(1, 0, 1);

    /* JADX INFO: renamed from: a */
    public final boolean m3482a(int i) {
        return this.f3315a <= i && i <= this.f3316b;
    }

    @Override // p000.cy1
    public final boolean equals(Object obj) {
        if (!(obj instanceof ey1)) {
            return false;
        }
        if (isEmpty() && ((ey1) obj).isEmpty()) {
            return true;
        }
        ey1 ey1Var = (ey1) obj;
        return this.f3315a == ey1Var.f3315a && this.f3316b == ey1Var.f3316b;
    }

    @Override // p000.cy1
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f3315a * 31) + this.f3316b;
    }

    @Override // p000.cy1
    public final boolean isEmpty() {
        return this.f3315a > this.f3316b;
    }

    @Override // p000.cy1
    public final String toString() {
        return this.f3315a + ".." + this.f3316b;
    }
}
