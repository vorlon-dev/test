package p000;

/* JADX INFO: renamed from: hk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1533hk extends gc0 {

    /* JADX INFO: renamed from: a */
    public final long f6650a;

    /* JADX INFO: renamed from: b */
    public final long f6651b;

    /* JADX INFO: renamed from: c */
    public final String f6652c;

    /* JADX INFO: renamed from: d */
    public final String f6653d;

    public C1533hk(long j, long j2, String str, String str2) {
        this.f6650a = j;
        this.f6651b = j2;
        this.f6652c = str;
        this.f6653d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gc0) {
            C1533hk c1533hk = (C1533hk) ((gc0) obj);
            if (this.f6650a == c1533hk.f6650a && this.f6651b == c1533hk.f6651b && this.f6652c.equals(c1533hk.f6652c)) {
                String str = c1533hk.f6653d;
                String str2 = this.f6653d;
                if (str2 != null ? str2.equals(str) : str == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f6650a;
        long j2 = this.f6651b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f6652c.hashCode()) * 1000003;
        String str = this.f6653d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BinaryImage{baseAddress=");
        sb.append(this.f6650a);
        sb.append(", size=");
        sb.append(this.f6651b);
        sb.append(", name=");
        sb.append(this.f6652c);
        sb.append(", uuid=");
        return vc4.m10665r(sb, this.f6653d, "}");
    }
}
