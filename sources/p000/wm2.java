package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wm2 {

    /* JADX INFO: renamed from: a */
    public final xm2 f18458a;

    /* JADX INFO: renamed from: b */
    public final ve1 f18459b;

    /* JADX INFO: renamed from: c */
    public final p92 f18460c;

    /* JADX INFO: renamed from: d */
    public x60 f18461d;

    /* JADX INFO: renamed from: e */
    public m92 f18462e;

    /* JADX INFO: renamed from: f */
    public boolean f18463f = false;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ nr3 f18464g;

    public wm2(nr3 nr3Var, xm2 xm2Var, lb3 lb3Var, eb3 eb3Var) {
        this.f18464g = nr3Var;
        this.f18458a = xm2Var;
        this.f18460c = lb3Var;
        this.f18462e = eb3Var;
        ve1 ve1Var = new ve1(new ig1(this, 1));
        this.f18459b = ve1Var;
        this.f18461d = x60.f18733a;
        ve1Var.m10676i(lb3Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address = ");
        sb.append(this.f18458a);
        sb.append(", state = ");
        sb.append(this.f18461d);
        sb.append(", picker type: ");
        sb.append(this.f18462e.getClass());
        sb.append(", lb: ");
        sb.append(this.f18459b.m10674g().getClass());
        sb.append(this.f18463f ? ", deactivated" : "");
        return sb.toString();
    }
}
