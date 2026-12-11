package p000;

import java.util.List;

/* JADX INFO: renamed from: wj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2962wj {

    /* JADX INFO: renamed from: a */
    public String f18374a;

    /* JADX INFO: renamed from: b */
    public String f18375b;

    /* JADX INFO: renamed from: c */
    public String f18376c;

    /* JADX INFO: renamed from: d */
    public long f18377d;

    /* JADX INFO: renamed from: e */
    public Long f18378e;

    /* JADX INFO: renamed from: f */
    public boolean f18379f;

    /* JADX INFO: renamed from: g */
    public ec0 f18380g;

    /* JADX INFO: renamed from: h */
    public vc0 f18381h;

    /* JADX INFO: renamed from: i */
    public uc0 f18382i;

    /* JADX INFO: renamed from: j */
    public fc0 f18383j;

    /* JADX INFO: renamed from: k */
    public List f18384k;

    /* JADX INFO: renamed from: l */
    public int f18385l;

    /* JADX INFO: renamed from: m */
    public byte f18386m;

    /* JADX INFO: renamed from: a */
    public final C3005xj m11026a() {
        String str;
        String str2;
        ec0 ec0Var;
        if (this.f18386m == 7 && (str = this.f18374a) != null && (str2 = this.f18375b) != null && (ec0Var = this.f18380g) != null) {
            return new C3005xj(str, str2, this.f18376c, this.f18377d, this.f18378e, this.f18379f, ec0Var, this.f18381h, this.f18382i, this.f18383j, this.f18384k, this.f18385l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f18374a == null) {
            sb.append(" generator");
        }
        if (this.f18375b == null) {
            sb.append(" identifier");
        }
        if ((this.f18386m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.f18386m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.f18380g == null) {
            sb.append(" app");
        }
        if ((this.f18386m & 4) == 0) {
            sb.append(" generatorType");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
