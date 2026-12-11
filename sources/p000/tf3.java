package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tf3 implements ww3 {

    /* JADX INFO: renamed from: a */
    public final String f16071a;

    /* JADX INFO: renamed from: b */
    public final sf3 f16072b;

    public tf3(String str, sf3 sf3Var) {
        sf3Var.getClass();
        this.f16071a = str;
        this.f16072b = sf3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m10012a() {
        throw new IllegalStateException(vc4.m10665r(new StringBuilder("Primitive descriptor "), this.f16071a, " does not have elements"));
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
        m10012a();
        throw null;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: d */
    public final int mo352d() {
        return 0;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: e */
    public final String mo353e(int i) {
        m10012a();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf3)) {
            return false;
        }
        tf3 tf3Var = (tf3) obj;
        return this.f16071a.equals(tf3Var.f16071a) && nz1.m7903b(this.f16072b, tf3Var.f16072b);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: f */
    public final List mo354f(int i) {
        m10012a();
        throw null;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: g */
    public final ww3 mo355g(int i) {
        m10012a();
        throw null;
    }

    @Override // p000.ww3
    public final List getAnnotations() {
        return mr0.f10746a;
    }

    @Override // p000.ww3
    public final yk3 getKind() {
        return this.f16072b;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: h */
    public final String mo356h() {
        return this.f16071a;
    }

    public final int hashCode() {
        return (this.f16072b.hashCode() * 31) + this.f16071a.hashCode();
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: i */
    public final boolean mo357i(int i) {
        m10012a();
        throw null;
    }

    @Override // p000.ww3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return ba0.m1379r(new StringBuilder("PrimitiveDescriptor("), this.f16071a, ')');
    }
}
