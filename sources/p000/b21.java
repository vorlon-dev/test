package p000;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.google.firebase.C0618a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b21 {
    public static final a21 Companion = new a21();

    /* JADX INFO: renamed from: a */
    public final C0618a f1259a;

    /* JADX INFO: renamed from: b */
    public final qz3 f1260b;

    public b21(C0618a c0618a, qz3 qz3Var, fa0 fa0Var, nz3 nz3Var) {
        c0618a.getClass();
        qz3Var.getClass();
        fa0Var.getClass();
        nz3Var.getClass();
        this.f1259a = c0618a;
        this.f1260b = qz3Var;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        c0618a.m2200a();
        Context applicationContext = c0618a.f2641a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(nz3Var);
            ym4.m11704s(u30.m10266a(fa0Var), null, new C2131iv(this, nz3Var, null, 7), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
