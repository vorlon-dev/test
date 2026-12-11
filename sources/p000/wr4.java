package p000;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wr4 {
    /* JADX INFO: renamed from: a */
    public static fw4 m11060a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        fw4 fw4VarM3969c = fw4.m3969c(rootWindowInsets, null);
        cw4 cw4Var = fw4VarM3969c.f5432a;
        cw4Var.mo2819v(fw4VarM3969c);
        View rootView = view.getRootView();
        cw4Var.mo2807d(rootView);
        cw4Var.mo1283n(rootView);
        cw4Var.mo1669o();
        return fw4VarM3969c;
    }
}
