package p000;

/* JADX INFO: renamed from: xz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3021xz extends AbstractC2856u0 {

    /* JADX INFO: renamed from: w */
    public final AbstractC2634oz f19283w;

    public C3021xz(AbstractC2634oz abstractC2634oz) {
        this.f19283w = abstractC2634oz;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: i */
    public final void mo9020i() {
        this.f19283w.cancel("GrpcFuture was cancelled", null);
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: j */
    public final String mo6376j() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f19283w, "clientCall");
        return u11VarM9565A.toString();
    }
}
