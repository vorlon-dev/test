package p000;

import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.FlutterError;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ob0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tb0 f11706b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FlutterError f11707c;

    public /* synthetic */ ob0(tb0 tb0Var, FlutterError flutterError, int i) {
        this.f11705a = i;
        switch (i) {
            case 1:
                break;
            default:
                Map map = Collections.EMPTY_MAP;
                break;
        }
        this.f11706b = tb0Var;
        this.f11707c = flutterError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11705a;
        tb0 tb0Var = this.f11706b;
        switch (i) {
            case 0:
                Map map = Collections.EMPTY_MAP;
                mb0 mb0Var = tb0Var.f16007h;
                Thread threadCurrentThread = Thread.currentThread();
                mb0Var.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                cd0 cd0Var = mb0Var.f10452n;
                if (cd0Var == null || !cd0Var.f2182e.get()) {
                    long j = jCurrentTimeMillis / 1000;
                    String strM7442g = mb0Var.m7442g();
                    if (strM7442g != null) {
                        nt0 nt0Var = new nt0(strM7442g, j, map);
                        ez3 ez3Var = mb0Var.f10451m;
                        ez3Var.getClass();
                        String strConcat = "Persisting non-fatal event for session ".concat(strM7442g);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", strConcat, null);
                        }
                        ez3Var.m3492g(this.f11707c, threadCurrentThread, "error", nt0Var, false);
                    } else {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                    }
                }
                break;
            default:
                mb0 mb0Var2 = tb0Var.f16007h;
                wx4 wx4Var = tb0Var.f16002c;
                mb0Var2.m7446k("com.crashlytics.on-demand.recorded-exceptions", Integer.toString(((AtomicInteger) wx4Var.f18595b).get()));
                tb0Var.f16007h.m7446k("com.crashlytics.on-demand.dropped-exceptions", Integer.toString(((AtomicInteger) wx4Var.f18596c).get()));
                mb0 mb0Var3 = tb0Var.f16007h;
                Thread threadCurrentThread2 = Thread.currentThread();
                C2527ml c2527ml = mb0Var3.f10453o;
                if (c2527ml != null) {
                    mb0Var3.m7444i(c2527ml, threadCurrentThread2, this.f11707c, true);
                } else {
                    Log.w("FirebaseCrashlytics", "settingsProvider not set", null);
                }
                break;
        }
    }
}
