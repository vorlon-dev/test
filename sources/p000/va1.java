package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class va1 {
    /* JADX INFO: renamed from: a */
    public static C2502m m10623a(ListenableFuture listenableFuture, Class cls, InterfaceC2915ve interfaceC2915ve, Executor executor) {
        int i = AbstractRunnableC2584o.f11495A;
        C2502m c2502m = new C2502m(listenableFuture, cls, interfaceC2915ve);
        listenableFuture.mo2193a(c2502m, gk5.m4220x(executor, c2502m));
        return c2502m;
    }

    /* JADX INFO: renamed from: b */
    public static Object m10624b(Future future) {
        Object obj;
        jd1.m6453y(future, "Future was expected to be done: %s", future.isDone());
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public static xq1 m10625c(Exception exc) {
        xq1 xq1Var = new xq1();
        xq1Var.m10224m(exc);
        return xq1Var;
    }

    /* JADX INFO: renamed from: d */
    public static yq1 m10626d(Object obj) {
        return obj == null ? yq1.f19927b : new yq1(obj);
    }

    /* JADX INFO: renamed from: e */
    public static ListenableFuture m10627e(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        ua1 ua1Var = new ua1();
        ua1Var.f16858w = listenableFuture;
        listenableFuture.mo2193a(ua1Var, vm0.f17763a);
        return ua1Var;
    }

    /* JADX INFO: renamed from: f */
    public static C2547n2 m10628f(ListenableFuture listenableFuture, x91 x91Var, Executor executor) {
        int i = AbstractRunnableC2588o2.f11541z;
        C2547n2 c2547n2 = new C2547n2(listenableFuture, x91Var);
        listenableFuture.mo2193a(c2547n2, gk5.m4220x(executor, c2547n2));
        return c2547n2;
    }

    /* JADX INFO: renamed from: g */
    public static C2505m2 m10629g(ListenableFuture listenableFuture, InterfaceC2915ve interfaceC2915ve, Executor executor) {
        int i = AbstractRunnableC2588o2.f11541z;
        executor.getClass();
        C2505m2 c2505m2 = new C2505m2(listenableFuture, interfaceC2915ve);
        listenableFuture.mo2193a(c2505m2, gk5.m4220x(executor, c2505m2));
        return c2505m2;
    }
}
