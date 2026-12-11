package p000;

/* JADX INFO: renamed from: sl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2797sl {

    /* JADX INFO: renamed from: a */
    public String f15513a;

    /* JADX INFO: renamed from: b */
    public int f15514b;

    /* JADX INFO: renamed from: c */
    public String f15515c;

    /* JADX INFO: renamed from: d */
    public String f15516d;

    /* JADX INFO: renamed from: e */
    public long f15517e;

    /* JADX INFO: renamed from: f */
    public long f15518f;

    /* JADX INFO: renamed from: g */
    public String f15519g;

    /* JADX INFO: renamed from: h */
    public byte f15520h;

    /* JADX INFO: renamed from: a */
    public final C2838tl m9858a() {
        if (this.f15520h == 3 && this.f15514b != 0) {
            return new C2838tl(this.f15513a, this.f15514b, this.f15515c, this.f15516d, this.f15517e, this.f15518f, this.f15519g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f15514b == 0) {
            sb.append(" registrationStatus");
        }
        if ((this.f15520h & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((this.f15520h & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
