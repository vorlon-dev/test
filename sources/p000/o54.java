package p000;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o54 extends wj2 implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: A */
    public View f11610A;

    /* JADX INFO: renamed from: B */
    public View f11611B;

    /* JADX INFO: renamed from: C */
    public dk2 f11612C;

    /* JADX INFO: renamed from: D */
    public ViewTreeObserver f11613D;

    /* JADX INFO: renamed from: E */
    public boolean f11614E;

    /* JADX INFO: renamed from: F */
    public boolean f11615F;

    /* JADX INFO: renamed from: G */
    public int f11616G;

    /* JADX INFO: renamed from: I */
    public boolean f11618I;

    /* JADX INFO: renamed from: b */
    public final Context f11619b;

    /* JADX INFO: renamed from: c */
    public final kj2 f11620c;

    /* JADX INFO: renamed from: d */
    public final hj2 f11621d;

    /* JADX INFO: renamed from: e */
    public final boolean f11622e;

    /* JADX INFO: renamed from: f */
    public final int f11623f;

    /* JADX INFO: renamed from: v */
    public final int f11624v;

    /* JADX INFO: renamed from: w */
    public final ck2 f11625w;

    /* JADX INFO: renamed from: z */
    public PopupWindow.OnDismissListener f11628z;

    /* JADX INFO: renamed from: x */
    public final ViewTreeObserverOnGlobalLayoutListenerC2696qb f11626x = new ViewTreeObserverOnGlobalLayoutListenerC2696qb(this, 3);

    /* JADX INFO: renamed from: y */
    public final ViewOnAttachStateChangeListenerC3061yv f11627y = new ViewOnAttachStateChangeListenerC3061yv(this, 2);

    /* JADX INFO: renamed from: H */
    public int f11617H = 0;

    public o54(Context context, kj2 kj2Var, View view, int i, boolean z) {
        this.f11619b = context;
        this.f11620c = kj2Var;
        this.f11622e = z;
        this.f11621d = new hj2(kj2Var, LayoutInflater.from(context), z, C1261R.layout.abc_popup_menu_item_layout);
        this.f11624v = i;
        Resources resources = context.getResources();
        this.f11623f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C1261R.dimen.abc_config_prefDialogWidth));
        this.f11610A = view;
        this.f11625w = new ck2(context, null, i, 0);
        kj2Var.m6830b(this, context);
    }

    @Override // p000.h24
    /* JADX INFO: renamed from: a */
    public final boolean mo1265a() {
        return !this.f11614E && this.f11625w.f13237O.isShowing();
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: b */
    public final boolean mo1266b(e84 e84Var) {
        boolean z;
        if (e84Var.hasVisibleItems()) {
            yj2 yj2Var = new yj2(this.f11619b, e84Var, this.f11611B, this.f11622e, this.f11624v, 0);
            dk2 dk2Var = this.f11612C;
            yj2Var.f19795h = dk2Var;
            wj2 wj2Var = yj2Var.f19796i;
            if (wj2Var != null) {
                wj2Var.mo1268e(dk2Var);
            }
            int size = e84Var.f9274f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = e84Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            yj2Var.f19794g = z;
            wj2 wj2Var2 = yj2Var.f19796i;
            if (wj2Var2 != null) {
                wj2Var2.mo1273m(z);
            }
            yj2Var.f19797j = this.f11628z;
            this.f11628z = null;
            this.f11620c.m6831c(false);
            ck2 ck2Var = this.f11625w;
            int width = ck2Var.f13243f;
            int iM8793l = ck2Var.m8793l();
            if ((Gravity.getAbsoluteGravity(this.f11617H, this.f11610A.getLayoutDirection()) & 7) == 5) {
                width += this.f11610A.getWidth();
            }
            if (!yj2Var.m11633b()) {
                if (yj2Var.f19792e != null) {
                    yj2Var.m11634d(width, iM8793l, true, true);
                }
            }
            dk2 dk2Var2 = this.f11612C;
            if (dk2Var2 != null) {
                dk2Var2.mo3128g(e84Var);
            }
            return true;
        }
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: c */
    public final void mo1267c(kj2 kj2Var, boolean z) {
        if (kj2Var != this.f11620c) {
            return;
        }
        dismiss();
        dk2 dk2Var = this.f11612C;
        if (dk2Var != null) {
            dk2Var.mo3127c(kj2Var, z);
        }
    }

    @Override // p000.h24
    public final void dismiss() {
        if (mo1265a()) {
            this.f11625w.dismiss();
        }
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: e */
    public final void mo1268e(dk2 dk2Var) {
        this.f11612C = dk2Var;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: f */
    public final void mo1269f() {
        this.f11615F = false;
        hj2 hj2Var = this.f11621d;
        if (hj2Var != null) {
            hj2Var.notifyDataSetChanged();
        }
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: g */
    public final boolean mo1270g() {
        return false;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: l */
    public final void mo1272l(View view) {
        this.f11610A = view;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: m */
    public final void mo1273m(boolean z) {
        this.f11621d.f6638c = z;
    }

    @Override // p000.h24
    /* JADX INFO: renamed from: n */
    public final vo0 mo1274n() {
        return this.f11625w.f13240c;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: o */
    public final void mo1275o(int i) {
        this.f11617H = i;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f11614E = true;
        this.f11620c.m6831c(true);
        ViewTreeObserver viewTreeObserver = this.f11613D;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f11613D = this.f11611B.getViewTreeObserver();
            }
            this.f11613D.removeGlobalOnLayoutListener(this.f11626x);
            this.f11613D = null;
        }
        this.f11611B.removeOnAttachStateChangeListener(this.f11627y);
        PopupWindow.OnDismissListener onDismissListener = this.f11628z;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: p */
    public final void mo1276p(int i) {
        this.f11625w.f13243f = i;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: q */
    public final void mo1277q(PopupWindow.OnDismissListener onDismissListener) {
        this.f11628z = onDismissListener;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: r */
    public final void mo1278r(boolean z) {
        this.f11618I = z;
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: s */
    public final void mo1279s(int i) {
        this.f11625w.m8792i(i);
    }

    @Override // p000.h24
    public final void show() {
        View view;
        if (mo1265a()) {
            return;
        }
        if (this.f11614E || (view = this.f11610A) == null) {
            C0522cg.m1953m("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.f11611B = view;
        ck2 ck2Var = this.f11625w;
        C2359jb c2359jb = ck2Var.f13237O;
        C2359jb c2359jb2 = ck2Var.f13237O;
        c2359jb.setOnDismissListener(this);
        ck2Var.f13227E = this;
        ck2Var.f13236N = true;
        c2359jb2.setFocusable(true);
        View view2 = this.f11611B;
        boolean z = this.f11613D == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f11613D = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f11626x);
        }
        view2.addOnAttachStateChangeListener(this.f11627y);
        ck2Var.f13226D = view2;
        ck2Var.f13223A = this.f11617H;
        boolean z2 = this.f11615F;
        Context context = this.f11619b;
        hj2 hj2Var = this.f11621d;
        if (!z2) {
            this.f11616G = wj2.m11029k(hj2Var, context, this.f11623f);
            this.f11615F = true;
        }
        ck2Var.m8796q(this.f11616G);
        c2359jb2.setInputMethodMode(2);
        Rect rect = this.f18388a;
        ck2Var.f13235M = rect != null ? new Rect(rect) : null;
        ck2Var.show();
        vo0 vo0Var = ck2Var.f13240c;
        vo0Var.setOnKeyListener(this);
        if (this.f11618I) {
            kj2 kj2Var = this.f11620c;
            if (kj2Var.f9281m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(C1261R.layout.abc_popup_menu_header_item_layout, (ViewGroup) vo0Var, false);
                TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(kj2Var.f9281m);
                }
                frameLayout.setEnabled(false);
                vo0Var.addHeaderView(frameLayout, null, false);
            }
        }
        ck2Var.mo8794m(hj2Var);
        ck2Var.show();
    }

    @Override // p000.wj2
    /* JADX INFO: renamed from: j */
    public final void mo1271j(kj2 kj2Var) {
    }
}
