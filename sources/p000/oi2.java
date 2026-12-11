package p000;

import android.app.ActivityManager;
import android.media.session.MediaSessionManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class oi2 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ ActivityManager.TaskDescription m8145a(int i, String str) {
        return new ActivityManager.TaskDescription(str, 0, i);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ MediaSessionManager.RemoteUserInfo m8146b(int i, int i2, String str) {
        return new MediaSessionManager.RemoteUserInfo(str, i, i2);
    }
}
