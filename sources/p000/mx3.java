package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mx3 extends tx3 {
    @Override // p000.tx3
    /* JADX INFO: renamed from: A */
    public final boolean mo7317A(nx3 nx3Var) {
        synchronized (nx3Var) {
            try {
                if (nx3Var.f11441c != 0) {
                    return false;
                }
                nx3Var.f11441c = -1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tx3
    /* JADX INFO: renamed from: B */
    public final void mo7318B(nx3 nx3Var) {
        synchronized (nx3Var) {
            nx3Var.f11441c = 0;
        }
    }
}
