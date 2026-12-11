package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ka3 {

    /* JADX INFO: renamed from: a */
    public final String f9047a;

    /* JADX INFO: renamed from: b */
    public final String f9048b;

    /* JADX INFO: renamed from: c */
    public final boolean f9049c;

    /* JADX INFO: renamed from: d */
    public final boolean f9050d;

    public ka3(String str, String str2, boolean z, boolean z2) {
        this.f9047a = str;
        this.f9048b = str2;
        this.f9049c = z;
        this.f9050d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka3)) {
            return false;
        }
        ka3 ka3Var = (ka3) obj;
        return nz1.m7903b(this.f9047a, ka3Var.f9047a) && nz1.m7903b(this.f9048b, ka3Var.f9048b) && this.f9049c == ka3Var.f9049c && this.f9050d == ka3Var.f9050d;
    }

    public final int hashCode() {
        String str = this.f9047a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f9048b;
        return Boolean.hashCode(this.f9050d) + n32.m7626b((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f9049c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PermissionPromptRequest(permissionRequestType=");
        sb.append(this.f9047a);
        sb.append(", permission=");
        sb.append(this.f9048b);
        sb.append(", fallbackToSettings=");
        sb.append(this.f9049c);
        sb.append(", rationaleBefore=");
        return n32.m7637m(sb, this.f9050d, ')');
    }
}
