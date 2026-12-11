package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sx3 {

    /* JADX INFO: renamed from: a */
    public final p92 f15745a;

    /* JADX INFO: renamed from: b */
    public final Object f15746b;

    public sx3(p92 p92Var, Object obj) {
        this.f15745a = p92Var;
        this.f15746b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sx3.class == obj.getClass()) {
            sx3 sx3Var = (sx3) obj;
            if (tx3.m10184l(this.f15745a, sx3Var.f15745a) && tx3.m10184l(this.f15746b, sx3Var.f15746b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15745a, this.f15746b});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f15745a, "provider");
        u11VarM9565A.m10230b(this.f15746b, "config");
        return u11VarM9565A.toString();
    }
}
