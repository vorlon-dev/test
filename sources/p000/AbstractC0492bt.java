package p000;

import android.app.Notification;
import android.os.Build;
import androidx.media3.extractor.AacUtil;

/* JADX INFO: renamed from: bt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0492bt {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m1636a() {
        int i = Build.VERSION.SDK_INT;
        return i < 36 ? i * AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND : Build.VERSION.SDK_INT_FULL;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Notification.ProgressStyle m1637b() {
        return new Notification.ProgressStyle();
    }
}
