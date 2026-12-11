package p000;

/* JADX INFO: renamed from: dl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1319dl {

    /* JADX INFO: renamed from: f */
    public static final C1319dl f3768f = new C1319dl(10485760, 200, 10000, 604800000, 81920);

    /* JADX INFO: renamed from: a */
    public final long f3769a;

    /* JADX INFO: renamed from: b */
    public final int f3770b;

    /* JADX INFO: renamed from: c */
    public final int f3771c;

    /* JADX INFO: renamed from: d */
    public final long f3772d;

    /* JADX INFO: renamed from: e */
    public final int f3773e;

    public C1319dl(long j, int i, int i2, long j2, int i3) {
        this.f3769a = j;
        this.f3770b = i;
        this.f3771c = i2;
        this.f3772d = j2;
        this.f3773e = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1319dl) {
            C1319dl c1319dl = (C1319dl) obj;
            if (this.f3769a == c1319dl.f3769a && this.f3770b == c1319dl.f3770b && this.f3771c == c1319dl.f3771c && this.f3772d == c1319dl.f3772d && this.f3773e == c1319dl.f3773e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f3769a;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f3770b) * 1000003) ^ this.f3771c) * 1000003;
        long j2 = this.f3772d;
        return this.f3773e ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f3769a);
        sb.append(", loadBatchSize=");
        sb.append(this.f3770b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f3771c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f3772d);
        sb.append(", maxBlobByteSizePerRow=");
        return n32.m7630f(this.f3773e, "}", sb);
    }
}
