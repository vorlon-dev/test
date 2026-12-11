package p000;

/* JADX INFO: renamed from: hj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1532hj {

    /* JADX INFO: renamed from: a */
    public final int f6629a;

    /* JADX INFO: renamed from: b */
    public final long f6630b;

    public C1532hj(int i, long j) {
        if (i == 0) {
            C0522cg.m1954n("Null status");
            throw null;
        }
        this.f6629a = i;
        this.f6630b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1532hj)) {
            return false;
        }
        C1532hj c1532hj = (C1532hj) obj;
        return ba0.m1364c(this.f6629a, c1532hj.f6629a) && this.f6630b == c1532hj.f6630b;
    }

    public final int hashCode() {
        int iM1357C = (ba0.m1357C(this.f6629a) ^ 1000003) * 1000003;
        long j = this.f6630b;
        return ((int) ((j >>> 32) ^ j)) ^ iM1357C;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        sb.append(ba0.m1359E(this.f6629a));
        sb.append(", nextRequestWaitMillis=");
        return n32.m7635k(sb, this.f6630b, "}");
    }
}
