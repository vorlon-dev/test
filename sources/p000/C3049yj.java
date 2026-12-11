package p000;

/* JADX INFO: renamed from: yj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3049yj extends ec0 {

    /* JADX INFO: renamed from: a */
    public final String f19779a;

    /* JADX INFO: renamed from: b */
    public final String f19780b;

    /* JADX INFO: renamed from: c */
    public final String f19781c;

    /* JADX INFO: renamed from: d */
    public final String f19782d;

    /* JADX INFO: renamed from: e */
    public final String f19783e;

    /* JADX INFO: renamed from: f */
    public final String f19784f;

    public C3049yj(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f19779a = str;
        this.f19780b = str2;
        this.f19781c = str3;
        this.f19782d = str4;
        this.f19783e = str5;
        this.f19784f = str6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ec0) {
            C3049yj c3049yj = (C3049yj) ((ec0) obj);
            if (this.f19779a.equals(c3049yj.f19779a) && this.f19780b.equals(c3049yj.f19780b)) {
                String str = c3049yj.f19781c;
                String str2 = this.f19781c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = c3049yj.f19782d;
                    String str4 = this.f19782d;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = c3049yj.f19783e;
                        String str6 = this.f19783e;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            String str7 = c3049yj.f19784f;
                            String str8 = this.f19784f;
                            if (str8 != null ? str8.equals(str7) : str7 == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f19779a.hashCode() ^ 1000003) * 1000003) ^ this.f19780b.hashCode()) * 1000003;
        String str = this.f19781c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f19782d;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f19783e;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f19784f;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{identifier=");
        sb.append(this.f19779a);
        sb.append(", version=");
        sb.append(this.f19780b);
        sb.append(", displayVersion=");
        sb.append(this.f19781c);
        sb.append(", organization=null, installationUuid=");
        sb.append(this.f19782d);
        sb.append(", developmentPlatform=");
        sb.append(this.f19783e);
        sb.append(", developmentPlatformVersion=");
        return vc4.m10665r(sb, this.f19784f, "}");
    }
}
