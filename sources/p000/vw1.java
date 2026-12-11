package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vw1 extends yd3 {

    /* JADX INFO: renamed from: l */
    public final boolean f17904l;

    public vw1(String str, ww1 ww1Var) {
        super(str, ww1Var, 1);
        this.f17904l = true;
    }

    @Override // p000.yd3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vw1) {
            ww3 ww3Var = (ww3) obj;
            if (this.f19603a.equals(ww3Var.mo356h())) {
                vw1 vw1Var = (vw1) obj;
                if (vw1Var.f17904l && Arrays.equals((ww3[]) this.f19612j.getValue(), (ww3[]) vw1Var.f19612j.getValue())) {
                    int iMo352d = ww3Var.mo352d();
                    int i = this.f19605c;
                    if (i == iMo352d) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (nz1.m7903b(mo355g(i2).mo356h(), ww3Var.mo355g(i2).mo356h()) && nz1.m7903b(mo355g(i2).getKind(), ww3Var.mo355g(i2).getKind())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.yd3
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // p000.yd3, p000.ww3
    public final boolean isInline() {
        return this.f17904l;
    }
}
