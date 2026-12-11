package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000.ix4;
import p000.xc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    private static final String TAG = xc2.m11247j("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        xc2.m11246h().m11249c(TAG, "Received intent " + intent);
        try {
            ix4 ix4VarM5792b = ix4.m5792b(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            synchronized (ix4.f7588m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = ix4VarM5792b.f7597i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    ix4VarM5792b.f7597i = pendingResultGoAsync;
                    if (ix4VarM5792b.f7596h) {
                        pendingResultGoAsync.finish();
                        ix4VarM5792b.f7597i = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e) {
            xc2.m11246h().m11251f(TAG, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
