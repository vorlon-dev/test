package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cd5 {

    /* JADX INFO: renamed from: a */
    public final String f2186a;

    /* JADX INFO: renamed from: b */
    public final String f2187b;

    public cd5(String str, String str2) {
        this.f2186a = str;
        this.f2187b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cd5) {
            cd5 cd5Var = (cd5) obj;
            String str = cd5Var.f2186a;
            String str2 = this.f2186a;
            if (str2 != null ? str2.equals(str) : str == null) {
                String str3 = cd5Var.f2187b;
                String str4 = this.f2187b;
                if (str4 != null ? str4.equals(str3) : str3 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f2186a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f2187b;
        return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10664q("RecaptchaEnforcementState{provider=", this.f2186a, ", enforcementState=", this.f2187b, "}");
    }
}
