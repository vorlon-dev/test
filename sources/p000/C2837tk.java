package p000;

/* JADX INFO: renamed from: tk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2837tk extends rc0 {

    /* JADX INFO: renamed from: a */
    public final qc0 f16149a;

    /* JADX INFO: renamed from: b */
    public final String f16150b;

    /* JADX INFO: renamed from: c */
    public final String f16151c;

    /* JADX INFO: renamed from: d */
    public final long f16152d;

    public C2837tk(C2876uk c2876uk, String str, String str2, long j) {
        this.f16149a = c2876uk;
        this.f16150b = str;
        this.f16151c = str2;
        this.f16152d = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rc0) {
            C2837tk c2837tk = (C2837tk) ((rc0) obj);
            if (this.f16149a.equals(c2837tk.f16149a) && this.f16150b.equals(c2837tk.f16150b) && this.f16151c.equals(c2837tk.f16151c) && this.f16152d == c2837tk.f16152d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f16149a.hashCode() ^ 1000003) * 1000003) ^ this.f16150b.hashCode()) * 1000003) ^ this.f16151c.hashCode()) * 1000003;
        long j = this.f16152d;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb.append(this.f16149a);
        sb.append(", parameterKey=");
        sb.append(this.f16150b);
        sb.append(", parameterValue=");
        sb.append(this.f16151c);
        sb.append(", templateVersion=");
        return n32.m7635k(sb, this.f16152d, "}");
    }
}
