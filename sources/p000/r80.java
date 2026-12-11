package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r80 implements ww3 {

    /* JADX INFO: renamed from: a */
    public final yw3 f14647a;

    /* JADX INFO: renamed from: b */
    public final d42 f14648b;

    /* JADX INFO: renamed from: c */
    public final String f14649c;

    public r80(yw3 yw3Var, d42 d42Var) {
        d42Var.getClass();
        this.f14647a = yw3Var;
        this.f14648b = d42Var;
        this.f14649c = yw3Var.f20082a + '<' + ((C1337dz) d42Var).m3239f() + '>';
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
        return this.f14647a.mo351c(str);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: d */
    public final int mo352d() {
        return this.f14647a.f20084c;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: e */
    public final String mo353e(int i) {
        return this.f14647a.f20087f[i];
    }

    public final boolean equals(Object obj) {
        r80 r80Var = obj instanceof r80 ? (r80) obj : null;
        return r80Var != null && this.f14647a.equals(r80Var.f14647a) && nz1.m7903b(r80Var.f14648b, this.f14648b);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: f */
    public final List mo354f(int i) {
        return this.f14647a.f20089h[i];
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: g */
    public final ww3 mo355g(int i) {
        return this.f14647a.f20088g[i];
    }

    @Override // p000.ww3
    public final List getAnnotations() {
        return this.f14647a.f20085d;
    }

    @Override // p000.ww3
    public final yk3 getKind() {
        return this.f14647a.f20083b;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: h */
    public final String mo356h() {
        return this.f14649c;
    }

    public final int hashCode() {
        return this.f14649c.hashCode() + (((C1337dz) this.f14648b).hashCode() * 31);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: i */
    public final boolean mo357i(int i) {
        return this.f14647a.f20090i[i];
    }

    @Override // p000.ww3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f14648b + ", original: " + this.f14647a + ')';
    }
}
