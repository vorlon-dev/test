package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g92 extends h92 implements c72 {

    /* JADX INFO: renamed from: e */
    public final f72 f5702e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ i92 f5703f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g92(i92 i92Var, f72 f72Var, a23 a23Var) {
        super(i92Var, a23Var);
        this.f5703f = i92Var;
        this.f5702e = f72Var;
    }

    @Override // p000.h92
    /* JADX INFO: renamed from: c */
    public final void mo4078c() {
        this.f5702e.getLifecycle().mo4829b(this);
    }

    @Override // p000.h92
    /* JADX INFO: renamed from: d */
    public final boolean mo4079d(f72 f72Var) {
        return this.f5702e == f72Var;
    }

    @Override // p000.h92
    /* JADX INFO: renamed from: e */
    public final boolean mo3577e() {
        return ((i72) this.f5702e.getLifecycle()).f7024d.compareTo(v62.f17492d) >= 0;
    }

    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        f72 f72Var2 = this.f5702e;
        v62 v62Var = ((i72) f72Var2.getLifecycle()).f7024d;
        if (v62Var == v62.f17489a) {
            this.f5703f.mo4867g(this.f6439a);
            return;
        }
        v62 v62Var2 = null;
        while (v62Var2 != v62Var) {
            m4447a(mo3577e());
            v62Var2 = v62Var;
            v62Var = ((i72) f72Var2.getLifecycle()).f7024d;
        }
    }
}
