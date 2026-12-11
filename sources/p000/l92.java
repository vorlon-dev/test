package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class l92 {

    /* JADX INFO: renamed from: a */
    public final List f9740a;

    /* JADX INFO: renamed from: b */
    public final C3045yf f9741b;

    /* JADX INFO: renamed from: c */
    public final Object f9742c;

    public l92(List list, C3045yf c3045yf, Object obj) {
        jd1.m6448t(list, "addresses");
        this.f9740a = Collections.unmodifiableList(new ArrayList(list));
        jd1.m6448t(c3045yf, "attributes");
        this.f9741b = c3045yf;
        this.f9742c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l92)) {
            return false;
        }
        l92 l92Var = (l92) obj;
        return tx3.m10184l(this.f9740a, l92Var.f9740a) && tx3.m10184l(this.f9741b, l92Var.f9741b) && tx3.m10184l(this.f9742c, l92Var.f9742c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9740a, this.f9741b, this.f9742c});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f9740a, "addresses");
        u11VarM9565A.m10230b(this.f9741b, "attributes");
        u11VarM9565A.m10230b(this.f9742c, "loadBalancingPolicyConfig");
        return u11VarM9565A.toString();
    }
}
