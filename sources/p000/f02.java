package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f02 extends t12 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4712f = AtomicIntegerFieldUpdater.newUpdater(f02.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e */
    public final n91 f4713e;

    public f02(n91 n91Var) {
        this.f4713e = n91Var;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: i */
    public final boolean mo3502i() {
        return true;
    }

    @Override // p000.t12
    /* JADX INFO: renamed from: j */
    public final void mo3503j(Throwable th) {
        if (f4712f.compareAndSet(this, 0, 1)) {
            this.f4713e.invoke(th);
        }
    }
}
