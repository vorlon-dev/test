package p000;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import android.util.Log;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ib4 {
    /* JADX INFO: renamed from: a */
    public static void m4897a(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException e) {
            xc2 xc2VarM11246h = xc2.m11246h();
            String str = SystemForegroundService.TAG;
            if (xc2VarM11246h.f18893b <= 5) {
                Log.w(str, "Unable to start foreground service", e);
            }
        }
    }
}
