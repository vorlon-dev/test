package p000;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rj0 extends s44 {

    /* JADX INFO: renamed from: c */
    public final sj0 f14793c;

    public rj0(sj0 sj0Var) {
        this.f14793c = sj0Var;
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: b */
    public final void mo9522b(ViewGroup viewGroup) {
        viewGroup.getClass();
        t44 t44Var = (t44) this.f14793c.f19021a;
        View view = t44Var.f15853c.mView;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        t44Var.m9942c(this);
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Animation from operation " + t44Var + " has been cancelled.");
        }
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: c */
    public final void mo9523c(ViewGroup viewGroup) {
        viewGroup.getClass();
        sj0 sj0Var = this.f14793c;
        t44 t44Var = (t44) sj0Var.f19021a;
        if (sj0Var.m11321i()) {
            t44Var.m9942c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = t44Var.f15853c.mView;
        context.getClass();
        kx4 kx4VarM9850P = sj0Var.m9850P(context);
        if (kx4VarM9850P == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        Animation animation = (Animation) kx4VarM9850P.f9527a;
        if (animation == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        if (t44Var.f15851a != 1) {
            view.startAnimation(animation);
            t44Var.m9942c(this);
            return;
        }
        viewGroup.startViewTransition(view);
        z61 z61Var = new z61(animation, viewGroup, view);
        z61Var.setAnimationListener(new qj0(t44Var, viewGroup, view, this));
        view.startAnimation(z61Var);
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Animation from operation " + t44Var + " has started.");
        }
    }
}
