package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k92 {

    /* JADX INFO: renamed from: e */
    public static final k92 f9029e = new k92(null, null, j64.f8217e, false);

    /* JADX INFO: renamed from: a */
    public final rl5 f9030a;

    /* JADX INFO: renamed from: b */
    public final m00 f9031b;

    /* JADX INFO: renamed from: c */
    public final j64 f9032c;

    /* JADX INFO: renamed from: d */
    public final boolean f9033d;

    public k92(rl5 rl5Var, m00 m00Var, j64 j64Var, boolean z) {
        this.f9030a = rl5Var;
        this.f9031b = m00Var;
        jd1.m6448t(j64Var, "status");
        this.f9032c = j64Var;
        this.f9033d = z;
    }

    /* JADX INFO: renamed from: a */
    public static k92 m6702a(j64 j64Var) {
        jd1.m6443o(!j64Var.m6332f(), "error status shouldn't be OK");
        return new k92(null, null, j64Var, false);
    }

    /* JADX INFO: renamed from: b */
    public static k92 m6703b(rl5 rl5Var, o83 o83Var) {
        jd1.m6448t(rl5Var, "subchannel");
        return new k92(rl5Var, o83Var, j64.f8217e, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k92)) {
            return false;
        }
        k92 k92Var = (k92) obj;
        return tx3.m10184l(this.f9030a, k92Var.f9030a) && tx3.m10184l(this.f9032c, k92Var.f9032c) && tx3.m10184l(this.f9031b, k92Var.f9031b) && this.f9033d == k92Var.f9033d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9030a, this.f9032c, this.f9031b, Boolean.valueOf(this.f9033d)});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f9030a, "subchannel");
        u11VarM9565A.m10230b(this.f9031b, "streamTracerFactory");
        u11VarM9565A.m10230b(this.f9032c, "status");
        u11VarM9565A.m10231c("drop", this.f9033d);
        return u11VarM9565A.toString();
    }
}
