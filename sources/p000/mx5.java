package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mx5 {

    /* JADX INFO: renamed from: a */
    public final String f10861a;

    /* JADX INFO: renamed from: b */
    public final String f10862b;

    /* JADX INFO: renamed from: c */
    public final String f10863c;

    public mx5(String str, String str2, String str3) {
        this.f10861a = str;
        this.f10862b = str2;
        this.f10863c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mx5) {
            mx5 mx5Var = (mx5) obj;
            String str = mx5Var.f10861a;
            String str2 = this.f10861a;
            if (str2 != null ? str2.equals(str) : str == null) {
                String str3 = mx5Var.f10862b;
                String str4 = this.f10862b;
                if (str4 != null ? str4.equals(str3) : str3 == null) {
                    String str5 = mx5Var.f10863c;
                    String str6 = this.f10863c;
                    if (str6 != null ? str6.equals(str5) : str5 == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f10861a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f10862b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f10863c;
        return iHashCode2 ^ (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10665r(vc4.m10666s("AttestationResult{recaptchaV2Token=", this.f10861a, ", playIntegrityToken=", this.f10862b, ", recaptchaEnterpriseToken="), this.f10863c, "}");
    }
}
