package p000;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sb6 extends ya6 implements wa6 {

    /* JADX INFO: renamed from: v */
    public final Exception f15339v;

    /* JADX INFO: renamed from: w */
    public final boolean f15340w;

    /* JADX WARN: Multi-variable type inference failed */
    public sb6(String str, wa6 wa6Var, dc6 dc6Var, boolean z, lc6 lc6Var) {
        super("<missing root>:".concat(str), (pa6) wa6Var, dc6.m3040a(dc6Var, cc6.f2176f), lc6Var);
        this.f15339v = wa6Var.zzf();
        this.f15340w = z;
    }

    @Override // p000.nc6
    /* JADX INFO: renamed from: l */
    public final nc6 mo7722l(String str, dc6 dc6Var, lc6 lc6Var) {
        AtomicReference atomicReference = fb6.f4933a;
        return mo8027s(str, dc6Var, true, lc6Var);
    }

    @Override // p000.wa6
    /* JADX INFO: renamed from: s */
    public final sb6 mo8027s(String str, dc6 dc6Var, boolean z, lc6 lc6Var) {
        boolean z2 = this.f15340w;
        if (z && !z2) {
            AtomicReference atomicReference = fb6.f4933a;
        }
        boolean z3 = true;
        if ((!z || z2) && !z2) {
            z3 = false;
        }
        return new sb6(str, this, dc6Var, z3, lc6Var);
    }

    @Override // p000.wa6
    public final Exception zzf() {
        return this.f15339v;
    }

    @Override // p000.nc6
    public final dc6 zzl() {
        return cc6.f2175e;
    }

    public sb6(UUID uuid, String str, String str2, dc6 dc6Var, Exception exc, lc6 lc6Var) {
        super("<missing root>:".concat(str2), uuid, str, dc6.m3040a(dc6Var, cc6.f2176f), lc6Var);
        this.f15339v = exc;
        this.f15340w = false;
    }
}
