package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ue1 extends c61 {

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f16933o = 1;

    /* JADX INFO: renamed from: p */
    public Object f16934p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ o92 f16935q;

    public ue1(q83 q83Var, gk5 gk5Var) {
        this.f16935q = q83Var;
        this.f16934p = new ig1(gk5Var, 0);
    }

    @Override // p000.c61, p000.gk5
    /* JADX INFO: renamed from: I */
    public final void mo1844I(x60 x60Var, m92 m92Var) {
        switch (this.f16933o) {
            case 0:
                o92 o92Var = (o92) this.f16934p;
                ve1 ve1Var = (ve1) this.f16935q;
                o92 o92Var2 = ve1Var.f17623k;
                x60 x60Var2 = x60.f18734b;
                if (o92Var == o92Var2) {
                    jd1.m6401A(ve1Var.f17626n, "there's pending lb while current lb has been out of READY");
                    ve1Var.f17624l = x60Var;
                    ve1Var.f17625m = m92Var;
                    if (x60Var == x60Var2) {
                        ve1Var.m10675h();
                    }
                } else if (o92Var == ve1Var.f17621i) {
                    boolean z = x60Var == x60Var2;
                    ve1Var.f17626n = z;
                    if (z || o92Var2 == ve1Var.f17618f) {
                        ve1Var.f17619g.mo1844I(x60Var, m92Var);
                    } else {
                        ve1Var.m10675h();
                    }
                }
                break;
            default:
                ((ig1) this.f16934p).mo1844I(x60Var, new jb3(m92Var));
                break;
        }
    }

    @Override // p000.c61
    /* JADX INFO: renamed from: T */
    public final gk5 mo1845T() {
        switch (this.f16933o) {
            case 0:
                return ((ve1) this.f16935q).f17619g;
            default:
                return (ig1) this.f16934p;
        }
    }

    @Override // p000.c61, p000.gk5
    /* JADX INFO: renamed from: h */
    public rl5 mo1846h(j92 j92Var) {
        switch (this.f16933o) {
            case 1:
                q83 q83Var = (q83) this.f16935q;
                j83 j83Var = q83Var.f13986f;
                p83 p83Var = new p83(q83Var, j92Var, (ig1) this.f16934p);
                List list = j92Var.f8281b;
                if (q83.m9166g(list) && j83Var.containsKey(((ls0) list.get(0)).f10154a.get(0))) {
                    i83 i83Var = (i83) j83Var.get(((ls0) list.get(0)).f10154a.get(0));
                    i83Var.m4856a(p83Var);
                    if (i83Var.f7043d != null) {
                        p83Var.m8797X();
                    }
                }
                return p83Var;
            default:
                return super.mo1846h(j92Var);
        }
    }

    public ue1(ve1 ve1Var) {
        this.f16935q = ve1Var;
    }
}
