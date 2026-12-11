package p000;

import android.os.HandlerThread;
import android.os.Looper;
import com.google.firebase.C0618a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fj5 {

    /* JADX INFO: renamed from: f */
    public static final zc2 f5097f = new zc2("TokenRefresher", "FirebaseAuth:");

    /* JADX INFO: renamed from: a */
    public final C0618a f5098a;

    /* JADX INFO: renamed from: b */
    public volatile long f5099b;

    /* JADX INFO: renamed from: c */
    public volatile long f5100c;

    /* JADX INFO: renamed from: d */
    public final pm2 f5101d;

    /* JADX INFO: renamed from: e */
    public final eo3 f5102e;

    public fj5(C0618a c0618a) {
        f5097f.m11953e("Initializing TokenRefresher", new Object[0]);
        lh0.m7228k(c0618a);
        this.f5098a = c0618a;
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        handlerThread.start();
        pm2 pm2Var = new pm2(handlerThread.getLooper(), 3, false);
        Looper.getMainLooper();
        this.f5101d = pm2Var;
        this.f5102e = new eo3(this, c0618a.getName());
    }

    /* JADX INFO: renamed from: a */
    public final void m3658a() {
        zc2 zc2Var = f5097f;
        long j = this.f5099b;
        h95.m4453e(this.f5098a).getClass();
        zc2Var.m11953e(ba0.m1372k(j - 300000, "Scheduling refresh for "), new Object[0]);
        this.f5101d.removeCallbacks(this.f5102e);
        long jCurrentTimeMillis = this.f5099b - System.currentTimeMillis();
        h95.m4453e(this.f5098a).getClass();
        this.f5100c = Math.max(jCurrentTimeMillis - 300000, 0L) / 1000;
        this.f5101d.postDelayed(this.f5102e, this.f5100c * 1000);
    }
}
