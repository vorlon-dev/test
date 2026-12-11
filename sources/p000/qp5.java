package p000;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qp5 {

    /* JADX INFO: renamed from: h */
    public static volatile qp5 f14310h;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f14311a;

    /* JADX INFO: renamed from: b */
    public final AppMeasurementSdk f14312b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f14313c;

    /* JADX INFO: renamed from: d */
    public int f14314d;

    /* JADX INFO: renamed from: e */
    public boolean f14315e;

    /* JADX INFO: renamed from: f */
    public volatile qm5 f14316f;

    /* JADX INFO: renamed from: g */
    public volatile long f14317g;

    public qp5(Context context, Bundle bundle) {
        eu0 eu0Var = new eu0(this);
        int i = 1;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), eu0Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f14311a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f14312b = new AppMeasurementSdk(this);
        this.f14313c = new ArrayList();
        int i2 = 0;
        try {
            if (vx5.m10781v(context, tx3.m10171I(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, qp5.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f14315e = true;
                    Log.w("FA", "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        m9313a(new io5(this, context, bundle, i2));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w("FA", "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new rw0(this, i));
        }
    }

    /* JADX INFO: renamed from: c */
    public static qp5 m9312c(Context context, Bundle bundle) {
        lh0.m7228k(context);
        if (f14310h == null) {
            synchronized (qp5.class) {
                try {
                    if (f14310h == null) {
                        f14310h = new qp5(context, bundle == null ? new Bundle() : new Bundle(bundle));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14310h;
    }

    /* JADX INFO: renamed from: a */
    public final void m9313a(ip5 ip5Var) {
        this.f14311a.execute(ip5Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m9314b(Exception exc, boolean z, boolean z2) {
        this.f14315e |= z;
        if (z) {
            Log.w("FA", "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            m9313a(new io5(this, "Error with data collection. Data lost.", exc));
        }
        Log.w("FA", "Error with data collection. Data lost.", exc);
    }

    /* JADX INFO: renamed from: d */
    public final long m9315d() {
        mm5 mm5Var = new mm5();
        m9313a(new mo5(this, mm5Var, 2));
        Long l = (Long) mm5.m7537Q(mm5Var.m7540u(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
        int i = this.f14314d + 1;
        this.f14314d = i;
        return jNextLong + ((long) i);
    }
}
