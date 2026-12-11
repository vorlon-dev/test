package p000;

import java.util.List;

/* JADX INFO: renamed from: gk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1484gk extends lc0 {

    /* JADX INFO: renamed from: a */
    public final List f5953a;

    /* JADX INFO: renamed from: b */
    public final hc0 f5954b;

    /* JADX INFO: renamed from: c */
    public final xb0 f5955c;

    /* JADX INFO: renamed from: d */
    public final cc0 f5956d;

    /* JADX INFO: renamed from: e */
    public final C2369jk f5957e;

    /* JADX INFO: renamed from: f */
    public final List f5958f;

    public C1484gk(List list, hc0 hc0Var, xb0 xb0Var, cc0 cc0Var, C2369jk c2369jk, List list2) {
        this.f5953a = list;
        this.f5954b = hc0Var;
        this.f5955c = xb0Var;
        this.f5956d = cc0Var;
        this.f5957e = c2369jk;
        this.f5958f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lc0)) {
            return false;
        }
        lc0 lc0Var = (lc0) obj;
        List list = this.f5953a;
        if (list == null) {
            if (((C1484gk) lc0Var).f5953a != null) {
                return false;
            }
        } else if (!list.equals(((C1484gk) lc0Var).f5953a)) {
            return false;
        }
        hc0 hc0Var = this.f5954b;
        if (hc0Var == null) {
            if (((C1484gk) lc0Var).f5954b != null) {
                return false;
            }
        } else if (!hc0Var.equals(((C1484gk) lc0Var).f5954b)) {
            return false;
        }
        xb0 xb0Var = this.f5955c;
        if (xb0Var == null) {
            if (((C1484gk) lc0Var).f5955c != null) {
                return false;
            }
        } else if (!xb0Var.equals(((C1484gk) lc0Var).f5955c)) {
            return false;
        }
        cc0 cc0Var = this.f5956d;
        if (cc0Var == null) {
            if (((C1484gk) lc0Var).f5956d != null) {
                return false;
            }
        } else if (!cc0Var.equals(((C1484gk) lc0Var).f5956d)) {
            return false;
        }
        C1484gk c1484gk = (C1484gk) lc0Var;
        return this.f5957e.equals(c1484gk.f5957e) && this.f5958f.equals(c1484gk.f5958f);
    }

    public final int hashCode() {
        List list = this.f5953a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        hc0 hc0Var = this.f5954b;
        int iHashCode2 = (iHashCode ^ (hc0Var == null ? 0 : hc0Var.hashCode())) * 1000003;
        xb0 xb0Var = this.f5955c;
        int iHashCode3 = (iHashCode2 ^ (xb0Var == null ? 0 : xb0Var.hashCode())) * 1000003;
        cc0 cc0Var = this.f5956d;
        return this.f5958f.hashCode() ^ (((((cc0Var != null ? cc0Var.hashCode() : 0) ^ iHashCode3) * 1000003) ^ this.f5957e.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Execution{threads=" + this.f5953a + ", exception=" + this.f5954b + ", appExitInfo=" + this.f5955c + ", profilingManagerInfo=" + this.f5956d + ", signal=" + this.f5957e + ", binaries=" + this.f5958f + "}";
    }
}
