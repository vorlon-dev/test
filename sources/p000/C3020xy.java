package p000;

import android.animation.Animator;

/* JADX INFO: renamed from: xy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3020xy implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3065yy f19274a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3115zy f19275b;

    public C3020xy(C3115zy c3115zy, C3065yy c3065yy) {
        this.f19275b = c3115zy;
        this.f19274a = c3065yy;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        C3115zy c3115zy = this.f19275b;
        C3065yy c3065yy = this.f19274a;
        c3115zy.m12119a(1.0f, c3065yy, true);
        c3065yy.f20126k = c3065yy.f20120e;
        c3065yy.f20127l = c3065yy.f20121f;
        c3065yy.f20128m = c3065yy.f20122g;
        c3065yy.m11806a((c3065yy.f20125j + 1) % c3065yy.f20124i.length);
        if (!c3115zy.f20840f) {
            c3115zy.f20839e += 1.0f;
            return;
        }
        c3115zy.f20840f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (c3065yy.f20129n) {
            c3065yy.f20129n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f19275b.f20839e = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
