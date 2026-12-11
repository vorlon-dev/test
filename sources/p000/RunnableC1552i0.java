package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: i0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1552i0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final b04 f6879a;

    /* JADX INFO: renamed from: b */
    public final ListenableFuture f6880b;

    public RunnableC1552i0(b04 b04Var, ListenableFuture listenableFuture) {
        this.f6879a = b04Var;
        this.f6880b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6879a.f17384a != this) {
            return;
        }
        if (AbstractC2898v0.f17382f.mo3991g(this.f6879a, this, AbstractC2898v0.m10548f(this.f6880b))) {
            AbstractC2898v0.m10545c(this.f6879a);
        }
    }
}
