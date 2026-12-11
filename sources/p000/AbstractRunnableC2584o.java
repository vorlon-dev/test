package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: o */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC2584o extends v31 implements Runnable {

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ int f11495A = 0;

    /* JADX INFO: renamed from: x */
    public ListenableFuture f11496x;

    /* JADX INFO: renamed from: y */
    public Class f11497y;

    /* JADX INFO: renamed from: z */
    public Object f11498z;

    public AbstractRunnableC2584o(ListenableFuture listenableFuture, Class cls, Object obj) {
        this.f11496x = listenableFuture;
        this.f11497y = cls;
        this.f11498z = obj;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: c */
    public final void mo6375c() {
        ListenableFuture listenableFuture = this.f11496x;
        if ((listenableFuture != null) & (this.f16647a instanceof C3022y)) {
            listenableFuture.cancel(m10227p());
        }
        this.f11496x = null;
        this.f11497y = null;
        this.f11498z = null;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: j */
    public final String mo6376j() {
        String str;
        ListenableFuture listenableFuture = this.f11496x;
        Class cls = this.f11497y;
        Object obj = this.f11498z;
        String strMo6376j = super.mo6376j();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strMo6376j != null) {
                return str.concat(strMo6376j);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    /* JADX INFO: renamed from: q */
    public abstract Object mo7355q(Object obj, Throwable th);

    /* JADX INFO: renamed from: r */
    public abstract void mo7356r(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10624b;
        ListenableFuture listenableFuture = this.f11496x;
        Class cls = this.f11497y;
        Object obj = this.f11498z;
        if (((obj == null) || ((listenableFuture == null) | (cls == null))) || (this.f16647a instanceof C3022y)) {
            return;
        }
        this.f11496x = null;
        try {
            th = listenableFuture instanceof AbstractC2856u0 ? ((AbstractC2856u0) listenableFuture).m10226o() : null;
            objM10624b = th == null ? va1.m10624b(listenableFuture) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + listenableFuture.getClass() + " threw " + e.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            m10223l(objM10624b);
            return;
        }
        if (!cls.isInstance(th)) {
            m10225n(listenableFuture);
            return;
        }
        try {
            Object objMo7355q = mo7355q(obj, th);
            this.f11497y = null;
            this.f11498z = null;
            mo7356r(objMo7355q);
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                m10224m(th2);
            } finally {
                this.f11497y = null;
                this.f11498z = null;
            }
        }
    }
}
