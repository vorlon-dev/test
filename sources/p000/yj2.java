package p000;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class yj2 {

    /* JADX INFO: renamed from: a */
    public final Context f19788a;

    /* JADX INFO: renamed from: b */
    public final kj2 f19789b;

    /* JADX INFO: renamed from: c */
    public final boolean f19790c;

    /* JADX INFO: renamed from: d */
    public final int f19791d;

    /* JADX INFO: renamed from: e */
    public View f19792e;

    /* JADX INFO: renamed from: g */
    public boolean f19794g;

    /* JADX INFO: renamed from: h */
    public dk2 f19795h;

    /* JADX INFO: renamed from: i */
    public wj2 f19796i;

    /* JADX INFO: renamed from: j */
    public PopupWindow.OnDismissListener f19797j;

    /* JADX INFO: renamed from: f */
    public int f19793f = 8388611;

    /* JADX INFO: renamed from: k */
    public final xj2 f19798k = new xj2(this);

    public yj2(Context context, kj2 kj2Var, View view, boolean z, int i, int i2) {
        this.f19788a = context;
        this.f19789b = kj2Var;
        this.f19792e = view;
        this.f19790c = z;
        this.f19791d = i;
    }

    /* JADX INFO: renamed from: a */
    public final wj2 m11632a() {
        wj2 o54Var;
        if (this.f19796i == null) {
            Context context = this.f19788a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(C1261R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.f19788a;
            if (iMin >= dimensionPixelSize) {
                o54Var = new ViewOnKeyListenerC0448aw(context2, this.f19792e, this.f19791d, this.f19790c);
            } else {
                o54Var = new o54(context2, this.f19789b, this.f19792e, this.f19791d, this.f19790c);
            }
            o54Var.mo1271j(this.f19789b);
            o54Var.mo1277q(this.f19798k);
            o54Var.mo1272l(this.f19792e);
            o54Var.mo1268e(this.f19795h);
            o54Var.mo1273m(this.f19794g);
            o54Var.mo1275o(this.f19793f);
            this.f19796i = o54Var;
        }
        return this.f19796i;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11633b() {
        wj2 wj2Var = this.f19796i;
        return wj2Var != null && wj2Var.mo1265a();
    }

    /* JADX INFO: renamed from: c */
    public void mo7385c() {
        this.f19796i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f19797j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11634d(int i, int i2, boolean z, boolean z2) {
        wj2 wj2VarM11632a = m11632a();
        wj2VarM11632a.mo1278r(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f19793f, this.f19792e.getLayoutDirection()) & 7) == 5) {
                i -= this.f19792e.getWidth();
            }
            wj2VarM11632a.mo1276p(i);
            wj2VarM11632a.mo1279s(i2);
            int i3 = (int) ((this.f19788a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            wj2VarM11632a.f18388a = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        wj2VarM11632a.show();
    }
}
