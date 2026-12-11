package p000;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u25 implements InterfaceC2967wn {

    /* JADX INFO: renamed from: a */
    public final WeakReference f16684a;

    /* JADX INFO: renamed from: b */
    public final C2826t9 f16685b;

    /* JADX INFO: renamed from: c */
    public final boolean f16686c;

    public u25(z25 z25Var, C2826t9 c2826t9, boolean z) {
        this.f16684a = new WeakReference(z25Var);
        this.f16685b = c2826t9;
        this.f16686c = z;
    }

    @Override // p000.InterfaceC2967wn
    /* JADX INFO: renamed from: a */
    public final void mo7648a(n60 n60Var) {
        z25 z25Var = (z25) this.f16684a.get();
        if (z25Var == null) {
            return;
        }
        Lock lock = z25Var.f20248b;
        lh0.m7231n(Looper.myLooper() == z25Var.f20247a.f6335y.f2023v, "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        lock.lock();
        try {
            if (z25Var.m11876j(0)) {
                if (!n60Var.m7672j()) {
                    z25Var.m11872f(n60Var, this.f16685b, this.f16686c);
                }
                if (z25Var.m11877m()) {
                    z25Var.m11870c();
                }
            }
        } finally {
            lock.unlock();
        }
    }
}
