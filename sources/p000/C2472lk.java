package p000;

/* JADX INFO: renamed from: lk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2472lk {

    /* JADX INFO: renamed from: a */
    public long f9999a;

    /* JADX INFO: renamed from: b */
    public String f10000b;

    /* JADX INFO: renamed from: c */
    public String f10001c;

    /* JADX INFO: renamed from: d */
    public long f10002d;

    /* JADX INFO: renamed from: e */
    public int f10003e;

    /* JADX INFO: renamed from: f */
    public byte f10004f;

    /* JADX INFO: renamed from: a */
    public final C2526mk m7259a() {
        String str;
        if (this.f10004f == 7 && (str = this.f10000b) != null) {
            return new C2526mk(this.f9999a, str, this.f10001c, this.f10002d, this.f10003e);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f10004f & 1) == 0) {
            sb.append(" pc");
        }
        if (this.f10000b == null) {
            sb.append(" symbol");
        }
        if ((this.f10004f & 2) == 0) {
            sb.append(" offset");
        }
        if ((this.f10004f & 4) == 0) {
            sb.append(" importance");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
