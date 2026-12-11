package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s10 extends u10 {
    public s10(List list) {
        this.f16660a.addAll(list);
        m10228g();
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        for (int i = 0; i < this.f16662c; i++) {
            if (!((at0) this.f16661b.get(i)).mo1228b(gq0Var, gq0Var2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: c */
    public final boolean mo1229c(gq0 gq0Var, j62 j62Var) {
        for (int i = 0; i < this.f16662c; i++) {
            if (!((at0) this.f16661b.get(i)).mo1229c(gq0Var, j62Var)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return j74.m6351j("", this.f16660a);
    }
}
