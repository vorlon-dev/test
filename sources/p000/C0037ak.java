package p000;

/* JADX INFO: renamed from: ak */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0037ak {

    /* JADX INFO: renamed from: a */
    public int f398a;

    /* JADX INFO: renamed from: b */
    public String f399b;

    /* JADX INFO: renamed from: c */
    public int f400c;

    /* JADX INFO: renamed from: d */
    public long f401d;

    /* JADX INFO: renamed from: e */
    public long f402e;

    /* JADX INFO: renamed from: f */
    public boolean f403f;

    /* JADX INFO: renamed from: g */
    public int f404g;

    /* JADX INFO: renamed from: h */
    public String f405h;

    /* JADX INFO: renamed from: i */
    public String f406i;

    /* JADX INFO: renamed from: j */
    public byte f407j;

    /* JADX INFO: renamed from: a */
    public final C0482bk m393a() {
        String str;
        String str2;
        String str3;
        if (this.f407j == 63 && (str = this.f399b) != null && (str2 = this.f405h) != null && (str3 = this.f406i) != null) {
            return new C0482bk(this.f398a, str, this.f400c, this.f401d, this.f402e, this.f403f, this.f404g, str2, str3);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f407j & 1) == 0) {
            sb.append(" arch");
        }
        if (this.f399b == null) {
            sb.append(" model");
        }
        if ((this.f407j & 2) == 0) {
            sb.append(" cores");
        }
        if ((this.f407j & 4) == 0) {
            sb.append(" ram");
        }
        if ((this.f407j & 8) == 0) {
            sb.append(" diskSpace");
        }
        if ((this.f407j & 16) == 0) {
            sb.append(" simulator");
        }
        if ((this.f407j & 32) == 0) {
            sb.append(" state");
        }
        if (this.f405h == null) {
            sb.append(" manufacturer");
        }
        if (this.f406i == null) {
            sb.append(" modelClass");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
