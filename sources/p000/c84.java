package p000;

import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c84 extends at0 {

    /* JADX INFO: renamed from: a */
    public final at0 f2114a;

    /* JADX INFO: renamed from: b */
    public boolean f2115b;

    /* JADX INFO: renamed from: c */
    public final bs0 f2116c = new bs0(new C2134iy(6), 2);

    public c84(at0 at0Var) {
        this.f2114a = at0Var;
        this.f2115b = at0Var.mo1232f();
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        return mo223g(gq0Var, gq0Var2);
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: c */
    public final boolean mo1229c(gq0 gq0Var, j62 j62Var) {
        return mo223g(gq0Var, j62Var);
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: e */
    public void mo1231e() {
        this.f2116c.remove();
        this.f2114a.mo1231e();
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: f */
    public final boolean mo1232f() {
        return this.f2115b;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo223g(gq0 gq0Var, yt2 yt2Var);

    /* JADX INFO: renamed from: h */
    public final boolean m1865h(final gq0 gq0Var, yt2 yt2Var) {
        return ((Boolean) ((Map) ((Map) this.f2116c.get()).computeIfAbsent(gq0Var, new ib0(6))).computeIfAbsent(yt2Var, new Function() { // from class: w74
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.f18132a.f2114a.m1230d(gq0Var, (yt2) obj));
            }
        })).booleanValue();
    }
}
