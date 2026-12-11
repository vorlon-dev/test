package p000;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nn0 implements on0 {

    /* JADX INFO: renamed from: a */
    public final ScheduledFuture f11274a;

    public nn0(ScheduledFuture scheduledFuture) {
        this.f11274a = scheduledFuture;
    }

    @Override // p000.on0
    public final void dispose() {
        this.f11274a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f11274a + ']';
    }
}
