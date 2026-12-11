package p000;

import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qa4 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14016a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ wa4 f14017b;

    public /* synthetic */ qa4(wa4 wa4Var, int i) {
        this.f14016a = i;
        this.f14017b = wa4Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ua4 ua4Var;
        int i = this.f14016a;
        wa4 wa4Var = this.f14017b;
        switch (i) {
            case 0:
                if (!wa4Var.mRefreshing) {
                    wa4Var.reset();
                } else {
                    wa4Var.mProgress.setAlpha(255);
                    wa4Var.mProgress.start();
                    if (wa4Var.mNotify && (ua4Var = wa4Var.mListener) != null) {
                        ua4Var.onRefresh();
                    }
                    wa4Var.mCurrentTargetOffsetTop = wa4Var.mCircleView.getTop();
                }
                break;
            default:
                if (!wa4Var.mScale) {
                    wa4Var.startScaleDownAnimation(null);
                }
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i = this.f14016a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i = this.f14016a;
    }

    /* JADX INFO: renamed from: a */
    private final void m9179a(Animation animation) {
    }

    /* JADX INFO: renamed from: b */
    private final void m9180b(Animation animation) {
    }

    /* JADX INFO: renamed from: c */
    private final void m9181c(Animation animation) {
    }

    /* JADX INFO: renamed from: d */
    private final void m9182d(Animation animation) {
    }
}
