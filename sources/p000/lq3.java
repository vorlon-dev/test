package p000;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lq3 {

    /* JADX INFO: renamed from: a */
    public final int f10137a;

    /* JADX INFO: renamed from: b */
    public final long f10138b;

    /* JADX INFO: renamed from: c */
    public final long f10139c;

    /* JADX INFO: renamed from: d */
    public final double f10140d;

    /* JADX INFO: renamed from: e */
    public final Long f10141e;

    /* JADX INFO: renamed from: f */
    public final xr1 f10142f;

    public lq3(int i, long j, long j2, double d, Long l, Set set) {
        this.f10137a = i;
        this.f10138b = j;
        this.f10139c = j2;
        this.f10140d = d;
        this.f10141e = l;
        this.f10142f = xr1.m11376j(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lq3)) {
            return false;
        }
        lq3 lq3Var = (lq3) obj;
        return this.f10137a == lq3Var.f10137a && this.f10138b == lq3Var.f10138b && this.f10139c == lq3Var.f10139c && Double.compare(this.f10140d, lq3Var.f10140d) == 0 && tx3.m10184l(this.f10141e, lq3Var.f10141e) && tx3.m10184l(this.f10142f, lq3Var.f10142f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10137a), Long.valueOf(this.f10138b), Long.valueOf(this.f10139c), Double.valueOf(this.f10140d), this.f10141e, this.f10142f});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10232d("maxAttempts", String.valueOf(this.f10137a));
        u11VarM9565A.m10229a(this.f10138b, "initialBackoffNanos");
        u11VarM9565A.m10229a(this.f10139c, "maxBackoffNanos");
        u11VarM9565A.m10232d("backoffMultiplier", String.valueOf(this.f10140d));
        u11VarM9565A.m10230b(this.f10141e, "perAttemptRecvTimeoutNanos");
        u11VarM9565A.m10230b(this.f10142f, "retryableStatusCodes");
        return u11VarM9565A.toString();
    }
}
