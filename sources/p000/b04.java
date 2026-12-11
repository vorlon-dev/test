package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b04 extends AbstractC2898v0 {
    /* JADX INFO: renamed from: i */
    public final boolean m1304i(Object obj) {
        if (obj == null) {
            obj = AbstractC2898v0.f17383v;
        }
        if (!AbstractC2898v0.f17382f.mo3991g(this, null, obj)) {
            return false;
        }
        AbstractC2898v0.m10545c(this);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1305j(Throwable th) {
        if (!AbstractC2898v0.f17382f.mo3991g(this, null, new C0501c0(th))) {
            return false;
        }
        AbstractC2898v0.m10545c(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX INFO: renamed from: k */
    public final boolean m1306k(ListenableFuture listenableFuture) {
        C0501c0 c0501c0;
        listenableFuture.getClass();
        Object obj = this.f17384a;
        if (obj != null) {
            if (obj instanceof C3068z) {
                listenableFuture.cancel(((C3068z) obj).f20180a);
            }
        } else if (listenableFuture.isDone()) {
            if (AbstractC2898v0.f17382f.mo3991g(this, null, AbstractC2898v0.m10548f(listenableFuture))) {
                AbstractC2898v0.m10545c(this);
                return true;
            }
        } else {
            RunnableC1552i0 runnableC1552i0 = new RunnableC1552i0(this, listenableFuture);
            if (AbstractC2898v0.f17382f.mo3991g(this, null, runnableC1552i0)) {
                try {
                    listenableFuture.mo2193a(runnableC1552i0, um0.f17076a);
                    return true;
                } catch (Throwable th) {
                    try {
                        c0501c0 = new C0501c0(th);
                    } catch (Throwable unused) {
                        c0501c0 = C0501c0.f1919b;
                    }
                    AbstractC2898v0.f17382f.mo3991g(this, runnableC1552i0, c0501c0);
                    return true;
                }
            }
            obj = this.f17384a;
            if (obj instanceof C3068z) {
                listenableFuture.cancel(((C3068z) obj).f20180a);
            }
        }
        return false;
    }
}
