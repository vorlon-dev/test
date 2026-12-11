package p000;

import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xt1 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ut1 f19172a;

    public xt1(C3017xv c3017xv, ut1 ut1Var) {
        this.f19172a = ut1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        nu4 nu4Var = this.f19172a.f17185s;
        if (nu4Var == null || nu4Var.f11402a.f8728m) {
            return;
        }
        ju4 ju4Var = nu4Var.f11403b;
        ((wj1) ju4Var.f8719d).m9398a(new tj1(ju4Var.f8716a));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
    }
}
