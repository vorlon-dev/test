package p000;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: ov */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2630ov implements InterfaceC2674pv {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12948a;

    /* JADX INFO: renamed from: b */
    public final Object f12949b;

    public /* synthetic */ C2630ov(Object obj, int i) {
        this.f12948a = i;
        this.f12949b = obj;
    }

    @Override // p000.InterfaceC2674pv
    /* JADX INFO: renamed from: a */
    public final void mo7531a(Throwable th) {
        int i = this.f12948a;
        Object obj = this.f12949b;
        switch (i) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((n91) obj).invoke(th);
                break;
            default:
                ((on0) obj).dispose();
                break;
        }
    }

    public final String toString() {
        int i = this.f12948a;
        Object obj = this.f12949b;
        switch (i) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((n91) obj).getClass().getSimpleName() + '@' + lh0.m7241z(this) + ']';
            default:
                return "DisposeOnCancel[" + ((on0) obj) + ']';
        }
    }
}
