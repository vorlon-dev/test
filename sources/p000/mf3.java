package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mf3 implements gp1 {
    public static final C2520a Companion = new C2520a(null);

    /* JADX INFO: renamed from: b */
    public static volatile boolean f10545b;

    /* JADX INFO: renamed from: a */
    public final Context f10546a;

    public mf3(Context context) {
        context.getClass();
        this.f10546a = context;
    }

    /* JADX INFO: renamed from: a */
    public final SharedPreferences m7474a() {
        Companion.getClass();
        Context context = this.f10546a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        contextCreateDeviceProtectedStorageContext.getClass();
        SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("OneSignalStartupFlags", 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: b */
    public final Set m7475b() {
        try {
            if (f10545b) {
                throw new IllegalStateException("last startup flags commit failed");
            }
            Set<String> stringSet = m7474a().getStringSet("enabled", null);
            if (stringSet != null) {
                return h10.m4391g1(stringSet);
            }
            return null;
        } catch (Throwable th) {
            Log.w("OneSignal", "startup flags unreadable", th);
            throw th;
        }
    }

    /* JADX INFO: renamed from: mf3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2520a {
        public /* synthetic */ C2520a(si0 si0Var) {
            this();
        }

        private C2520a() {
        }
    }
}
