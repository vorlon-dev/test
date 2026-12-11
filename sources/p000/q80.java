package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowInsets;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q80 {

    /* JADX INFO: renamed from: a */
    public static final q80 f13961a = new q80();

    /* JADX INFO: renamed from: a */
    public static Rect m9155a(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return bounds;
    }

    /* JADX INFO: renamed from: c */
    public static mw4 m9156c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        fw4 fw4VarM3969c = fw4.m3969c(windowManager.getCurrentWindowMetrics().getWindowInsets(), null);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new mw4(new C1492gq(bounds), fw4VarM3969c);
    }

    /* JADX INFO: renamed from: d */
    public static Rect m9157d(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
        bounds.getClass();
        return bounds;
    }

    /* JADX INFO: renamed from: b */
    public final fw4 m9158b(Context context) {
        context.getClass();
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        windowInsets.getClass();
        return fw4.m3969c(windowInsets, null);
    }
}
