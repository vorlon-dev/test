package p000;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rl0 extends AbstractC1505h2 implements ScheduledFuture {

    /* JADX INFO: renamed from: w */
    public final ScheduledFuture f14861w;

    public rl0(ql0 ql0Var) {
        this.f14861w = ql0Var.mo6855b(new r55(this, 11));
    }

    @Override // p000.AbstractC1505h2
    /* JADX INFO: renamed from: c */
    public final void mo4403c() {
        ScheduledFuture scheduledFuture = this.f14861w;
        Object obj = this.f6294a;
        scheduledFuture.cancel((obj instanceof C0456b2) && ((C0456b2) obj).f1257a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f14861w.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f14861w.getDelay(timeUnit);
    }
}
