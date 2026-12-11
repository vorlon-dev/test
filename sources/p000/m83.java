package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class m83 extends nz1 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ nz1 f10411A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ o83 f10412B;

    public m83(o83 o83Var, nz1 nz1Var) {
        this.f10412B = o83Var;
        this.f10411A = nz1Var;
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: A */
    public final void mo7415A() {
        this.f10411A.mo7415A();
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: B */
    public final void mo7416B(int i) {
        this.f10411A.mo7416B(i);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: C */
    public final void mo7417C(int i, long j, long j2) {
        this.f10411A.mo7417C(i, j, j2);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: D */
    public final void mo7418D(long j) {
        this.f10411A.mo7418D(j);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: E */
    public final void mo3154E(long j) {
        this.f10411A.mo3154E(j);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: G */
    public final void mo7419G(j64 j64Var) {
        i83 i83Var = this.f10412B.f11662a;
        boolean zM6332f = j64Var.m6332f();
        l83 l83Var = i83Var.f7040a;
        if (l83Var.f9731e != null || l83Var.f9732f != null) {
            se3 se3Var = i83Var.f7041b;
            if (zM6332f) {
                ((AtomicLong) se3Var.f15404b).getAndIncrement();
            } else {
                ((AtomicLong) se3Var.f15405c).getAndIncrement();
            }
        }
        this.f10411A.mo7419G(j64Var);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: H */
    public final void mo7420H(C3045yf c3045yf, fl2 fl2Var) {
        this.f10411A.mo7420H(c3045yf, fl2Var);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: m */
    public final void mo7421m() {
        this.f10411A.mo7421m();
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: s */
    public final void mo7422s() {
        this.f10411A.mo7422s();
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: t */
    public final void mo7423t(int i) {
        this.f10411A.mo7423t(i);
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f10411A, "delegate");
        return u11VarM9565A.toString();
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: u */
    public final void mo7424u(int i, long j) {
        this.f10411A.mo7424u(i, j);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: v */
    public final void mo7425v(fl2 fl2Var) {
        this.f10411A.mo7425v(fl2Var);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: w */
    public final void mo7426w(long j) {
        this.f10411A.mo7426w(j);
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: x */
    public final void mo7427x(long j) {
        this.f10411A.mo7427x(j);
    }
}
