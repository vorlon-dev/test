package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v12 extends t12 {

    /* JADX INFO: renamed from: e */
    public final c22 f17407e;

    /* JADX INFO: renamed from: f */
    public final w12 f17408f;

    /* JADX INFO: renamed from: v */
    public final C2769ry f17409v;

    /* JADX INFO: renamed from: w */
    public final Object f17410w;

    public v12(c22 c22Var, w12 w12Var, C2769ry c2769ry, Object obj) {
        this.f17407e = c22Var;
        this.f17408f = w12Var;
        this.f17409v = c2769ry;
        this.f17410w = obj;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: i */
    public final boolean mo3502i() {
        return false;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: j */
    public final void mo3503j(Throwable th) {
        C2769ry c2769ry = this.f17409v;
        C2769ry c2769ryM1770C = c22.m1770C(c2769ry);
        c22 c22Var = this.f17407e;
        w12 w12Var = this.f17408f;
        Object obj = this.f17410w;
        if (c2769ryM1770C == null || !c22Var.m1782N(w12Var, c2769ryM1770C, obj)) {
            w12Var.f18015a.m1902c(new b82(2), 2);
            C2769ry c2769ryM1770C2 = c22.m1770C(c2769ry);
            if (c2769ryM1770C2 == null || !c22Var.m1782N(w12Var, c2769ryM1770C2, obj)) {
                c22Var.mo1239e(c22Var.m1791o(w12Var, obj));
            }
        }
    }
}
