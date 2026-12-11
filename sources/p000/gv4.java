package p000;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gv4 extends AbstractC2902v4 implements InterfaceC0459b5 {

    /* JADX INFO: renamed from: a */
    public Context f6181a;

    /* JADX INFO: renamed from: b */
    public Context f6182b;

    /* JADX INFO: renamed from: c */
    public ActionBarOverlayLayout f6183c;

    /* JADX INFO: renamed from: d */
    public ActionBarContainer f6184d;

    /* JADX INFO: renamed from: e */
    public qh0 f6185e;

    /* JADX INFO: renamed from: f */
    public ActionBarContextView f6186f;

    /* JADX INFO: renamed from: g */
    public final View f6187g;

    /* JADX INFO: renamed from: h */
    public boolean f6188h;

    /* JADX INFO: renamed from: i */
    public fv4 f6189i;

    /* JADX INFO: renamed from: j */
    public fv4 f6190j;

    /* JADX INFO: renamed from: k */
    public kx4 f6191k;

    /* JADX INFO: renamed from: l */
    public boolean f6192l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f6193m;

    /* JADX INFO: renamed from: n */
    public int f6194n;

    /* JADX INFO: renamed from: o */
    public boolean f6195o;

    /* JADX INFO: renamed from: p */
    public boolean f6196p;

    /* JADX INFO: renamed from: q */
    public boolean f6197q;

    /* JADX INFO: renamed from: r */
    public boolean f6198r;

    /* JADX INFO: renamed from: s */
    public boolean f6199s;

    /* JADX INFO: renamed from: t */
    public xs4 f6200t;

    /* JADX INFO: renamed from: u */
    public boolean f6201u;

    /* JADX INFO: renamed from: v */
    public boolean f6202v;

    /* JADX INFO: renamed from: w */
    public final ev4 f6203w;

    /* JADX INFO: renamed from: x */
    public final ev4 f6204x;

    /* JADX INFO: renamed from: y */
    public final kl5 f6205y;

    /* JADX INFO: renamed from: z */
    public static final AccelerateInterpolator f6180z = new AccelerateInterpolator();

    /* JADX INFO: renamed from: A */
    public static final DecelerateInterpolator f6179A = new DecelerateInterpolator();

    public gv4(Activity activity, boolean z) {
        new ArrayList();
        this.f6193m = new ArrayList();
        this.f6194n = 0;
        this.f6195o = true;
        this.f6199s = true;
        this.f6203w = new ev4(this, 0);
        this.f6204x = new ev4(this, 1);
        this.f6205y = new kl5(this, 26);
        View decorView = activity.getWindow().getDecorView();
        m4336w(decorView);
        if (z) {
            return;
        }
        this.f6187g = decorView.findViewById(R.id.content);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: b */
    public final boolean mo3638b() {
        bj4 bj4Var;
        qh0 qh0Var = this.f6185e;
        if (qh0Var == null || (bj4Var = ((ij4) qh0Var).f7248a.f603e0) == null || bj4Var.f1575b == null) {
            return false;
        }
        bj4 bj4Var2 = ((ij4) qh0Var).f7248a.f603e0;
        rj2 rj2Var = bj4Var2 == null ? null : bj4Var2.f1575b;
        if (rj2Var == null) {
            return true;
        }
        rj2Var.collapseActionView();
        return true;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: c */
    public final void mo3639c(boolean z) {
        if (z == this.f6192l) {
            return;
        }
        this.f6192l = z;
        ArrayList arrayList = this.f6193m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        xh2.m11303i();
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: d */
    public final int mo3640d() {
        return ((ij4) this.f6185e).f7249b;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: e */
    public final Context mo3641e() {
        if (this.f6182b == null) {
            TypedValue typedValue = new TypedValue();
            this.f6181a.getTheme().resolveAttribute(C1261R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f6182b = new ContextThemeWrapper(this.f6181a, i);
            } else {
                this.f6182b = this.f6181a;
            }
        }
        return this.f6182b;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: f */
    public final void mo3642f() {
        if (this.f6196p) {
            return;
        }
        this.f6196p = true;
        m4338y(false);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: h */
    public final boolean mo3644h() {
        int height = this.f6184d.getHeight();
        if (this.f6199s) {
            return height == 0 || this.f6183c.getActionBarHideOffset() < height;
        }
        return false;
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: i */
    public final void mo3645i() {
        m4337x(this.f6181a.getResources().getBoolean(C1261R.bool.abc_action_bar_embed_tabs));
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: k */
    public final boolean mo3647k(int i, KeyEvent keyEvent) {
        kj2 kj2Var;
        fv4 fv4Var = this.f6189i;
        if (fv4Var == null || (kj2Var = fv4Var.f5421d) == null) {
            return false;
        }
        kj2Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return kj2Var.performShortcut(i, keyEvent, 0);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: n */
    public final void mo3650n(ColorDrawable colorDrawable) {
        this.f6184d.setPrimaryBackground(colorDrawable);
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: o */
    public final void mo3651o(boolean z) {
        if (this.f6188h) {
            return;
        }
        int i = z ? 4 : 0;
        ij4 ij4Var = (ij4) this.f6185e;
        int i2 = ij4Var.f7249b;
        this.f6188h = true;
        ij4Var.m4949a((i & 4) | (i2 & (-5)));
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: p */
    public final void mo3652p(boolean z) {
        int i = z ? 8 : 0;
        ij4 ij4Var = (ij4) this.f6185e;
        ij4Var.m4949a((i & 8) | (ij4Var.f7249b & (-9)));
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: q */
    public final void mo3653q(boolean z) {
        xs4 xs4Var;
        this.f6201u = z;
        if (z || (xs4Var = this.f6200t) == null) {
            return;
        }
        xs4Var.m11390a();
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: r */
    public final void mo3654r(CharSequence charSequence) {
        ij4 ij4Var = (ij4) this.f6185e;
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
        ij4 ij4Var = (ij4) this.f6185e;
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
        if (this.f6196p) {
            this.f6196p = false;
            m4338y(false);
        }
    }

    @Override // p000.AbstractC2902v4
    /* JADX INFO: renamed from: u */
    public final AbstractC2861u5 mo4334u(kx4 kx4Var) {
        fv4 fv4Var = this.f6189i;
        if (fv4Var != null) {
            fv4Var.mo3951a();
        }
        this.f6183c.setHideOnContentScrollEnabled(false);
        this.f6186f.m446e();
        fv4 fv4Var2 = new fv4(this, this.f6186f.getContext(), kx4Var);
        kj2 kj2Var = fv4Var2.f5421d;
        kj2Var.m6843w();
        try {
            boolean zMo6989f = ((InterfaceC2822t5) fv4Var2.f5422e.f9527a).mo6989f(fv4Var2, kj2Var);
            kj2Var.m6842v();
            if (!zMo6989f) {
                return null;
            }
            this.f6189i = fv4Var2;
            fv4Var2.mo3958h();
            this.f6186f.m444c(fv4Var2);
            m4335v(true);
            return fv4Var2;
        } catch (Throwable th) {
            kj2Var.m6842v();
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m4335v(boolean z) {
        ws4 ws4VarM448i;
        ws4 ws4VarM448i2;
        boolean z2 = this.f6198r;
        if (z) {
            if (!z2) {
                this.f6198r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f6183c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m4338y(false);
            }
        } else if (z2) {
            this.f6198r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f6183c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m4338y(false);
        }
        boolean zIsLaidOut = this.f6184d.isLaidOut();
        qh0 qh0Var = this.f6185e;
        if (!zIsLaidOut) {
            if (z) {
                ((ij4) qh0Var).f7248a.setVisibility(4);
                this.f6186f.setVisibility(0);
                return;
            } else {
                ((ij4) qh0Var).f7248a.setVisibility(0);
                this.f6186f.setVisibility(8);
                return;
            }
        }
        if (z) {
            ij4 ij4Var = (ij4) qh0Var;
            ws4VarM448i = cs4.m2768a(ij4Var.f7248a);
            ws4VarM448i.m11085a(0.0f);
            ws4VarM448i.m11087c(100L);
            ws4VarM448i.m11088d(new hj4(ij4Var, 4));
            ws4VarM448i2 = this.f6186f.m448i(0, 200L);
        } else {
            ij4 ij4Var2 = (ij4) qh0Var;
            ws4 ws4VarM2768a = cs4.m2768a(ij4Var2.f7248a);
            ws4VarM2768a.m11085a(1.0f);
            ws4VarM2768a.m11087c(200L);
            ws4VarM2768a.m11088d(new hj4(ij4Var2, 0));
            ws4VarM448i = this.f6186f.m448i(8, 100L);
            ws4VarM448i2 = ws4VarM2768a;
        }
        xs4 xs4Var = new xs4();
        ArrayList arrayList = xs4Var.f19158a;
        arrayList.add(ws4VarM448i);
        View view = (View) ws4VarM448i.f18536a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) ws4VarM448i2.f18536a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(ws4VarM448i2);
        xs4Var.m11391b();
    }

    /* JADX INFO: renamed from: w */
    public final void m4336w(View view) {
        qh0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C1261R.id.decor_content_parent);
        this.f6183c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(C1261R.id.action_bar);
        if (callbackFindViewById instanceof qh0) {
            wrapper = (qh0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f6185e = wrapper;
        this.f6186f = (ActionBarContextView) view.findViewById(C1261R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C1261R.id.action_bar_container);
        this.f6184d = actionBarContainer;
        qh0 qh0Var = this.f6185e;
        if (qh0Var == null || this.f6186f == null || actionBarContainer == null) {
            C0522cg.m1953m(gv4.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((ij4) qh0Var).f7248a.getContext();
        this.f6181a = context;
        if ((((ij4) this.f6185e).f7249b & 4) != 0) {
            this.f6188h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.f6185e.getClass();
        m4337x(context.getResources().getBoolean(C1261R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f6181a.obtainStyledAttributes(null, hk3.f6658a, C1261R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f6183c;
            if (!actionBarOverlayLayout2.f540v) {
                C0522cg.m1953m("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.f6202v = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f6184d;
            WeakHashMap weakHashMap = cs4.f3237a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: x */
    public final void m4337x(boolean z) {
        if (z) {
            this.f6184d.setTabContainer(null);
            ((ij4) this.f6185e).getClass();
        } else {
            ((ij4) this.f6185e).getClass();
            this.f6184d.setTabContainer(null);
        }
        this.f6185e.getClass();
        ((ij4) this.f6185e).f7248a.setCollapsible(false);
        this.f6183c.setHasNonEmbeddedTabs(false);
    }

    /* JADX INFO: renamed from: y */
    public final void m4338y(boolean z) {
        boolean z2 = this.f6198r || !(this.f6196p || this.f6197q);
        boolean z3 = this.f6199s;
        final kl5 kl5Var = this.f6205y;
        View view = this.f6187g;
        if (!z2) {
            if (z3) {
                this.f6199s = false;
                xs4 xs4Var = this.f6200t;
                if (xs4Var != null) {
                    xs4Var.m11390a();
                }
                int i = this.f6194n;
                ev4 ev4Var = this.f6203w;
                if (i != 0 || (!this.f6201u && !z)) {
                    ev4Var.mo3260c();
                    return;
                }
                this.f6184d.setAlpha(1.0f);
                this.f6184d.setTransitioning(true);
                xs4 xs4Var2 = new xs4();
                float f = -this.f6184d.getHeight();
                if (z) {
                    int[] iArr = {0, 0};
                    this.f6184d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                ws4 ws4VarM2768a = cs4.m2768a(this.f6184d);
                ws4VarM2768a.m11089e(f);
                final View view2 = (View) ws4VarM2768a.f18536a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(kl5Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: vs4
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((gv4) kl5Var.f9339b).f6184d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z4 = xs4Var2.f19162e;
                ArrayList arrayList = xs4Var2.f19158a;
                if (!z4) {
                    arrayList.add(ws4VarM2768a);
                }
                if (this.f6195o && view != null) {
                    ws4 ws4VarM2768a2 = cs4.m2768a(view);
                    ws4VarM2768a2.m11089e(f);
                    if (!xs4Var2.f19162e) {
                        arrayList.add(ws4VarM2768a2);
                    }
                }
                boolean z5 = xs4Var2.f19162e;
                if (!z5) {
                    xs4Var2.f19160c = f6180z;
                }
                if (!z5) {
                    xs4Var2.f19159b = 250L;
                }
                if (!z5) {
                    xs4Var2.f19161d = ev4Var;
                }
                this.f6200t = xs4Var2;
                xs4Var2.m11391b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.f6199s = true;
        xs4 xs4Var3 = this.f6200t;
        if (xs4Var3 != null) {
            xs4Var3.m11390a();
        }
        this.f6184d.setVisibility(0);
        int i2 = this.f6194n;
        ev4 ev4Var2 = this.f6204x;
        if (i2 == 0 && (this.f6201u || z)) {
            this.f6184d.setTranslationY(0.0f);
            float f2 = -this.f6184d.getHeight();
            if (z) {
                int[] iArr2 = {0, 0};
                this.f6184d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.f6184d.setTranslationY(f2);
            xs4 xs4Var4 = new xs4();
            ws4 ws4VarM2768a3 = cs4.m2768a(this.f6184d);
            ws4VarM2768a3.m11089e(0.0f);
            final View view3 = (View) ws4VarM2768a3.f18536a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(kl5Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: vs4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((gv4) kl5Var.f9339b).f6184d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z6 = xs4Var4.f19162e;
            ArrayList arrayList2 = xs4Var4.f19158a;
            if (!z6) {
                arrayList2.add(ws4VarM2768a3);
            }
            if (this.f6195o && view != null) {
                view.setTranslationY(f2);
                ws4 ws4VarM2768a4 = cs4.m2768a(view);
                ws4VarM2768a4.m11089e(0.0f);
                if (!xs4Var4.f19162e) {
                    arrayList2.add(ws4VarM2768a4);
                }
            }
            boolean z7 = xs4Var4.f19162e;
            if (!z7) {
                xs4Var4.f19160c = f6179A;
            }
            if (!z7) {
                xs4Var4.f19159b = 250L;
            }
            if (!z7) {
                xs4Var4.f19161d = ev4Var2;
            }
            this.f6200t = xs4Var4;
            xs4Var4.m11391b();
        } else {
            this.f6184d.setAlpha(1.0f);
            this.f6184d.setTranslationY(0.0f);
            if (this.f6195o && view != null) {
                view.setTranslationY(0.0f);
            }
            ev4Var2.mo3260c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f6183c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = cs4.f3237a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public gv4(Dialog dialog) {
        new ArrayList();
        this.f6193m = new ArrayList();
        this.f6194n = 0;
        this.f6195o = true;
        this.f6199s = true;
        this.f6203w = new ev4(this, 0);
        this.f6204x = new ev4(this, 1);
        this.f6205y = new kl5(this, 26);
        m4336w(dialog.getWindow().getDecorView());
    }
}
