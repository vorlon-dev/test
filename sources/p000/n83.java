package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class n83 extends nz1 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ o83 f11030A;

    public n83(o83 o83Var) {
        this.f11030A = o83Var;
    }

    @Override // p000.nz1
    /* JADX INFO: renamed from: G */
    public final void mo7419G(j64 j64Var) {
        i83 i83Var = this.f11030A.f11662a;
        boolean zM6332f = j64Var.m6332f();
        l83 l83Var = i83Var.f7040a;
        if (l83Var.f9731e == null && l83Var.f9732f == null) {
            return;
        }
        se3 se3Var = i83Var.f7041b;
        if (zM6332f) {
            ((AtomicLong) se3Var.f15404b).getAndIncrement();
        } else {
            ((AtomicLong) se3Var.f15405c).getAndIncrement();
        }
    }
}
