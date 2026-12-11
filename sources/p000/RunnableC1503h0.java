package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: h0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1503h0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final AbstractC2856u0 f6264a;

    /* JADX INFO: renamed from: b */
    public final ListenableFuture f6265b;

    public RunnableC1503h0(AbstractC2856u0 abstractC2856u0, ListenableFuture listenableFuture) {
        this.f6264a = abstractC2856u0;
        this.f6265b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6264a.f16647a != this) {
            return;
        }
        if (AbstractC2856u0.f16645f.mo3498c(this.f6264a, this, AbstractC2856u0.m10219h(this.f6265b))) {
            AbstractC2856u0.m10216e(this.f6264a, false);
        }
    }
}
