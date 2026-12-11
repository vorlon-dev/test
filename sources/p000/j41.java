package p000;

import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.FlutterError;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j41 {
    /* JADX INFO: renamed from: a */
    public static void m6245a(FlutterError flutterError) {
        tb0 tb0Var = w01.m10790a().f18002a;
        StringBuilder sb = new StringBuilder("Recorded on-demand fatal events: ");
        wx4 wx4Var = tb0Var.f16002c;
        sb.append(((AtomicInteger) wx4Var.f18595b).get());
        String string = sb.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", string, null);
        }
        String str = "Dropped on-demand fatal events: " + ((AtomicInteger) wx4Var.f18596c).get();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
        tb0Var.f16015p.f5782a.m3047d(new ob0(tb0Var, flutterError, 1));
    }

    /* JADX INFO: renamed from: b */
    public static void m6246b(List list) {
        list.getClass();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            tb0 tb0Var = w01.m10790a().f18002a;
            tb0Var.f16015p.f5782a.m3047d(new pb0(tb0Var, n32.m7629e(i2, "com.crashlytics.flutter.build-id."), (String) obj, 1));
            i = i2;
        }
    }
}
