package p000;

/* JADX INFO: renamed from: ck */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0526ck {

    /* JADX INFO: renamed from: a */
    public long f2312a;

    /* JADX INFO: renamed from: b */
    public String f2313b;

    /* JADX INFO: renamed from: c */
    public nc0 f2314c;

    /* JADX INFO: renamed from: d */
    public oc0 f2315d;

    /* JADX INFO: renamed from: e */
    public pc0 f2316e;

    /* JADX INFO: renamed from: f */
    public sc0 f2317f;

    /* JADX INFO: renamed from: g */
    public byte f2318g;

    /* JADX INFO: renamed from: a */
    public final C1318dk m1985a() {
        String str;
        nc0 nc0Var;
        oc0 oc0Var;
        if (this.f2318g == 1 && (str = this.f2313b) != null && (nc0Var = this.f2314c) != null && (oc0Var = this.f2315d) != null) {
            return new C1318dk(this.f2312a, str, nc0Var, oc0Var, this.f2316e, this.f2317f);
        }
        StringBuilder sb = new StringBuilder();
        if ((1 & this.f2318g) == 0) {
            sb.append(" timestamp");
        }
        if (this.f2313b == null) {
            sb.append(" type");
        }
        if (this.f2314c == null) {
            sb.append(" app");
        }
        if (this.f2315d == null) {
            sb.append(" device");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
