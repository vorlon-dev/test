package p000;

import java.util.NoSuchElementException;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y74 extends c84 {

    /* JADX INFO: renamed from: e */
    public static final se3 f19471e = new se3((Supplier) new C2134iy(7));

    /* JADX INFO: renamed from: d */
    public final boolean f19472d;

    public y74(at0 at0Var) {
        boolean z;
        super(at0Var);
        if (at0Var instanceof u10) {
            for (at0 at0Var2 : ((u10) at0Var).f16660a) {
                if ((at0Var2 instanceof b84) || (at0Var2 instanceof a84)) {
                    z = true;
                }
            }
            z = false;
        } else {
            z = false;
        }
        this.f19472d = z;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        return this.f2114a.mo222a() * 10;
    }

    @Override // p000.c84, p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        boolean z = this.f19472d;
        at0 at0Var = this.f2114a;
        if (z) {
            gq0 gq0Var3 = gq0Var2.f20004a;
            for (gq0 gq0VarM4250M = gq0Var3 != null ? gq0Var3.m4250M() : gq0Var2; gq0VarM4250M != null; gq0VarM4250M = gq0VarM4250M.m11748p()) {
                if (gq0VarM4250M != gq0Var2 && at0Var.mo1228b(gq0Var2, gq0VarM4250M)) {
                    return true;
                }
            }
        }
        se3 se3Var = f19471e;
        du2 du2Var = (du2) se3Var.m9817g();
        if (du2Var.f3914f.isInstance(gq0Var2)) {
            du2Var.f3910b = gq0Var2;
        }
        du2Var.f3911c = gq0Var2;
        du2Var.f3912d = gq0Var2;
        du2Var.f3909a = gq0Var2;
        du2Var.f3913e = gq0Var2.mo4263x();
        while (du2Var.hasNext()) {
            try {
                du2Var.m3195a();
                yt2 yt2Var = du2Var.f3910b;
                if (yt2Var == null) {
                    throw new NoSuchElementException();
                }
                du2Var.f3912d = du2Var.f3911c;
                du2Var.f3911c = yt2Var;
                du2Var.f3913e = yt2Var.mo4263x();
                du2Var.f3910b = null;
                if (yt2Var != gq0Var2 && at0Var.m1230d(gq0Var2, yt2Var)) {
                    se3Var.m9824o(du2Var);
                    return true;
                }
            } catch (Throwable th) {
                se3Var.m9824o(du2Var);
                throw th;
            }
        }
        se3Var.m9824o(du2Var);
        return false;
    }

    @Override // p000.c84
    /* JADX INFO: renamed from: g */
    public final boolean mo223g(gq0 gq0Var, yt2 yt2Var) {
        return false;
    }

    public final String toString() {
        return String.format(":has(%s)", this.f2114a);
    }
}
