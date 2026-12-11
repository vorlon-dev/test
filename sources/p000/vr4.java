package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vr4 {
    /* JADX INFO: renamed from: a */
    public static void m10714a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(C1261R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* JADX INFO: renamed from: b */
    public static fw4 m10715b(View view, fw4 fw4Var, Rect rect) {
        WindowInsets windowInsetsM3970b = fw4Var.m3970b();
        if (windowInsetsM3970b != null) {
            return fw4.m3969c(view.computeSystemWindowInsets(windowInsetsM3970b, rect), view);
        }
        rect.setEmpty();
        return fw4Var;
    }

    /* JADX INFO: renamed from: c */
    public static void m10716c(View view, t23 t23Var) {
        ur4 ur4Var = t23Var != null ? new ur4(view, t23Var) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(C1261R.id.tag_on_apply_window_listener, ur4Var);
        }
        if (view.getTag(C1261R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (ur4Var != null) {
            view.setOnApplyWindowInsetsListener(ur4Var);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(C1261R.id.tag_window_insets_animation_callback));
        }
    }
}
