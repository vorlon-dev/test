package p000;

import java.util.List;

/* JADX INFO: renamed from: oj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2611oj {

    /* JADX INFO: renamed from: a */
    public int f11853a;

    /* JADX INFO: renamed from: b */
    public String f11854b;

    /* JADX INFO: renamed from: c */
    public int f11855c;

    /* JADX INFO: renamed from: d */
    public int f11856d;

    /* JADX INFO: renamed from: e */
    public long f11857e;

    /* JADX INFO: renamed from: f */
    public long f11858f;

    /* JADX INFO: renamed from: g */
    public long f11859g;

    /* JADX INFO: renamed from: h */
    public String f11860h;

    /* JADX INFO: renamed from: i */
    public List f11861i;

    /* JADX INFO: renamed from: j */
    public byte f11862j;

    /* JADX INFO: renamed from: a */
    public final C2662pj m8149a() {
        String str;
        if (this.f11862j == 63 && (str = this.f11854b) != null) {
            return new C2662pj(this.f11853a, str, this.f11855c, this.f11856d, this.f11857e, this.f11858f, this.f11859g, this.f11860h, this.f11861i);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f11862j & 1) == 0) {
            sb.append(" pid");
        }
        if (this.f11854b == null) {
            sb.append(" processName");
        }
        if ((this.f11862j & 2) == 0) {
            sb.append(" reasonCode");
        }
        if ((this.f11862j & 4) == 0) {
            sb.append(" importance");
        }
        if ((this.f11862j & 8) == 0) {
            sb.append(" pss");
        }
        if ((this.f11862j & 16) == 0) {
            sb.append(" rss");
        }
        if ((this.f11862j & 32) == 0) {
            sb.append(" timestamp");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }
}
