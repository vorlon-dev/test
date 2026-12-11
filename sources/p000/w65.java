package p000;

import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w65 extends AbstractC1344e5 {

    /* JADX INFO: renamed from: c */
    public static final boolean f18082c;

    /* JADX INFO: renamed from: d */
    public static final boolean f18083d;

    /* JADX INFO: renamed from: e */
    public static final boolean f18084e;

    /* JADX INFO: renamed from: f */
    public static final AtomicReference f18085f;

    /* JADX INFO: renamed from: g */
    public static final AtomicLong f18086g;

    /* JADX INFO: renamed from: h */
    public static final ConcurrentLinkedQueue f18087h;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC1344e5 f18088b;

    static {
        String str = Build.FINGERPRINT;
        f18082c = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        f18083d = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        f18084e = "eng".equals(str3) || "userdebug".equals(str3);
        f18085f = new AtomicReference();
        f18086g = new AtomicLong();
        f18087h = new ConcurrentLinkedQueue();
    }

    /* JADX INFO: renamed from: e */
    public static void m10846e() {
        while (true) {
            u65 u65Var = (u65) f18087h.poll();
            if (u65Var == null) {
                return;
            }
            f18086g.getAndDecrement();
            w65 w65Var = u65Var.f16797a;
            yd6 yd6Var = u65Var.f16798b;
            le6 le6Var = yd6Var.f19620c;
            if ((le6Var != null && Boolean.TRUE.equals(le6Var.mo4042F(ke6.f9146g))) || w65Var.mo210b(yd6Var.f19618a)) {
                w65Var.mo211c(yd6Var);
            }
        }
    }

    @Override // p000.AbstractC1344e5
    /* JADX INFO: renamed from: b */
    public final boolean mo210b(Level level) {
        return this.f18088b == null || this.f18088b.mo210b(level);
    }

    @Override // p000.AbstractC1344e5
    /* JADX INFO: renamed from: c */
    public final void mo211c(yd6 yd6Var) {
        if (this.f18088b != null) {
            this.f18088b.mo211c(yd6Var);
            return;
        }
        if (f18086g.incrementAndGet() > 20) {
            f18087h.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        f18087h.offer(new u65(this, yd6Var));
        if (this.f18088b != null) {
            m10846e();
        }
    }

    @Override // p000.AbstractC1344e5
    /* JADX INFO: renamed from: d */
    public final void mo3307d(RuntimeException runtimeException, yd6 yd6Var) {
        if (this.f18088b != null) {
            this.f18088b.mo3307d(runtimeException, yd6Var);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
