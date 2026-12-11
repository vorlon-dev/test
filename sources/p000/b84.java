package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b84 extends c84 {
    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        return this.f2114a.mo222a() * 3;
    }

    @Override // p000.c84
    /* JADX INFO: renamed from: g */
    public final boolean mo223g(gq0 gq0Var, yt2 yt2Var) {
        if (gq0Var == yt2Var) {
            return false;
        }
        gq0 gq0Var2 = yt2Var.f20004a;
        for (yt2 yt2VarM11745l = gq0Var2 != null ? gq0Var2.m11745l() : yt2Var; yt2VarM11745l != null && yt2VarM11745l != yt2Var; yt2VarM11745l = yt2VarM11745l.m11749q()) {
            if (m1865h(gq0Var, yt2VarM11745l)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return String.format("%s ~ ", this.f2114a);
    }
}
