package p000;

import android.content.Context;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e13 {

    /* JADX INFO: renamed from: a */
    public static final e13 f4021a = new e13();

    private e13() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3268a(Context context) {
        context.getClass();
        AndroidUtils.f3031a.getClass();
        Bundle bundleM2593c = AndroidUtils.m2593c(context);
        return !"DISABLE".equals(bundleM2593c != null ? bundleM2593c.getString("com.onesignal.NotificationOpened.DEFAULT") : null);
    }
}
