package p000;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ct4 {

    /* JADX INFO: renamed from: a */
    public static final ct4 f3260a = new ct4();

    private ct4() {
    }

    /* JADX INFO: renamed from: a */
    public static int m2790a(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: b */
    public static int[] m2791b(Activity activity) {
        activity.getClass();
        View decorView = activity.getWindow().getDecorView();
        decorView.getClass();
        WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
        if (rootWindowInsets == null) {
            fb4.f4931a.getClass();
            return fb4.m3590b(activity);
        }
        fb4 fb4Var = fb4.f4931a;
        int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
        int i = activity.getWindow().getAttributes().flags;
        fb4Var.getClass();
        if ((i & 1024) != 0) {
            windowSystemUiVisibility |= 4;
        }
        return fb4.m3589a(rootWindowInsets, windowSystemUiVisibility);
    }

    /* JADX INFO: renamed from: c */
    public static int m2792c(Activity activity) {
        activity.getClass();
        View decorView = activity.getWindow().getDecorView();
        decorView.getClass();
        WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
        return rootWindowInsets == null ? decorView.getHeight() : (decorView.getHeight() - rootWindowInsets.getStableInsetBottom()) - rootWindowInsets.getStableInsetTop();
    }

    /* JADX INFO: renamed from: d */
    public static int m2793d(int i) {
        return oq4.m8572L(i / Resources.getSystem().getDisplayMetrics().density);
    }
}
