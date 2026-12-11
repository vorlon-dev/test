package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i11 {

    /* JADX INFO: renamed from: a */
    public final String f6906a;

    /* JADX INFO: renamed from: b */
    public final String f6907b;

    public i11(String str, String str2) {
        this.f6906a = str;
        this.f6907b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i11)) {
            return false;
        }
        i11 i11Var = (i11) obj;
        return nz1.m7903b(this.f6906a, i11Var.f6906a) && nz1.m7903b(this.f6907b, i11Var.f6907b);
    }

    public final int hashCode() {
        String str = this.f6906a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6907b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FirebaseInstallationId(fid=");
        sb.append(this.f6906a);
        sb.append(", authToken=");
        return ba0.m1379r(sb, this.f6907b, ')');
    }
}
