package p000;

/* JADX INFO: renamed from: yl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3051yl {

    /* JADX INFO: renamed from: a */
    public final long f19822a;

    /* JADX INFO: renamed from: b */
    public final long f19823b;

    /* JADX INFO: renamed from: c */
    public final long f19824c;

    public C3051yl(long j, long j2, long j3) {
        this.f19822a = j;
        this.f19823b = j2;
        this.f19824c = j3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3051yl) {
            C3051yl c3051yl = (C3051yl) obj;
            if (this.f19822a == c3051yl.f19822a && this.f19823b == c3051yl.f19823b && this.f19824c == c3051yl.f19824c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f19822a;
        long j2 = this.f19823b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f19824c;
        return ((int) ((j3 >>> 32) ^ j3)) ^ i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupTime{epochMillis=");
        sb.append(this.f19822a);
        sb.append(", elapsedRealtime=");
        sb.append(this.f19823b);
        sb.append(", uptimeMillis=");
        return n32.m7635k(sb, this.f19824c, "}");
    }
}
