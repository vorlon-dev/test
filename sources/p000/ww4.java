package p000;

import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.EnhancedIntentService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ww4 extends Binder {

    /* JADX INFO: renamed from: a */
    public final kl5 f18579a;

    public ww4(kl5 kl5Var) {
        this.f18579a = kl5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m11104a(xw4 xw4Var) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        ((EnhancedIntentService) this.f18579a.f9339b).processIntent(xw4Var.f19248a).addOnCompleteListener(new ExecutorC2605od(1), new eh1(xw4Var, 25));
    }
}
