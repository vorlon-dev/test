package p000;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ob6 extends pa6 implements wa6 {

    /* JADX INFO: renamed from: v */
    public static final ow3 f11715v = new ow3(4);

    /* JADX INFO: renamed from: f */
    public final Exception f11716f;

    public ob6(UUID uuid, String str, Exception exc, lc6 lc6Var) {
        super("<missing root>", uuid, str, lc6Var);
        this.f11716f = exc;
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
        if (z) {
            AtomicReference atomicReference = fb6.f4933a;
        }
        return new sb6(str, this, dc6Var, z, lc6Var);
    }

    @Override // p000.wa6
    public final Exception zzf() {
        return this.f11716f;
    }

    @Override // p000.nc6
    public final dc6 zzh() {
        return cc6.f2175e;
    }
}
