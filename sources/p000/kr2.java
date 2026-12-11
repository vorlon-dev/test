package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kr2 {

    /* JADX INFO: renamed from: a */
    public final List f9416a;

    /* JADX INFO: renamed from: b */
    public final C3045yf f9417b;

    /* JADX INFO: renamed from: c */
    public final jr2 f9418c;

    public kr2(List list, C3045yf c3045yf, jr2 jr2Var) {
        this.f9416a = Collections.unmodifiableList(new ArrayList(list));
        jd1.m6448t(c3045yf, "attributes");
        this.f9417b = c3045yf;
        this.f9418c = jr2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kr2)) {
            return false;
        }
        kr2 kr2Var = (kr2) obj;
        return tx3.m10184l(this.f9416a, kr2Var.f9416a) && tx3.m10184l(this.f9417b, kr2Var.f9417b) && tx3.m10184l(this.f9418c, kr2Var.f9418c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9416a, this.f9417b, this.f9418c});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f9416a, "addresses");
        u11VarM9565A.m10230b(this.f9417b, "attributes");
        u11VarM9565A.m10230b(this.f9418c, "serviceConfig");
        return u11VarM9565A.toString();
    }
}
