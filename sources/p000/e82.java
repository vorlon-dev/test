package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e82 implements ww3 {

    /* JADX INFO: renamed from: a */
    public final ww3 f4146a;

    public e82(ww3 ww3Var) {
        this.f4146a = ww3Var;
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
        C0522cg.m1952l(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: d */
    public final int mo352d() {
        return 1;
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
        if (!(obj instanceof e82)) {
            return false;
        }
        e82 e82Var = (e82) obj;
        return nz1.m7903b(this.f4146a, e82Var.f4146a) && nz1.m7903b(mo356h(), e82Var.mo356h());
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: f */
    public final List mo354f(int i) {
        if (i >= 0) {
            return mr0.f10746a;
        }
        StringBuilder sbM7639o = n32.m7639o(i, "Illegal index ", ", ");
        sbM7639o.append(mo356h());
        sbM7639o.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM7639o.toString().toString());
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: g */
    public final ww3 mo355g(int i) {
        if (i >= 0) {
            return this.f4146a;
        }
        StringBuilder sbM7639o = n32.m7639o(i, "Illegal index ", ", ");
        sbM7639o.append(mo356h());
        sbM7639o.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM7639o.toString().toString());
    }

    @Override // p000.ww3
    public final List getAnnotations() {
        return mr0.f10746a;
    }

    @Override // p000.ww3
    public final yk3 getKind() {
        return d84.f3510p;
    }

    public final int hashCode() {
        return mo356h().hashCode() + (this.f4146a.hashCode() * 31);
    }

    @Override // p000.ww3
    /* JADX INFO: renamed from: i */
    public final boolean mo357i(int i) {
        if (i >= 0) {
            return false;
        }
        StringBuilder sbM7639o = n32.m7639o(i, "Illegal index ", ", ");
        sbM7639o.append(mo356h());
        sbM7639o.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM7639o.toString().toString());
    }

    @Override // p000.ww3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return mo356h() + '(' + this.f4146a + ')';
    }
}
