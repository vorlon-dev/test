package p000;

/* JADX INFO: renamed from: lj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2471lj {

    /* JADX INFO: renamed from: a */
    public String f9961a;

    /* JADX INFO: renamed from: b */
    public String f9962b;

    /* JADX INFO: renamed from: c */
    public int f9963c;

    /* JADX INFO: renamed from: d */
    public String f9964d;

    /* JADX INFO: renamed from: e */
    public String f9965e;

    /* JADX INFO: renamed from: f */
    public String f9966f;

    /* JADX INFO: renamed from: g */
    public String f9967g;

    /* JADX INFO: renamed from: h */
    public String f9968h;

    /* JADX INFO: renamed from: i */
    public String f9969i;

    /* JADX INFO: renamed from: j */
    public wc0 f9970j;

    /* JADX INFO: renamed from: k */
    public ac0 f9971k;

    /* JADX INFO: renamed from: l */
    public xb0 f9972l;

    /* JADX INFO: renamed from: m */
    public byte f9973m;

    /* JADX INFO: renamed from: a */
    public final C2525mj m7247a() {
        if (this.f9973m == 1 && this.f9961a != null && this.f9962b != null && this.f9964d != null && this.f9968h != null && this.f9969i != null) {
            return new C2525mj(this.f9961a, this.f9962b, this.f9963c, this.f9964d, this.f9965e, this.f9966f, this.f9967g, this.f9968h, this.f9969i, this.f9970j, this.f9971k, this.f9972l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f9961a == null) {
            sb.append(" sdkVersion");
        }
        if (this.f9962b == null) {
            sb.append(" gmpAppId");
        }
        if ((1 & this.f9973m) == 0) {
            sb.append(" platform");
        }
        if (this.f9964d == null) {
            sb.append(" installationUuid");
        }
        if (this.f9968h == null) {
            sb.append(" buildVersion");
        }
        if (this.f9969i == null) {
            sb.append(" displayVersion");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
