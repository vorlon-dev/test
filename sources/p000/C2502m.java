package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2502m extends AbstractRunnableC2584o {
    @Override // p000.AbstractRunnableC2584o
    /* JADX INFO: renamed from: q */
    public final Object mo7355q(Object obj, Throwable th) {
        InterfaceC2915ve interfaceC2915ve = (InterfaceC2915ve) obj;
        ListenableFuture listenableFutureApply = interfaceC2915ve.apply(th);
        jd1.m6449u(listenableFutureApply, interfaceC2915ve, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s");
        return listenableFutureApply;
    }

    @Override // p000.AbstractRunnableC2584o
    /* JADX INFO: renamed from: r */
    public final void mo7356r(Object obj) {
        m10225n((ListenableFuture) obj);
    }
}
