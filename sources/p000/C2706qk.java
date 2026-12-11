package p000;

/* JADX INFO: renamed from: qk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2706qk extends oc0 {

    /* JADX INFO: renamed from: a */
    public final Double f14214a;

    /* JADX INFO: renamed from: b */
    public final int f14215b;

    /* JADX INFO: renamed from: c */
    public final boolean f14216c;

    /* JADX INFO: renamed from: d */
    public final int f14217d;

    /* JADX INFO: renamed from: e */
    public final long f14218e;

    /* JADX INFO: renamed from: f */
    public final long f14219f;

    public C2706qk(Double d, int i, boolean z, int i2, long j, long j2) {
        this.f14214a = d;
        this.f14215b = i;
        this.f14216c = z;
        this.f14217d = i2;
        this.f14218e = j;
        this.f14219f = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oc0) {
            oc0 oc0Var = (oc0) obj;
            Double d = this.f14214a;
            if (d != null ? d.equals(((C2706qk) oc0Var).f14214a) : ((C2706qk) oc0Var).f14214a == null) {
                C2706qk c2706qk = (C2706qk) oc0Var;
                if (this.f14215b == c2706qk.f14215b && this.f14216c == c2706qk.f14216c && this.f14217d == c2706qk.f14217d && this.f14218e == c2706qk.f14218e && this.f14219f == c2706qk.f14219f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Double d = this.f14214a;
        int iHashCode = ((((((((d == null ? 0 : d.hashCode()) ^ 1000003) * 1000003) ^ this.f14215b) * 1000003) ^ (this.f14216c ? 1231 : 1237)) * 1000003) ^ this.f14217d) * 1000003;
        long j = this.f14218e;
        long j2 = this.f14219f;
        return ((int) (j2 ^ (j2 >>> 32))) ^ ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Device{batteryLevel=");
        sb.append(this.f14214a);
        sb.append(", batteryVelocity=");
        sb.append(this.f14215b);
        sb.append(", proximityOn=");
        sb.append(this.f14216c);
        sb.append(", orientation=");
        sb.append(this.f14217d);
        sb.append(", ramUsed=");
        sb.append(this.f14218e);
        sb.append(", diskUsed=");
        return n32.m7635k(sb, this.f14219f, "}");
    }
}
