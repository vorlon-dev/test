package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mq3 {

    /* JADX INFO: renamed from: a */
    public final int f10735a;

    /* JADX INFO: renamed from: b */
    public final long f10736b;

    /* JADX INFO: renamed from: c */
    public final long f10737c;

    /* JADX INFO: renamed from: d */
    public final double f10738d;

    /* JADX INFO: renamed from: e */
    public final double f10739e;

    /* JADX INFO: renamed from: f */
    public final long f10740f;

    public /* synthetic */ mq3(int i, long j, long j2, double d, double d2, long j3, int i2, si0 si0Var) {
        this((i2 & 1) != 0 ? 5 : i, (i2 & 2) != 0 ? 1000L : j, (i2 & 4) != 0 ? 5000L : j2, (i2 & 8) != 0 ? 1.6d : d, (i2 & 16) != 0 ? 0.2d : d2, (i2 & 32) != 0 ? 15000L : j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mq3)) {
            return false;
        }
        mq3 mq3Var = (mq3) obj;
        return this.f10735a == mq3Var.f10735a && this.f10736b == mq3Var.f10736b && this.f10737c == mq3Var.f10737c && Double.compare(this.f10738d, mq3Var.f10738d) == 0 && Double.compare(this.f10739e, mq3Var.f10739e) == 0 && this.f10740f == mq3Var.f10740f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f10740f) + ((Double.hashCode(this.f10739e) + ((Double.hashCode(this.f10738d) + ((Long.hashCode(this.f10737c) + ((Long.hashCode(this.f10736b) + (Integer.hashCode(this.f10735a) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RetryPolicy(maxAttempts=" + this.f10735a + ", initialBackoffMillis=" + this.f10736b + ", maxBackoffMillis=" + this.f10737c + ", backoffMultiplier=" + this.f10738d + ", jitterFactor=" + this.f10739e + ", maxTotalBackoffMillis=" + this.f10740f + ')';
    }

    public mq3(int i, long j, long j2, double d, double d2, long j3) {
        this.f10735a = i;
        this.f10736b = j;
        this.f10737c = j2;
        this.f10738d = d;
        this.f10739e = d2;
        this.f10740f = j3;
    }

    public mq3() {
        this(0, 0L, 0L, 0.0d, 0.0d, 0L, 63, null);
    }
}
