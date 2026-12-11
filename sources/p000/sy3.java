package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sy3 {

    /* JADX INFO: renamed from: a */
    public final String f15752a;

    /* JADX INFO: renamed from: b */
    public final String f15753b;

    /* JADX INFO: renamed from: c */
    public final int f15754c;

    /* JADX INFO: renamed from: d */
    public final long f15755d;

    /* JADX INFO: renamed from: e */
    public final mf0 f15756e;

    /* JADX INFO: renamed from: f */
    public final String f15757f;

    /* JADX INFO: renamed from: g */
    public final String f15758g;

    public sy3(String str, String str2, int i, long j, mf0 mf0Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.f15752a = str;
        this.f15753b = str2;
        this.f15754c = i;
        this.f15755d = j;
        this.f15756e = mf0Var;
        this.f15757f = str3;
        this.f15758g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy3)) {
            return false;
        }
        sy3 sy3Var = (sy3) obj;
        return nz1.m7903b(this.f15752a, sy3Var.f15752a) && nz1.m7903b(this.f15753b, sy3Var.f15753b) && this.f15754c == sy3Var.f15754c && this.f15755d == sy3Var.f15755d && this.f15756e.equals(sy3Var.f15756e) && this.f15757f.equals(sy3Var.f15757f) && nz1.m7903b(this.f15758g, sy3Var.f15758g);
    }

    public final int hashCode() {
        return this.f15758g.hashCode() + ba0.m1367f((this.f15756e.hashCode() + ((Long.hashCode(this.f15755d) + ((Integer.hashCode(this.f15754c) + ba0.m1367f(this.f15752a.hashCode() * 31, 31, this.f15753b)) * 31)) * 31)) * 31, 31, this.f15757f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionInfo(sessionId=");
        sb.append(this.f15752a);
        sb.append(", firstSessionId=");
        sb.append(this.f15753b);
        sb.append(", sessionIndex=");
        sb.append(this.f15754c);
        sb.append(", eventTimestampUs=");
        sb.append(this.f15755d);
        sb.append(", dataCollectionStatus=");
        sb.append(this.f15756e);
        sb.append(", firebaseInstallationId=");
        sb.append(this.f15757f);
        sb.append(", firebaseAuthenticationToken=");
        return ba0.m1379r(sb, this.f15758g, ')');
    }
}
