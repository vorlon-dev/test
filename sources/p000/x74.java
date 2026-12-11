package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x74 extends c84 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f18783d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x74(at0 at0Var, int i) {
        super(at0Var);
        this.f18783d = i;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        switch (this.f18783d) {
            case 0:
                return this.f2114a.mo222a() * 8;
            case 1:
                return this.f2114a.mo222a() + 2;
            default:
                return this.f2114a.mo222a() + 2;
        }
    }

    @Override // p000.c84
    /* JADX INFO: renamed from: g */
    public final boolean mo223g(gq0 gq0Var, yt2 yt2Var) {
        switch (this.f18783d) {
            case 0:
                if (gq0Var != yt2Var) {
                    for (gq0 gq0VarMo4263x = yt2Var.mo4263x(); gq0VarMo4263x != null; gq0VarMo4263x = gq0VarMo4263x.f20004a) {
                        if (m1865h(gq0Var, gq0VarMo4263x)) {
                            return true;
                        }
                        if (gq0VarMo4263x != gq0Var) {
                        }
                    }
                }
                return false;
            case 1:
                return this.f2114a.m1230d(gq0Var, yt2Var);
            default:
                return !m1865h(gq0Var, yt2Var);
        }
    }

    public final String toString() {
        int i = this.f18783d;
        at0 at0Var = this.f2114a;
        switch (i) {
            case 0:
                return String.format("%s ", at0Var);
            case 1:
                return String.format(":is(%s)", at0Var);
            default:
                return String.format(":not(%s)", at0Var);
        }
    }
}
