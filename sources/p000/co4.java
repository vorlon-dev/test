package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class co4 extends ha0 {

    /* JADX INFO: renamed from: b */
    public static final co4 f2374b = new co4();

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        iy4 iy4Var = (iy4) fa0Var.get(iy4.f7637b);
        if (iy4Var != null) {
            iy4Var.f7638a = true;
        } else {
            a34.m138k("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // p000.ha0
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
