package p000;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pg1 {

    /* JADX INFO: renamed from: a */
    public final int f13424a;

    /* JADX INFO: renamed from: b */
    public final long f13425b;

    /* JADX INFO: renamed from: c */
    public final xr1 f13426c;

    public pg1(int i, long j, Set set) {
        this.f13424a = i;
        this.f13425b = j;
        this.f13426c = xr1.m11376j(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pg1.class != obj.getClass()) {
            return false;
        }
        pg1 pg1Var = (pg1) obj;
        return this.f13424a == pg1Var.f13424a && this.f13425b == pg1Var.f13425b && tx3.m10184l(this.f13426c, pg1Var.f13426c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f13424a), Long.valueOf(this.f13425b), this.f13426c});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10232d("maxAttempts", String.valueOf(this.f13424a));
        u11VarM9565A.m10229a(this.f13425b, "hedgingDelayNanos");
        u11VarM9565A.m10230b(this.f13426c, "nonFatalStatusCodes");
        return u11VarM9565A.toString();
    }
}
