package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y60 {

    /* JADX INFO: renamed from: a */
    public final x60 f19441a;

    /* JADX INFO: renamed from: b */
    public final j64 f19442b;

    public y60(x60 x60Var, j64 j64Var) {
        this.f19441a = x60Var;
        jd1.m6448t(j64Var, "status is null");
        this.f19442b = j64Var;
    }

    /* JADX INFO: renamed from: a */
    public static y60 m11493a(x60 x60Var) {
        jd1.m6443o(x60Var != x60.f18735c, "state is TRANSIENT_ERROR. Use forError() instead");
        return new y60(x60Var, j64.f8217e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y60)) {
            return false;
        }
        y60 y60Var = (y60) obj;
        if (this.f19441a.equals(y60Var.f19441a)) {
            j64 j64Var = y60Var.f19442b;
            j64 j64Var2 = this.f19442b;
            j64Var2.getClass();
            if (j64Var2 == j64Var) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f19442b.hashCode() ^ this.f19441a.hashCode();
    }

    public final String toString() {
        j64 j64Var = this.f19442b;
        boolean zM6332f = j64Var.m6332f();
        x60 x60Var = this.f19441a;
        if (zM6332f) {
            return x60Var.toString();
        }
        return x60Var + "(" + j64Var + ")";
    }
}
