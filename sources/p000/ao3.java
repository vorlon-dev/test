package p000;

import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ao3 {

    /* JADX INFO: renamed from: a */
    public final double f1026a;

    /* JADX INFO: renamed from: b */
    public final double f1027b;

    /* JADX INFO: renamed from: c */
    public final long f1028c;

    /* JADX INFO: renamed from: d */
    public final long f1029d;

    /* JADX INFO: renamed from: e */
    public final int f1030e;

    /* JADX INFO: renamed from: f */
    public final ArrayBlockingQueue f1031f;

    /* JADX INFO: renamed from: g */
    public final ThreadPoolExecutor f1032g;

    /* JADX INFO: renamed from: h */
    public final w92 f1033h;

    /* JADX INFO: renamed from: i */
    public final wx4 f1034i;

    /* JADX INFO: renamed from: j */
    public int f1035j;

    /* JADX INFO: renamed from: k */
    public long f1036k;

    public ao3(w92 w92Var, d04 d04Var, wx4 wx4Var) {
        double d = d04Var.f3354d;
        double d2 = d04Var.f3355e;
        long j = ((long) d04Var.f3356f) * 1000;
        this.f1026a = d;
        this.f1027b = d2;
        this.f1028c = j;
        this.f1033h = w92Var;
        this.f1034i = wx4Var;
        this.f1029d = SystemClock.elapsedRealtime();
        int i = (int) d;
        this.f1030e = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.f1031f = arrayBlockingQueue;
        this.f1032g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f1035j = 0;
        this.f1036k = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final int m1195a() {
        if (this.f1036k == 0) {
            this.f1036k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f1036k) / this.f1028c);
        int size = this.f1031f.size();
        int i = this.f1035j;
        int iMin = size == this.f1030e ? Math.min(100, i + iCurrentTimeMillis) : Math.max(0, i - iCurrentTimeMillis);
        if (this.f1035j != iMin) {
            this.f1035j = iMin;
            this.f1036k = System.currentTimeMillis();
        }
        return iMin;
    }

    /* JADX INFO: renamed from: b */
    public final void m1196b(C2566nj c2566nj, TaskCompletionSource taskCompletionSource) {
        String str = "Sending report through Google DataTransport: " + c2566nj.f11182b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
        this.f1033h.m10902f(new C0038al(c2566nj.f11181a, wf3.f18292c, null), new ik0(this, taskCompletionSource, SystemClock.elapsedRealtime() - this.f1029d < 2000, c2566nj));
    }
}
