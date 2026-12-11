package p000;

import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: ef */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1386ef implements Runnable {

    /* JADX INFO: renamed from: w */
    public static final ThreadPoolExecutor f4284w;

    /* JADX INFO: renamed from: x */
    public static pm2 f4285x;

    /* JADX INFO: renamed from: y */
    public static volatile ThreadPoolExecutor f4286y;

    /* JADX INFO: renamed from: a */
    public final ta1 f4287a;

    /* JADX INFO: renamed from: b */
    public final nm2 f4288b;

    /* JADX INFO: renamed from: c */
    public volatile int f4289c = 1;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f4290d = new AtomicBoolean();

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f4291e = new AtomicBoolean();

    /* JADX INFO: renamed from: f */
    public final CountDownLatch f4292f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ j55 f4293v;

    static {
        ek0 ek0Var = new ek0(1);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), ek0Var);
        f4284w = threadPoolExecutor;
        f4286y = threadPoolExecutor;
    }

    public RunnableC1386ef(j55 j55Var) {
        this.f4293v = j55Var;
        ta1 ta1Var = new ta1(this, 1);
        this.f4287a = ta1Var;
        this.f4288b = new nm2(this, ta1Var);
        this.f4292f = new CountDownLatch(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m3375a() {
        j55 j55Var = this.f4293v;
        Iterator it = j55Var.f8202j.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((GoogleApiClient) it.next()).mo1817c(j55Var)) {
                i++;
            }
        }
        try {
            j55Var.f8201i.tryAcquire(i, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3376b(Object obj) {
        pm2 pm2Var;
        synchronized (RunnableC1386ef.class) {
            try {
                if (f4285x == null) {
                    f4285x = new pm2(Looper.getMainLooper(), 0, false);
                }
                pm2Var = f4285x;
            } catch (Throwable th) {
                throw th;
            }
        }
        pm2Var.obtainMessage(1, new om2(this, obj)).sendToTarget();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4293v.m6311b();
    }
}
