package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kt4 extends AnimatorListenerAdapter implements mk4 {

    /* JADX INFO: renamed from: a */
    public final View f9450a;

    /* JADX INFO: renamed from: b */
    public final int f9451b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f9452c;

    /* JADX INFO: renamed from: e */
    public boolean f9454e;

    /* JADX INFO: renamed from: f */
    public boolean f9455f = false;

    /* JADX INFO: renamed from: d */
    public final boolean f9453d = true;

    public kt4(View view, int i) {
        this.f9450a = view;
        this.f9451b = i;
        this.f9452c = (ViewGroup) view.getParent();
        m6925f(true);
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: b */
    public final void mo4339b() {
        m6925f(false);
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: c */
    public final void mo4340c(nk4 nk4Var) {
        if (!this.f9455f) {
            bt4.f1727a.mo3885W(this.f9450a, this.f9451b);
            ViewGroup viewGroup = this.f9452c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m6925f(false);
        nk4Var.m7786w(this);
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: e */
    public final void mo4342e() {
        m6925f(true);
    }

    /* JADX INFO: renamed from: f */
    public final void m6925f(boolean z) {
        ViewGroup viewGroup;
        if (!this.f9453d || this.f9454e == z || (viewGroup = this.f9452c) == null) {
            return;
        }
        this.f9454e = z;
        AbstractC3041yc.m11581j(viewGroup, z);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f9455f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f9455f) {
            bt4.f1727a.mo3885W(this.f9450a, this.f9451b);
            ViewGroup viewGroup = this.f9452c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m6925f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (this.f9455f) {
            return;
        }
        bt4.f1727a.mo3885W(this.f9450a, this.f9451b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (this.f9455f) {
            return;
        }
        bt4.f1727a.mo3885W(this.f9450a, 0);
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: d */
    public final void mo4341d() {
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: a */
    public final void mo4343a(nk4 nk4Var) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
