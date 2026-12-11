package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ir2 {

    /* JADX INFO: renamed from: a */
    public final int f7485a;

    /* JADX INFO: renamed from: b */
    public final xh3 f7486b;

    /* JADX INFO: renamed from: c */
    public final dd0 f7487c;

    /* JADX INFO: renamed from: d */
    public final st3 f7488d;

    /* JADX INFO: renamed from: e */
    public final cg2 f7489e;

    /* JADX INFO: renamed from: f */
    public final C3112zw f7490f;

    /* JADX INFO: renamed from: g */
    public final wf2 f7491g;

    public ir2(Integer num, xh3 xh3Var, dd0 dd0Var, st3 st3Var, cg2 cg2Var, C3112zw c3112zw, wf2 wf2Var) {
        this.f7485a = num.intValue();
        jd1.m6448t(xh3Var, "proxyDetector not set");
        this.f7486b = xh3Var;
        this.f7487c = dd0Var;
        this.f7488d = st3Var;
        this.f7489e = cg2Var;
        this.f7490f = c3112zw;
        this.f7491g = wf2Var;
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10232d("defaultPort", String.valueOf(this.f7485a));
        u11VarM9565A.m10230b(this.f7486b, "proxyDetector");
        u11VarM9565A.m10230b(this.f7487c, "syncContext");
        u11VarM9565A.m10230b(this.f7488d, "serviceConfigParser");
        u11VarM9565A.m10230b(this.f7489e, "scheduledExecutorService");
        u11VarM9565A.m10230b(this.f7490f, "channelLogger");
        u11VarM9565A.m10230b(this.f7491g, "executor");
        u11VarM9565A.m10230b(null, "overrideAuthority");
        return u11VarM9565A.toString();
    }
}
