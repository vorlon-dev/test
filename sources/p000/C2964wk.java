package p000;

/* JADX INFO: renamed from: wk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2964wk {

    /* JADX INFO: renamed from: a */
    public int f18412a;

    /* JADX INFO: renamed from: b */
    public String f18413b;

    /* JADX INFO: renamed from: c */
    public String f18414c;

    /* JADX INFO: renamed from: d */
    public boolean f18415d;

    /* JADX INFO: renamed from: e */
    public byte f18416e;

    /* JADX INFO: renamed from: a */
    public final C3006xk m11047a() {
        String str;
        String str2;
        if (this.f18416e == 3 && (str = this.f18413b) != null && (str2 = this.f18414c) != null) {
            return new C3006xk(this.f18415d, str, this.f18412a, str2);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f18416e & 1) == 0) {
            sb.append(" platform");
        }
        if (this.f18413b == null) {
            sb.append(" version");
        }
        if (this.f18414c == null) {
            sb.append(" buildVersion");
        }
        if ((this.f18416e & 2) == 0) {
            sb.append(" jailbroken");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
