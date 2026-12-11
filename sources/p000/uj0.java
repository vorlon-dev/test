package p000;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uj0 extends s44 {

    /* JADX INFO: renamed from: c */
    public final sj0 f17038c;

    /* JADX INFO: renamed from: d */
    public AnimatorSet f17039d;

    public uj0(sj0 sj0Var) {
        this.f17038c = sj0Var;
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: b */
    public final void mo9522b(ViewGroup viewGroup) {
        viewGroup.getClass();
        AnimatorSet animatorSet = this.f17039d;
        t44 t44Var = (t44) this.f17038c.f19021a;
        if (animatorSet == null) {
            t44Var.m9942c(this);
            return;
        }
        if (!t44Var.f15857g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            wj0.f18387a.m11027a(animatorSet);
        }
        if (q71.m9101J(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(t44Var);
            sb.append(" has been canceled");
            sb.append(t44Var.f15857g ? " with seeking." : ".");
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: c */
    public final void mo9523c(ViewGroup viewGroup) {
        viewGroup.getClass();
        t44 t44Var = (t44) this.f17038c.f19021a;
        AnimatorSet animatorSet = this.f17039d;
        if (animatorSet == null) {
            t44Var.m9942c(this);
            return;
        }
        animatorSet.start();
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Animator from operation " + t44Var + " has started.");
        }
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: d */
    public final void mo9747d(C2751rm c2751rm, ViewGroup viewGroup) {
        viewGroup.getClass();
        t44 t44Var = (t44) this.f17038c.f19021a;
        AnimatorSet animatorSet = this.f17039d;
        if (animatorSet == null) {
            t44Var.m9942c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !t44Var.f15853c.mTransitioning) {
            return;
        }
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + t44Var);
        }
        long jM10692a = vj0.f17724a.m10692a(animatorSet);
        long j = (long) (c2751rm.f14874c * jM10692a);
        if (j == 0) {
            j = 1;
        }
        if (j == jM10692a) {
            j = jM10692a - 1;
        }
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + t44Var);
        }
        wj0.f18387a.m11028b(animatorSet, j);
    }

    @Override // p000.s44
    /* JADX INFO: renamed from: e */
    public final void mo9748e(ViewGroup viewGroup) {
        uj0 uj0Var;
        viewGroup.getClass();
        sj0 sj0Var = this.f17038c;
        if (sj0Var.m11321i()) {
            return;
        }
        Context context = viewGroup.getContext();
        context.getClass();
        kx4 kx4VarM9850P = sj0Var.m9850P(context);
        this.f17039d = kx4VarM9850P != null ? (AnimatorSet) kx4VarM9850P.f9528b : null;
        t44 t44Var = (t44) sj0Var.f19021a;
        t61 t61Var = t44Var.f15853c;
        boolean z = t44Var.f15851a == 3;
        View view = t61Var.mView;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.f17039d;
        if (animatorSet != null) {
            uj0Var = this;
            animatorSet.addListener(new tj0(viewGroup, view, z, t44Var, uj0Var));
        } else {
            uj0Var = this;
        }
        AnimatorSet animatorSet2 = uj0Var.f17039d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
