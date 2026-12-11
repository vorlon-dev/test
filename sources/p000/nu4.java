package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nu4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ju4 f11402a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ju4 f11403b;

    public nu4(ju4 ju4Var, ju4 ju4Var2) {
        this.f11402a = ju4Var;
        this.f11403b = ju4Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m7867a() {
        ju4 ju4Var = this.f11402a;
        synchronized (ju4Var.f8727l) {
            ju4Var.f8728m = true;
            ju4Var.f8731p = true;
            Unit unit = Unit.INSTANCE;
        }
        this.f11402a.m6594f();
    }
}
