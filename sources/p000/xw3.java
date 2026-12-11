package p000;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xw3 implements ww3, InterfaceC2716qu {

    /* JADX INFO: renamed from: a */
    public final ww3 f19245a;

    /* JADX INFO: renamed from: b */
    public final String f19246b;

    /* JADX INFO: renamed from: c */
    public final Set f19247c;

    public xw3(ww3 ww3Var) {
        ww3Var.getClass();
        this.f19245a = ww3Var;
        this.f19246b = ww3Var.mo356h() + '?';
        this.f19247c = tx3.m10179d(ww3Var);
    }

    @Override // p000.InterfaceC2716qu
    /* JADX INFO: renamed from: a */
    public final Set mo9407a() {
        return this.f19247c;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: b */
    public final boolean mo350b() {
        return true;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: c */
    public final int mo351c(String str) {
        str.getClass();
        return this.f19245a.mo351c(str);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: d */
    public final int mo352d() {
        return this.f19245a.mo352d();
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: e */
    public final String mo353e(int i) {
        return this.f19245a.mo353e(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xw3) {
            return nz1.m7903b(this.f19245a, ((xw3) obj).f19245a);
        }
        return false;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: f */
    public final List mo354f(int i) {
        return this.f19245a.mo354f(i);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: g */
    public final ww3 mo355g(int i) {
        return this.f19245a.mo355g(i);
    }

    @Override // p000.ww3
    public final List getAnnotations() {
        return this.f19245a.getAnnotations();
    }

    @Override // p000.ww3
    public final yk3 getKind() {
        return this.f19245a.getKind();
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: h */
    public final String mo356h() {
        return this.f19246b;
    }

    public final int hashCode() {
        return this.f19245a.hashCode() * 31;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: i */
    public final boolean mo357i(int i) {
        return this.f19245a.mo357i(i);
    }

    @Override // p000.ww3
    public final boolean isInline() {
        return this.f19245a.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f19245a);
        sb.append('?');
        return sb.toString();
    }
}
