package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jr2 {

    /* JADX INFO: renamed from: a */
    public final j64 f8631a;

    /* JADX INFO: renamed from: b */
    public final Object f8632b;

    public jr2(j64 j64Var) {
        this.f8632b = null;
        jd1.m6448t(j64Var, "status");
        this.f8631a = j64Var;
        jd1.m6437l(j64Var, "cannot use OK status: %s", !j64Var.m6332f());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jr2.class == obj.getClass()) {
            jr2 jr2Var = (jr2) obj;
            if (tx3.m10184l(this.f8631a, jr2Var.f8631a) && tx3.m10184l(this.f8632b, jr2Var.f8632b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8631a, this.f8632b});
    }

    public final String toString() {
        Object obj = this.f8632b;
        if (obj != null) {
            u11 u11VarM9565A = rl5.m9565A(this);
            u11VarM9565A.m10230b(obj, "config");
            return u11VarM9565A.toString();
        }
        u11 u11VarM9565A2 = rl5.m9565A(this);
        u11VarM9565A2.m10230b(this.f8631a, "error");
        return u11VarM9565A2.toString();
    }

    public jr2(Object obj) {
        this.f8632b = obj;
        this.f8631a = null;
    }
}
