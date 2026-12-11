package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sw1 {

    /* JADX INFO: renamed from: a */
    public final String f15720a;

    /* JADX INFO: renamed from: b */
    public final rw1 f15721b;

    /* JADX INFO: renamed from: c */
    public final String f15722c;

    /* JADX INFO: renamed from: d */
    public final String f15723d;

    /* JADX INFO: renamed from: e */
    public final long f15724e;

    /* JADX INFO: renamed from: f */
    public final int f15725f;

    public sw1(String str, rw1 rw1Var, String str2, String str3, long j, int i) {
        str.getClass();
        str3.getClass();
        this.f15720a = str;
        this.f15721b = rw1Var;
        this.f15722c = str2;
        this.f15723d = str3;
        this.f15724e = j;
        this.f15725f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw1)) {
            return false;
        }
        sw1 sw1Var = (sw1) obj;
        return nz1.m7903b(this.f15720a, sw1Var.f15720a) && this.f15721b == sw1Var.f15721b && nz1.m7903b(this.f15722c, sw1Var.f15722c) && nz1.m7903b(this.f15723d, sw1Var.f15723d) && this.f15724e == sw1Var.f15724e && this.f15725f == sw1Var.f15725f;
    }

    public final int hashCode() {
        int iHashCode = this.f15720a.hashCode() * 31;
        rw1 rw1Var = this.f15721b;
        int iHashCode2 = (iHashCode + (rw1Var == null ? 0 : rw1Var.hashCode())) * 31;
        String str = this.f15722c;
        return Integer.hashCode(this.f15725f) + ((Long.hashCode(this.f15724e) + ba0.m1367f((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f15723d)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IngressRecord(id=");
        sb.append(this.f15720a);
        sb.append(", kind=");
        sb.append(this.f15721b);
        sb.append(", action=");
        sb.append(this.f15722c);
        sb.append(", payload=");
        sb.append(this.f15723d);
        sb.append(", createdAtMs=");
        sb.append(this.f15724e);
        sb.append(", attemptCount=");
        return ba0.m1378q(sb, this.f15725f, ')');
    }

    public /* synthetic */ sw1(String str, rw1 rw1Var, String str2, String str3, long j, int i, int i2, si0 si0Var) {
        this(str, rw1Var, str2, str3, j, (i2 & 32) != 0 ? 0 : i);
    }
}
