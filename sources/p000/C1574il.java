package p000;

/* JADX INFO: renamed from: il */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1574il {

    /* JADX INFO: renamed from: a */
    public final String f7287a;

    /* JADX INFO: renamed from: b */
    public final String f7288b;

    /* JADX INFO: renamed from: c */
    public final String f7289c;

    public C1574il(String str, String str2, String str3) {
        if (str == null) {
            C0522cg.m1954n("Null crashlyticsInstallId");
            throw null;
        }
        this.f7287a = str;
        this.f7288b = str2;
        this.f7289c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1574il) {
            C1574il c1574il = (C1574il) obj;
            if (this.f7287a.equals(c1574il.f7287a)) {
                String str = c1574il.f7288b;
                String str2 = this.f7288b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = c1574il.f7289c;
                    String str4 = this.f7289c;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f7287a.hashCode() ^ 1000003) * 1000003;
        String str = this.f7288b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f7289c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb.append(this.f7287a);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f7288b);
        sb.append(", firebaseAuthenticationToken=");
        return vc4.m10665r(sb, this.f7289c, "}");
    }
}
