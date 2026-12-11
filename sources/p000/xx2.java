package p000;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xx2 {

    /* JADX INFO: renamed from: d */
    public static String f19262d;

    /* JADX INFO: renamed from: g */
    public static wx2 f19265g;

    /* JADX INFO: renamed from: a */
    public final Context f19266a;

    /* JADX INFO: renamed from: b */
    public final NotificationManager f19267b;

    /* JADX INFO: renamed from: c */
    public static final Object f19261c = new Object();

    /* JADX INFO: renamed from: e */
    public static HashSet f19263e = new HashSet();

    /* JADX INFO: renamed from: f */
    public static final Object f19264f = new Object();

    public xx2(Context context) {
        this.f19266a = context;
        this.f19267b = (NotificationManager) context.getSystemService("notification");
    }

    /* JADX INFO: renamed from: a */
    public final void m11427a(int i, Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            this.f19267b.notify(null, i, notification);
            return;
        }
        tx2 tx2Var = new tx2(this.f19266a.getPackageName(), i, notification);
        synchronized (f19264f) {
            try {
                if (f19265g == null) {
                    f19265g = new wx2(this.f19266a.getApplicationContext());
                }
                f19265g.f18589b.obtainMessage(0, tx2Var).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f19267b.cancel(null, i);
    }
}
