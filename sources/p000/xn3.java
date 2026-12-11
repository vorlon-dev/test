package p000;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xn3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m11354a(Activity activity, u62 u62Var) {
        u62Var.getClass();
        if (activity instanceof f72) {
            w62 lifecycle = ((f72) activity).getLifecycle();
            if (lifecycle instanceof i72) {
                ((i72) lifecycle).m4832e(u62Var);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m11355b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            zn3.C3099a.Companion.getClass();
            yn3.m11722a(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new zn3(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
