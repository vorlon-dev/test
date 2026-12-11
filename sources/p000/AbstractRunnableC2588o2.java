package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: o2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC2588o2 extends v31 implements Runnable {

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ int f11541z = 0;

    /* JADX INFO: renamed from: x */
    public ListenableFuture f11542x;

    /* JADX INFO: renamed from: y */
    public Object f11543y;

    public AbstractRunnableC2588o2(ListenableFuture listenableFuture, Object obj) {
        listenableFuture.getClass();
        this.f11542x = listenableFuture;
        obj.getClass();
        this.f11543y = obj;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: c */
    public final void mo6375c() {
        ListenableFuture listenableFuture = this.f11542x;
        if ((listenableFuture != null) & (this.f16647a instanceof C3022y)) {
            listenableFuture.cancel(m10227p());
        }
        this.f11542x = null;
        this.f11543y = null;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: j */
    public final String mo6376j() {
        String str;
        ListenableFuture listenableFuture = this.f11542x;
        Object obj = this.f11543y;
        String strMo6376j = super.mo6376j();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (strMo6376j != null) {
                return str.concat(strMo6376j);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    /* JADX INFO: renamed from: q */
    public abstract Object mo7365q(Object obj, Object obj2);

    /* JADX INFO: renamed from: r */
    public abstract void mo7366r(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f11542x;
        Object obj = this.f11543y;
        if (((this.f16647a instanceof C3022y) | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.f11542x = null;
        if (listenableFuture.isCancelled()) {
            m10225n(listenableFuture);
            return;
        }
        try {
            try {
                Object objMo7365q = mo7365q(obj, va1.m10624b(listenableFuture));
                this.f11543y = null;
                mo7366r(objMo7365q);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    m10224m(th);
                } finally {
                    this.f11543y = null;
                }
            }
        } catch (Error e) {
            m10224m(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            m10224m(e2.getCause());
        } catch (Exception e3) {
            m10224m(e3);
        }
    }
}
