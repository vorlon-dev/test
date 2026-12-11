package p000;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fb6 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f4933a;

    /* JADX INFO: renamed from: b */
    public static final t06 f4934b;

    /* JADX INFO: renamed from: c */
    public static final WeakHashMap f4935c;

    /* JADX INFO: renamed from: d */
    public static final mw0 f4936d;

    static {
        xr1.m11375i(5, "androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl");
        f4933a = new AtomicReference(bn3.f1643y);
        f4934b = new t06(2);
        f4935c = new WeakHashMap();
        f4936d = new mw0(9);
        new ArrayDeque();
        new ArrayDeque();
    }

    /* JADX INFO: renamed from: a */
    public static nc6 m3591a() {
        lc6 lc6VarM3593c = m3593c();
        nc6 nc6Var = lc6VarM3593c.f9796b;
        if (nc6Var != null && nc6Var != ub6.f16881v) {
            return nc6Var;
        }
        ow3 ow3Var = ob6.f11715v;
        UUID uuidM4472b = hb6.f6494c.m4472b();
        String strM8815b = pa6.m8815b(uuidM4472b);
        xr1 xr1Var = (xr1) f4933a.get();
        if (!xr1Var.isEmpty()) {
            xr1Var.forEach(new nb6(0));
        }
        return new ob6(uuidM4472b, strM8815b, ob6.f11715v, lc6VarM3593c);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX INFO: renamed from: b */
    public static nc6 m3592b(lc6 lc6Var, nc6 nc6Var) {
        boolean zEquals;
        lc6Var.getClass();
        nc6 nc6Var2 = lc6Var.f9796b;
        if (nc6Var2 != nc6Var) {
            if (nc6Var2 == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    zEquals = Trace.isEnabled();
                } else {
                    b66.f1358a.getClass();
                    f4934b.getClass();
                    String str = "false";
                    try {
                        str = (String) e66.f4128a.invoke(null, "tiktok_systrace", "false");
                    } catch (Exception e) {
                        Log.e("SystemProperties", "get error", e);
                    }
                    zEquals = str.equals("true");
                }
                lc6Var.f9795a = zEquals;
            }
            if (lc6Var.f9795a) {
                if (nc6Var2 != null) {
                    if (nc6Var != null) {
                        if (((pa6) nc6Var2).f13291a == nc6Var && !q65.m9074N(nc6Var2)) {
                            Trace.endSection();
                        } else if (nc6Var2 == ((pa6) nc6Var).f13291a && !q65.m9074N(nc6Var)) {
                            q65.m9075O(nc6Var);
                        }
                    }
                    q65.m9073M(nc6Var2);
                    if (nc6Var != null) {
                        q65.m9072L(nc6Var);
                    }
                } else if (nc6Var != null) {
                    q65.m9072L(nc6Var);
                }
            }
            if (nc6Var2 != nc6Var) {
                lc6Var.f9796b = nc6Var;
                return nc6Var2;
            }
        }
        return nc6Var;
    }

    /* JADX INFO: renamed from: c */
    public static lc6 m3593c() {
        return (lc6) f4936d.get();
    }
}
