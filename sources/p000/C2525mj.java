package p000;

/* JADX INFO: renamed from: mj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2525mj extends xc0 {

    /* JADX INFO: renamed from: b */
    public final String f10634b;

    /* JADX INFO: renamed from: c */
    public final String f10635c;

    /* JADX INFO: renamed from: d */
    public final int f10636d;

    /* JADX INFO: renamed from: e */
    public final String f10637e;

    /* JADX INFO: renamed from: f */
    public final String f10638f;

    /* JADX INFO: renamed from: g */
    public final String f10639g;

    /* JADX INFO: renamed from: h */
    public final String f10640h;

    /* JADX INFO: renamed from: i */
    public final String f10641i;

    /* JADX INFO: renamed from: j */
    public final String f10642j;

    /* JADX INFO: renamed from: k */
    public final wc0 f10643k;

    /* JADX INFO: renamed from: l */
    public final ac0 f10644l;

    /* JADX INFO: renamed from: m */
    public final xb0 f10645m;

    public C2525mj(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, wc0 wc0Var, ac0 ac0Var, xb0 xb0Var) {
        this.f10634b = str;
        this.f10635c = str2;
        this.f10636d = i;
        this.f10637e = str3;
        this.f10638f = str4;
        this.f10639g = str5;
        this.f10640h = str6;
        this.f10641i = str7;
        this.f10642j = str8;
        this.f10643k = wc0Var;
        this.f10644l = ac0Var;
        this.f10645m = xb0Var;
    }

    /* JADX INFO: renamed from: a */
    public final C2471lj m7510a() {
        C2471lj c2471lj = new C2471lj();
        c2471lj.f9961a = this.f10634b;
        c2471lj.f9962b = this.f10635c;
        c2471lj.f9963c = this.f10636d;
        c2471lj.f9964d = this.f10637e;
        c2471lj.f9965e = this.f10638f;
        c2471lj.f9966f = this.f10639g;
        c2471lj.f9967g = this.f10640h;
        c2471lj.f9968h = this.f10641i;
        c2471lj.f9969i = this.f10642j;
        c2471lj.f9970j = this.f10643k;
        c2471lj.f9971k = this.f10644l;
        c2471lj.f9972l = this.f10645m;
        c2471lj.f9973m = (byte) 1;
        return c2471lj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xc0) {
            C2525mj c2525mj = (C2525mj) ((xc0) obj);
            if (this.f10634b.equals(c2525mj.f10634b) && this.f10635c.equals(c2525mj.f10635c) && this.f10636d == c2525mj.f10636d && this.f10637e.equals(c2525mj.f10637e)) {
                String str = c2525mj.f10638f;
                String str2 = this.f10638f;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = c2525mj.f10639g;
                    String str4 = this.f10639g;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = c2525mj.f10640h;
                        String str6 = this.f10640h;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            if (this.f10641i.equals(c2525mj.f10641i) && this.f10642j.equals(c2525mj.f10642j)) {
                                wc0 wc0Var = c2525mj.f10643k;
                                wc0 wc0Var2 = this.f10643k;
                                if (wc0Var2 != null ? wc0Var2.equals(wc0Var) : wc0Var == null) {
                                    ac0 ac0Var = c2525mj.f10644l;
                                    ac0 ac0Var2 = this.f10644l;
                                    if (ac0Var2 != null ? ac0Var2.equals(ac0Var) : ac0Var == null) {
                                        xb0 xb0Var = c2525mj.f10645m;
                                        xb0 xb0Var2 = this.f10645m;
                                        if (xb0Var2 != null ? xb0Var2.equals(xb0Var) : xb0Var == null) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f10634b.hashCode() ^ 1000003) * 1000003) ^ this.f10635c.hashCode()) * 1000003) ^ this.f10636d) * 1000003) ^ this.f10637e.hashCode()) * 1000003;
        String str = this.f10638f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f10639g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f10640h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f10641i.hashCode()) * 1000003) ^ this.f10642j.hashCode()) * 1000003;
        wc0 wc0Var = this.f10643k;
        int iHashCode5 = (iHashCode4 ^ (wc0Var == null ? 0 : wc0Var.hashCode())) * 1000003;
        ac0 ac0Var = this.f10644l;
        int iHashCode6 = (iHashCode5 ^ (ac0Var == null ? 0 : ac0Var.hashCode())) * 1000003;
        xb0 xb0Var = this.f10645m;
        return iHashCode6 ^ (xb0Var != null ? xb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f10634b + ", gmpAppId=" + this.f10635c + ", platform=" + this.f10636d + ", installationUuid=" + this.f10637e + ", firebaseInstallationId=" + this.f10638f + ", firebaseAuthenticationToken=" + this.f10639g + ", appQualitySessionId=" + this.f10640h + ", buildVersion=" + this.f10641i + ", displayVersion=" + this.f10642j + ", session=" + this.f10643k + ", ndkPayload=" + this.f10644l + ", appExitInfo=" + this.f10645m + "}";
    }
}
