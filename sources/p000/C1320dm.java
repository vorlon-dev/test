package p000;

/* JADX INFO: renamed from: dm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1320dm {

    /* JADX INFO: renamed from: a */
    public final String f3799a;

    /* JADX INFO: renamed from: b */
    public final long f3800b;

    /* JADX INFO: renamed from: c */
    public final int f3801c;

    public C1320dm(String str, long j, int i) {
        this.f3799a = str;
        this.f3800b = j;
        this.f3801c = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1320dm)) {
            return false;
        }
        C1320dm c1320dm = (C1320dm) obj;
        String str = c1320dm.f3799a;
        String str2 = this.f3799a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.f3800b != c1320dm.f3800b) {
            return false;
        }
        int i = c1320dm.f3801c;
        int i2 = this.f3801c;
        if (i2 == 0) {
            return i == 0;
        }
        return ba0.m1364c(i2, i);
    }

    public final int hashCode() {
        String str = this.f3799a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f3800b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        int i2 = this.f3801c;
        return i ^ (i2 != 0 ? ba0.m1357C(i2) : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TokenResult{token=");
        sb.append(this.f3799a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.f3800b);
        sb.append(", responseCode=");
        int i = this.f3801c;
        if (i == 1) {
            str = "OK";
        } else if (i != 2) {
            str = i != 3 ? "null" : "AUTH_ERROR";
        } else {
            str = "BAD_CONFIG";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
