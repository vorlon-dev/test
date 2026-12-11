package p000;

/* JADX INFO: renamed from: nk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2567nk {

    /* JADX INFO: renamed from: a */
    public String f11204a;

    /* JADX INFO: renamed from: b */
    public int f11205b;

    /* JADX INFO: renamed from: c */
    public int f11206c;

    /* JADX INFO: renamed from: d */
    public boolean f11207d;

    /* JADX INFO: renamed from: e */
    public byte f11208e;

    /* JADX INFO: renamed from: a */
    public final C2612ok m7761a() {
        String str;
        if (this.f11208e == 7 && (str = this.f11204a) != null) {
            return new C2612ok(str, this.f11205b, this.f11206c, this.f11207d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f11204a == null) {
            sb.append(" processName");
        }
        if ((this.f11208e & 1) == 0) {
            sb.append(" pid");
        }
        if ((this.f11208e & 2) == 0) {
            sb.append(" importance");
        }
        if ((this.f11208e & 4) == 0) {
            sb.append(" defaultProcess");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
