package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wt1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ut1 f18545a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ nt4 f18546b;

    public wt1(ut1 ut1Var, nt4 nt4Var) {
        this.f18545a = ut1Var;
        this.f18546b = nt4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws Exception {
        animator.getClass();
        ut1.C2886a c2886a = ut1.Companion;
        this.f18545a.m10430c();
        this.f18546b.m7827a();
    }
}
