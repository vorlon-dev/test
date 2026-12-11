package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a84 extends c84 {
    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        return this.f2114a.mo222a() + 2;
    }

    @Override // p000.c84
    /* JADX INFO: renamed from: g */
    public final boolean mo223g(gq0 gq0Var, yt2 yt2Var) {
        yt2 yt2VarM11751y;
        if (gq0Var == yt2Var) {
            return false;
        }
        if (!this.f2115b) {
            yt2Var.getClass();
            while (true) {
                yt2Var = yt2Var.m11751y();
                if (yt2Var == null) {
                    yt2VarM11751y = null;
                    break;
                }
                if (yt2Var instanceof gq0) {
                    yt2VarM11751y = (gq0) yt2Var;
                    break;
                }
            }
        } else {
            yt2VarM11751y = yt2Var.m11751y();
        }
        return yt2VarM11751y != null && m1865h(gq0Var, yt2VarM11751y);
    }

    public final String toString() {
        return String.format("%s + ", this.f2114a);
    }
}
