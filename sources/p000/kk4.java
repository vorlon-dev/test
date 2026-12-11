package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kk4 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9316a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9317b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9318c;

    public kk4(ys4 ys4Var, View view) {
        this.f9317b = ys4Var;
        this.f9318c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f9316a) {
            case 1:
                ((ys4) this.f9317b).mo3258a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.f9316a;
        Object obj = this.f9317b;
        switch (i) {
            case 0:
                ((C1478ge) obj).remove(animator);
                ((nk4) this.f9318c).f11233z.remove(animator);
                break;
            default:
                ((ys4) obj).mo3260c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f9316a) {
            case 0:
                ((nk4) this.f9318c).f11233z.add(animator);
                break;
            default:
                ((ys4) this.f9317b).mo3259b();
                break;
        }
    }

    public kk4(nk4 nk4Var, C1478ge c1478ge) {
        this.f9318c = nk4Var;
        this.f9317b = c1478ge;
    }
}
