package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w42 implements s42 {

    /* JADX INFO: renamed from: a */
    public final s42 f18059a;

    public w42(s42 s42Var) {
        s42Var.getClass();
        this.f18059a = s42Var;
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: a */
    public final boolean mo7533a() {
        return this.f18059a.mo7533a();
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: b */
    public final e42 mo7534b() {
        return this.f18059a.mo7534b();
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: d */
    public final List mo7536d() {
        return this.f18059a.mo7536d();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        w42 w42Var = obj instanceof w42 ? (w42) obj : null;
        s42 s42Var = w42Var != null ? w42Var.f18059a : null;
        s42 s42Var2 = this.f18059a;
        if (!nz1.m7903b(s42Var2, s42Var)) {
            return false;
        }
        e42 e42VarMo7534b = s42Var2.mo7534b();
        if (e42VarMo7534b instanceof d42) {
            s42 s42Var3 = obj instanceof s42 ? (s42) obj : null;
            e42 e42VarMo7534b2 = s42Var3 != null ? s42Var3.mo7534b() : null;
            if (e42VarMo7534b2 != null && (e42VarMo7534b2 instanceof d42)) {
                return lh0.m7202A((d42) e42VarMo7534b).equals(lh0.m7202A((d42) e42VarMo7534b2));
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f18059a.hashCode();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.f18059a;
    }
}
