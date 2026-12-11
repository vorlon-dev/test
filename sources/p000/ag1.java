package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ag1 implements ww3 {

    /* JADX INFO: renamed from: a */
    public final String f279a;

    /* JADX INFO: renamed from: b */
    public final ww3 f280b;

    /* JADX INFO: renamed from: c */
    public final ww3 f281c;

    public ag1(String str, ww3 ww3Var, ww3 ww3Var2) {
        this.f279a = str;
        this.f280b = ww3Var;
        this.f281c = ww3Var2;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: b */
    public final boolean mo350b() {
        return false;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: c */
    public final int mo351c(String str) {
        str.getClass();
        Integer numM10606T0 = v74.m10606T0(str);
        if (numM10606T0 != null) {
            return numM10606T0.intValue();
        }
        C0522cg.m1952l(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: d */
    public final int mo352d() {
        return 2;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: e */
    public final String mo353e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag1)) {
            return false;
        }
        ag1 ag1Var = (ag1) obj;
        return this.f279a.equals(ag1Var.f279a) && this.f280b.equals(ag1Var.f280b) && this.f281c.equals(ag1Var.f281c);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: f */
    public final List mo354f(int i) {
        if (i >= 0) {
            return mr0.f10746a;
        }
        C0522cg.m1951k(vc4.m10665r(n32.m7639o(i, "Illegal index ", ", "), this.f279a, " expects only non-negative indices"));
        return null;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: g */
    public final ww3 mo355g(int i) {
        if (i < 0) {
            C0522cg.m1951k(vc4.m10665r(n32.m7639o(i, "Illegal index ", ", "), this.f279a, " expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.f280b;
        }
        if (i2 == 1) {
            return this.f281c;
        }
        C0522cg.m1953m("Unreached");
        return null;
    }

    @Override // p000.ww3
    public final List getAnnotations() {
        return mr0.f10746a;
    }

    @Override // p000.ww3
    public final yk3 getKind() {
        return d84.f3511q;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: h */
    public final String mo356h() {
        return this.f279a;
    }

    public final int hashCode() {
        return this.f281c.hashCode() + ((this.f280b.hashCode() + (this.f279a.hashCode() * 31)) * 31);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: i */
    public final boolean mo357i(int i) {
        if (i >= 0) {
            return false;
        }
        C0522cg.m1951k(vc4.m10665r(n32.m7639o(i, "Illegal index ", ", "), this.f279a, " expects only non-negative indices"));
        return false;
    }

    @Override // p000.ww3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return this.f279a + '(' + this.f280b + ", " + this.f281c + ')';
    }
}
