package p000;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.onesignal.common.AndroidUtils;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class eu1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f4591a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ut1 f4592b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RelativeLayout.LayoutParams f4593c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Activity f4594d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ RelativeLayout.LayoutParams f4595e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ lo0.C2481b f4596f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ju4.EnumC2386c f4597v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(ut1 ut1Var, RelativeLayout.LayoutParams layoutParams, Activity activity, RelativeLayout.LayoutParams layoutParams2, lo0.C2481b c2481b, ju4.EnumC2386c enumC2386c, Continuation<? super eu1> continuation) {
        super(2, continuation);
        this.f4592b = ut1Var;
        this.f4593c = layoutParams;
        this.f4594d = activity;
        this.f4595e = layoutParams2;
        this.f4596f = c2481b;
        this.f4597v = enumC2386c;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new eu1(this.f4592b, this.f4593c, this.f4594d, this.f4595e, this.f4596f, this.f4597v, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((eu1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = this.f4591a;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ut1 ut1Var = this.f4592b;
            WebView webView = ut1Var.f17167a;
            ju4.EnumC2386c enumC2386c = ut1Var.f17178l;
            if (webView == null) {
                qd2.m9189d("In-app message not shown, WebView is missing.");
                return Boolean.FALSE;
            }
            webView.setLayoutParams(this.f4593c);
            Activity activity = this.f4594d;
            lo0 lo0Var = new lo0(activity);
            ut1Var.f17184r = lo0Var;
            ViewGroup.LayoutParams layoutParams = this.f4595e;
            if (layoutParams != null) {
                lo0Var.setLayoutParams(layoutParams);
            }
            lo0Var.setParams(this.f4596f);
            lo0Var.setListener(new cu1(ut1Var));
            C3017xv c3017xv = new C3017xv(activity);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, enumC2386c == ju4.EnumC2386c.FULL_SCREEN ? -1 : -2);
            layoutParams2.addRule(13);
            c3017xv.setLayoutParams(layoutParams2);
            AndroidUtils.f3031a.getClass();
            if (AndroidUtils.m2592b(activity, "com.onesignal.inAppMessageHideDropShadow")) {
                c3017xv.setCardElevation(0.0f);
            } else {
                ct4.f3260a.getClass();
                c3017xv.setCardElevation(ct4.m2790a(5));
            }
            ct4.f3260a.getClass();
            c3017xv.setRadius(ct4.m2790a(8));
            c3017xv.setClipChildren(false);
            c3017xv.setClipToPadding(false);
            c3017xv.setPreventCornerOverlap(false);
            c3017xv.setCardBackgroundColor(0);
            c3017xv.setTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
            WebView webView2 = ut1Var.f17167a;
            if (webView2 != null) {
                ViewParent parent = webView2.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                c3017xv.addView(webView2);
            }
            lo0Var.setPadding(ut1Var.f17174h, ut1Var.f17176j, ut1Var.f17175i, ut1Var.f17177k);
            lo0Var.setClipChildren(false);
            lo0Var.setClipToPadding(false);
            lo0Var.addView(c3017xv);
            RelativeLayout relativeLayout = new RelativeLayout(activity);
            ut1Var.f17183q = relativeLayout;
            relativeLayout.setBackgroundDrawable(new ColorDrawable(0));
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            relativeLayout.addView(ut1Var.f17184r);
            RelativeLayout relativeLayout2 = ut1Var.f17183q;
            if (relativeLayout2 == null) {
                qd2.m9189d("In-app message not shown, parent layout is missing.");
                return Boolean.FALSE;
            }
            boolean z = ut1Var.f17180n;
            h13 h13Var = new h13(relativeLayout2, -1, z ? -1 : -2, false, ut1Var.f17188v);
            h13Var.setBackgroundDrawable(new ColorDrawable(0));
            h13Var.setTouchable(true);
            enumC2386c.getClass();
            int i3 = ku4.f9471a[enumC2386c.ordinal()];
            h13Var.setFocusable(!(i3 == 1 || i3 == 2));
            h13Var.setClippingEnabled(false);
            ut1Var.f17171e = h13Var;
            h13Var.setWindowLayoutType(ut1Var.f17168b.f4573d ? 1000 : 1003);
            View rootView = activity.getWindow().getDecorView().getRootView();
            if (z) {
                i = 0;
            } else {
                int i4 = vt1.f17857a[enumC2386c.ordinal()];
                if (i4 == 1) {
                    i = 49;
                } else if (i4 == 2) {
                    i = 81;
                } else {
                    if (i4 != 3 && i4 != 4) {
                        C0522cg.m1945e();
                        return null;
                    }
                    i = 1;
                }
            }
            h13Var.showAtLocation(rootView, i, 0, 0);
            View decorView = activity.getWindow().getDecorView();
            decorView.getClass();
            View rootView2 = relativeLayout2.getRootView();
            rootView2.getClass();
            AbstractC2942w2.m10818a(decorView, rootView2);
            lo0 lo0Var2 = ut1Var.f17184r;
            if (ut1Var.f17185s != null && lo0Var2 != null) {
                C3017xv c3017xv2 = (C3017xv) lo0Var2.findViewWithTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
                c3017xv2.getClass();
                xt1 xt1Var = new xt1(c3017xv2, ut1Var);
                int i5 = vt1.f17857a[this.f4597v.ordinal()];
                if (i5 == 1) {
                    WebView webView3 = ut1Var.f17167a;
                    webView3.getClass();
                    int height = webView3.getHeight();
                    n33 n33Var = n33.f10950a;
                    float f = (-height) - ut1Var.f17176j;
                    o33 o33Var = new o33(0.1d, 8.0d);
                    n33Var.getClass();
                    TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, f, 0.0f);
                    translateAnimation.setDuration(1000L);
                    translateAnimation.setInterpolator(o33Var);
                    translateAnimation.setAnimationListener(xt1Var);
                    c3017xv2.setAnimation(translateAnimation);
                    translateAnimation.start();
                } else if (i5 == 2) {
                    WebView webView4 = ut1Var.f17167a;
                    webView4.getClass();
                    int height2 = webView4.getHeight();
                    n33 n33Var2 = n33.f10950a;
                    float f2 = height2 + ut1Var.f17177k;
                    o33 o33Var2 = new o33(0.1d, 8.0d);
                    n33Var2.getClass();
                    TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, f2, 0.0f);
                    translateAnimation2.setDuration(1000L);
                    translateAnimation2.setInterpolator(o33Var2);
                    translateAnimation2.setAnimationListener(xt1Var);
                    c3017xv2.setAnimation(translateAnimation2);
                    translateAnimation2.start();
                } else if (i5 == 3 || i5 == 4) {
                    n33 n33Var3 = n33.f10950a;
                    o33 o33Var3 = new o33(0.1d, 8.0d);
                    n33Var3.getClass();
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(1000L);
                    scaleAnimation.setInterpolator(o33Var3);
                    scaleAnimation.setAnimationListener(xt1Var);
                    lo0Var2.setAnimation(scaleAnimation);
                    ValueAnimator valueAnimatorM10429b = ut1.m10429b(relativeLayout2, 0, ut1Var.f17170d ? 0 : ut1.f17165w, null);
                    scaleAnimation.start();
                    valueAnimatorM10429b.start();
                }
            }
            this.f4591a = 1;
            if (ut1.m10428a(ut1Var, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.TRUE;
    }
}
