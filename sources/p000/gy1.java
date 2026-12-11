package p000;

import android.content.Context;
import android.content.Intent;
import com.onesignal.notifications.activities.NotificationOpenedActivity;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gy1 {

    /* JADX INFO: renamed from: a */
    public final Context f6234a;

    public gy1(Context context) {
        context.getClass();
        this.f6234a = context;
    }

    /* JADX INFO: renamed from: a */
    public final Intent m4348a(int i) {
        Intent intentAddFlags = new Intent(this.f6234a, (Class<?>) NotificationOpenedActivity.class).putExtra("androidNotificationId", i).addFlags(603979776);
        intentAddFlags.getClass();
        return intentAddFlags;
    }
}
