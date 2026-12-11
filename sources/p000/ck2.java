package p000;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ck2 extends p82 implements qj2 {

    /* JADX INFO: renamed from: S */
    public static final Method f2319S;

    /* JADX INFO: renamed from: R */
    public kd1 f2320R;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f2319S = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // p000.qj2
    /* JADX INFO: renamed from: e */
    public final void mo1988e(kj2 kj2Var, MenuItem menuItem) {
        kd1 kd1Var = this.f2320R;
        if (kd1Var != null) {
            kd1Var.mo1988e(kj2Var, menuItem);
        }
    }

    @Override // p000.qj2
    /* JADX INFO: renamed from: h */
    public final void mo1989h(kj2 kj2Var, rj2 rj2Var) {
        kd1 kd1Var = this.f2320R;
        if (kd1Var != null) {
            kd1Var.mo1989h(kj2Var, rj2Var);
        }
    }

    @Override // p000.p82
    /* JADX INFO: renamed from: p */
    public final vo0 mo1990p(Context context, boolean z) {
        bk2 bk2Var = new bk2(context, z);
        bk2Var.setHoverListener(this);
        return bk2Var;
    }
}
