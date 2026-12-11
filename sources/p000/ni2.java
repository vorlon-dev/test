package p000;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.view.SurfaceControl;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ni2 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ MediaSession m7737a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str, bundle);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ SurfaceControl.Transaction m7738b() {
        return new SurfaceControl.Transaction();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ WindowInsets.Builder m7739c() {
        return new WindowInsets.Builder();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ WindowInsets.Builder m7740d(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }
}
