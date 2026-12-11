package p000;

/* JADX INFO: renamed from: pk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2663pk {

    /* JADX INFO: renamed from: a */
    public Double f13502a;

    /* JADX INFO: renamed from: b */
    public int f13503b;

    /* JADX INFO: renamed from: c */
    public boolean f13504c;

    /* JADX INFO: renamed from: d */
    public int f13505d;

    /* JADX INFO: renamed from: e */
    public long f13506e;

    /* JADX INFO: renamed from: f */
    public long f13507f;

    /* JADX INFO: renamed from: g */
    public byte f13508g;

    /* JADX INFO: renamed from: a */
    public final C2706qk m8910a() {
        if (this.f13508g == 31) {
            return new C2706qk(this.f13502a, this.f13503b, this.f13504c, this.f13505d, this.f13506e, this.f13507f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f13508g & 1) == 0) {
            sb.append(" batteryVelocity");
        }
        if ((this.f13508g & 2) == 0) {
            sb.append(" proximityOn");
        }
        if ((this.f13508g & 4) == 0) {
            sb.append(" orientation");
        }
        if ((this.f13508g & 8) == 0) {
            sb.append(" ramUsed");
        }
        if ((this.f13508g & 16) == 0) {
            sb.append(" diskUsed");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
