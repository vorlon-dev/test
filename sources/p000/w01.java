package p000;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.C0618a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w01 {

    /* JADX INFO: renamed from: a */
    public final tb0 f18002a;

    public w01(tb0 tb0Var) {
        this.f18002a = tb0Var;
    }

    /* JADX INFO: renamed from: a */
    public static w01 m10790a() {
        w01 w01Var = (w01) C0618a.m2196e().m2202c(w01.class);
        if (w01Var != null) {
            return w01Var;
        }
        C0522cg.m1954n("FirebaseCrashlytics component is not present.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m10791b(boolean z) {
        tb0 tb0Var = this.f18002a;
        Boolean boolValueOf = Boolean.valueOf(z);
        C1466g5 c1466g5 = tb0Var.f16001b;
        synchronized (c1466g5) {
            c1466g5.f5613c = false;
            c1466g5.f5618h = boolValueOf;
            SharedPreferences.Editor editorEdit = ((SharedPreferences) c1466g5.f5614d).edit();
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", z);
            editorEdit.apply();
            synchronized (c1466g5.f5616f) {
                try {
                    boolean zM4045a = c1466g5.m4045a();
                    boolean z2 = c1466g5.f5612b;
                    if (zM4045a) {
                        if (!z2) {
                            ((TaskCompletionSource) c1466g5.f5617g).trySetResult(null);
                            c1466g5.f5612b = true;
                        }
                    } else if (z2) {
                        c1466g5.f5617g = new TaskCompletionSource();
                        c1466g5.f5612b = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
