package p000;

/* JADX INFO: renamed from: am */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0039am {

    /* JADX INFO: renamed from: a */
    public final String f422a;

    /* JADX INFO: renamed from: b */
    public final String f423b;

    /* JADX INFO: renamed from: c */
    public final String f424c;

    /* JADX INFO: renamed from: d */
    public final String f425d;

    /* JADX INFO: renamed from: e */
    public final int f426e;

    /* JADX INFO: renamed from: f */
    public final bm0 f427f;

    public C0039am(String str, String str2, String str3, String str4, int i, bm0 bm0Var) {
        if (str == null) {
            C0522cg.m1954n("Null appIdentifier");
            throw null;
        }
        this.f422a = str;
        if (str2 == null) {
            C0522cg.m1954n("Null versionCode");
            throw null;
        }
        this.f423b = str2;
        if (str3 == null) {
            C0522cg.m1954n("Null versionName");
            throw null;
        }
        this.f424c = str3;
        if (str4 == null) {
            C0522cg.m1954n("Null installUuid");
            throw null;
        }
        this.f425d = str4;
        this.f426e = i;
        this.f427f = bm0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0039am) {
            C0039am c0039am = (C0039am) obj;
            return this.f422a.equals(c0039am.f422a) && this.f423b.equals(c0039am.f423b) && this.f424c.equals(c0039am.f424c) && this.f425d.equals(c0039am.f425d) && this.f426e == c0039am.f426e && this.f427f == c0039am.f427f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f427f.hashCode() ^ ((((((((((this.f422a.hashCode() ^ 1000003) * 1000003) ^ this.f423b.hashCode()) * 1000003) ^ this.f424c.hashCode()) * 1000003) ^ this.f425d.hashCode()) * 1000003) ^ this.f426e) * 1000003);
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f422a + ", versionCode=" + this.f423b + ", versionName=" + this.f424c + ", installUuid=" + this.f425d + ", deliveryMechanism=" + this.f426e + ", developmentPlatformProvider=" + this.f427f + "}";
    }
}
