package p000;

/* JADX INFO: renamed from: jl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2370jl {

    /* JADX INFO: renamed from: a */
    public final String f8541a;

    /* JADX INFO: renamed from: b */
    public final String f8542b;

    /* JADX INFO: renamed from: c */
    public final String f8543c;

    /* JADX INFO: renamed from: d */
    public final C1320dm f8544d;

    /* JADX INFO: renamed from: e */
    public final int f8545e;

    public C2370jl(String str, String str2, String str3, C1320dm c1320dm, int i) {
        this.f8541a = str;
        this.f8542b = str2;
        this.f8543c = str3;
        this.f8544d = c1320dm;
        this.f8545e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2370jl)) {
            return false;
        }
        C2370jl c2370jl = (C2370jl) obj;
        String str = c2370jl.f8541a;
        String str2 = this.f8541a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = c2370jl.f8542b;
        String str4 = this.f8542b;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = c2370jl.f8543c;
        String str6 = this.f8543c;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        C1320dm c1320dm = c2370jl.f8544d;
        C1320dm c1320dm2 = this.f8544d;
        if (c1320dm2 == null) {
            if (c1320dm != null) {
                return false;
            }
        } else if (!c1320dm2.equals(c1320dm)) {
            return false;
        }
        int i = c2370jl.f8545e;
        int i2 = this.f8545e;
        if (i2 == 0) {
            return i == 0;
        }
        return ba0.m1364c(i2, i);
    }

    public final int hashCode() {
        String str = this.f8541a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f8542b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f8543c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        C1320dm c1320dm = this.f8544d;
        int iHashCode4 = (iHashCode3 ^ (c1320dm == null ? 0 : c1320dm.hashCode())) * 1000003;
        int i = this.f8545e;
        return iHashCode4 ^ (i != 0 ? ba0.m1357C(i) : 0);
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.f8541a + ", fid=" + this.f8542b + ", refreshToken=" + this.f8543c + ", authToken=" + this.f8544d + ", responseCode=" + ba0.m1360F(this.f8545e) + "}";
    }
}
