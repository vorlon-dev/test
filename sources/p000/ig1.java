package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ig1 extends c61 {

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f7191o;

    /* JADX INFO: renamed from: p */
    public final Object f7192p;

    public /* synthetic */ ig1(Object obj, int i) {
        this.f7191o = i;
        this.f7192p = obj;
    }

    @Override // p000.c61, p000.gk5
    /* JADX INFO: renamed from: I */
    public void mo1844I(x60 x60Var, m92 m92Var) {
        switch (this.f7191o) {
            case 1:
                wm2 wm2Var = (wm2) this.f7192p;
                nr3 nr3Var = wm2Var.f18464g;
                if (nr3Var.f11326f.containsKey(wm2Var.f18458a)) {
                    wm2Var.f18461d = x60Var;
                    wm2Var.f18462e = m92Var;
                    if (!wm2Var.f18463f && !nr3Var.f11328h) {
                        if (x60Var == x60.f18736d) {
                            wm2Var.f18459b.mo4463e();
                        }
                        nr3Var.m7823j();
                        break;
                    }
                }
                break;
            default:
                super.mo1844I(x60Var, m92Var);
                break;
        }
    }

    @Override // p000.c61
    /* JADX INFO: renamed from: T */
    public final gk5 mo1845T() {
        int i = this.f7191o;
        Object obj = this.f7192p;
        switch (i) {
            case 0:
                return (gk5) obj;
            default:
                return ((wm2) obj).f18464g.f11327g;
        }
    }

    @Override // p000.c61, p000.gk5
    /* JADX INFO: renamed from: h */
    public rl5 mo1846h(j92 j92Var) {
        switch (this.f7191o) {
            case 0:
                n92 n92Var = (n92) j92Var.m6368b();
                rl5 rl5VarMo1846h = super.mo1846h(j92Var);
                if (n92Var != null) {
                    return rl5VarMo1846h.mo3078l().f19636a.get(o92.f11671d) == null ? new hg1(rl5VarMo1846h, n92Var) : rl5VarMo1846h;
                }
                return rl5VarMo1846h;
            default:
                return super.mo1846h(j92Var);
        }
    }
}
