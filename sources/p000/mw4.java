package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mw4 {

    /* JADX INFO: renamed from: a */
    public final C1492gq f10849a;

    /* JADX INFO: renamed from: b */
    public final fw4 f10850b;

    public mw4(C1492gq c1492gq, fw4 fw4Var) {
        fw4Var.getClass();
        this.f10849a = c1492gq;
        this.f10850b = fw4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!mw4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        mw4 mw4Var = (mw4) obj;
        return nz1.m7903b(this.f10849a, mw4Var.f10849a) && nz1.m7903b(this.f10850b, mw4Var.f10850b);
    }

    public final int hashCode() {
        return this.f10850b.hashCode() + (this.f10849a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f10849a + ", windowInsetsCompat=" + this.f10850b + ')';
    }
}
