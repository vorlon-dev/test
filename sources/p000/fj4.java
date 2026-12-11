package p000;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fj4 extends AbstractC2902v4 {

    /* JADX INFO: renamed from: a */
    public final ij4 f5089a;

    /* JADX INFO: renamed from: b */
    public final Window.Callback f5090b;

    /* JADX INFO: renamed from: c */
    public final kd1 f5091c;

    /* JADX INFO: renamed from: d */
    public boolean f5092d;

    /* JADX INFO: renamed from: e */
    public boolean f5093e;

    /* JADX INFO: renamed from: f */
    public boolean f5094f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f5095g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final RunnableC0022af f5096h = new RunnableC0022af(this, 24);

    public fj4(Toolbar toolbar, CharSequence charSequence, WindowCallbackC2866ua windowCallbackC2866ua) {
        kl5 kl5Var = new kl5(this, 25);
        ij4 ij4Var = new ij4(toolbar, false);
        this.f5089a = ij4Var;
        windowCallbackC2866ua.getClass();
        this.f5090b = windowCallbackC2866ua;
        ij4Var.f7258k = windowCallbackC2866ua;
        toolbar.setOnMenuItemClickListener(kl5Var);
        if (!ij4Var.f7254g) {
            ij4Var.f7255h = charSequence;
            if ((ij4Var.f7249b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (ij4Var.f7254g) {
                    cs4.m2777j(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.f5091c = new kd1(this, 23);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: a */
    public final boolean mo3637a() {
        C2643p5 c2643p5;
        ActionMenuView actionMenuView = this.f5089a.f7248a.f594a;
        return (actionMenuView == null || (c2643p5 = actionMenuView.f549I) == null || !c2643p5.m8737j()) ? false : true;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: b */
    public final boolean mo3638b() {
        rj2 rj2Var;
        bj4 bj4Var = this.f5089a.f7248a.f603e0;
        if (bj4Var == null || (rj2Var = bj4Var.f1575b) == null) {
            return false;
        }
        if (bj4Var == null) {
            rj2Var = null;
        }
        if (rj2Var == null) {
            return true;
        }
        rj2Var.collapseActionView();
        return true;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: c */
    public final void mo3639c(boolean z) {
        if (z == this.f5094f) {
            return;
        }
        this.f5094f = z;
        ArrayList arrayList = this.f5095g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        xh2.m11303i();
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: d */
    public final int mo3640d() {
        return this.f5089a.f7249b;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: e */
    public final Context mo3641e() {
        return this.f5089a.f7248a.getContext();
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: f */
    public final void mo3642f() {
        this.f5089a.f7248a.setVisibility(8);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: g */
    public final boolean mo3643g() {
        ij4 ij4Var = this.f5089a;
        Toolbar toolbar = ij4Var.f7248a;
        RunnableC0022af runnableC0022af = this.f5096h;
        toolbar.removeCallbacks(runnableC0022af);
        Toolbar toolbar2 = ij4Var.f7248a;
        WeakHashMap weakHashMap = cs4.f3237a;
        toolbar2.postOnAnimation(runnableC0022af);
        return true;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: h */
    public final boolean mo3644h() {
        return this.f5089a.f7248a.getVisibility() == 0;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: j */
    public final void mo3646j() {
        this.f5089a.f7248a.removeCallbacks(this.f5096h);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: k */
    public final boolean mo3647k(int i, KeyEvent keyEvent) {
        Menu menuM3657v = m3657v();
        if (menuM3657v == null) {
            return false;
        }
        menuM3657v.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuM3657v.performShortcut(i, keyEvent, 0);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: l */
    public final boolean mo3648l(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo3649m();
        }
        return true;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: m */
    public final boolean mo3649m() {
        return this.f5089a.f7248a.m482u();
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: n */
    public final void mo3650n(ColorDrawable colorDrawable) {
        this.f5089a.f7248a.setBackground(colorDrawable);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: p */
    public final void mo3652p(boolean z) {
        int i = z ? 8 : 0;
        ij4 ij4Var = this.f5089a;
        ij4Var.m4949a((i & 8) | (ij4Var.f7249b & (-9)));
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: r */
    public final void mo3654r(CharSequence charSequence) {
        ij4 ij4Var = this.f5089a;
        ij4Var.f7254g = true;
        Toolbar toolbar = ij4Var.f7248a;
        ij4Var.f7255h = charSequence;
        if ((ij4Var.f7249b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (ij4Var.f7254g) {
                cs4.m2777j(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: s */
    public final void mo3655s(CharSequence charSequence) {
        ij4 ij4Var = this.f5089a;
        if (ij4Var.f7254g) {
            return;
        }
        Toolbar toolbar = ij4Var.f7248a;
        ij4Var.f7255h = charSequence;
        if ((ij4Var.f7249b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (ij4Var.f7254g) {
                cs4.m2777j(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: t */
    public final void mo3656t() {
        this.f5089a.f7248a.setVisibility(0);
    }

    /* JADX INFO: renamed from: v */
    public final Menu m3657v() {
        boolean z = this.f5093e;
        ij4 ij4Var = this.f5089a;
        if (!z) {
            l50 l50Var = new l50(this);
            gr3 gr3Var = new gr3(this, 24);
            Toolbar toolbar = ij4Var.f7248a;
            toolbar.f605f0 = l50Var;
            toolbar.f606g0 = gr3Var;
            ActionMenuView actionMenuView = toolbar.f594a;
            if (actionMenuView != null) {
                actionMenuView.f550J = l50Var;
                actionMenuView.f551K = gr3Var;
            }
            this.f5093e = true;
        }
        return ij4Var.f7248a.getMenu();
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: i */
    public final void mo3645i() {
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: o */
    public final void mo3651o(boolean z) {
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: q */
    public final void mo3653q(boolean z) {
    }
}
