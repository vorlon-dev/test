package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: m2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2505m2 extends AbstractRunnableC2588o2 {
    @Override // p000.AbstractRunnableC2588o2
    /* JADX INFO: renamed from: q */
    public final Object mo7365q(Object obj, Object obj2) {
        InterfaceC2915ve interfaceC2915ve = (InterfaceC2915ve) obj;
        ListenableFuture listenableFutureApply = interfaceC2915ve.apply(obj2);
        jd1.m6449u(listenableFutureApply, interfaceC2915ve, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s");
        return listenableFutureApply;
    }

    @Override // p000.AbstractRunnableC2588o2
    /* JADX INFO: renamed from: r */
    public final void mo7366r(Object obj) {
        m10225n((ListenableFuture) obj);
    }
}
