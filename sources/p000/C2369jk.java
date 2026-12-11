package p000;

/* JADX INFO: renamed from: jk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2369jk extends ic0 {

    /* JADX INFO: renamed from: a */
    public final String f8506a;

    /* JADX INFO: renamed from: b */
    public final String f8507b;

    /* JADX INFO: renamed from: c */
    public final long f8508c;

    public C2369jk(long j, String str, String str2) {
        this.f8506a = str;
        this.f8507b = str2;
        this.f8508c = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ic0) {
            C2369jk c2369jk = (C2369jk) ((ic0) obj);
            if (this.f8506a.equals(c2369jk.f8506a) && this.f8507b.equals(c2369jk.f8507b) && this.f8508c == c2369jk.f8508c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f8506a.hashCode() ^ 1000003) * 1000003) ^ this.f8507b.hashCode()) * 1000003;
        long j = this.f8508c;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signal{name=");
        sb.append(this.f8506a);
        sb.append(", code=");
        sb.append(this.f8507b);
        sb.append(", address=");
        return n32.m7635k(sb, this.f8508c, "}");
    }
}
