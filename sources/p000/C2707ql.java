package p000;

/* JADX INFO: renamed from: ql */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2707ql extends ks2 {

    /* JADX INFO: renamed from: a */
    public final js2 f14231a;

    /* JADX INFO: renamed from: b */
    public final is2 f14232b;

    public C2707ql(js2 js2Var, is2 is2Var) {
        this.f14231a = js2Var;
        this.f14232b = is2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ks2) {
            ks2 ks2Var = (ks2) obj;
            js2 js2Var = this.f14231a;
            if (js2Var != null ? js2Var.equals(((C2707ql) ks2Var).f14231a) : ((C2707ql) ks2Var).f14231a == null) {
                is2 is2Var = this.f14232b;
                if (is2Var != null ? is2Var.equals(((C2707ql) ks2Var).f14232b) : ((C2707ql) ks2Var).f14232b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        js2 js2Var = this.f14231a;
        int iHashCode = ((js2Var == null ? 0 : js2Var.hashCode()) ^ 1000003) * 1000003;
        is2 is2Var = this.f14232b;
        return iHashCode ^ (is2Var != null ? is2Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f14231a + ", mobileSubtype=" + this.f14232b + "}";
    }
}
