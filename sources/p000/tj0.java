package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tj0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f16138a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f16139b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f16140c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ t44 f16141d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ uj0 f16142e;

    public tj0(ViewGroup viewGroup, View view, boolean z, t44 t44Var, uj0 uj0Var) {
        this.f16138a = viewGroup;
        this.f16139b = view;
        this.f16140c = z;
        this.f16141d = t44Var;
        this.f16142e = uj0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        ViewGroup viewGroup = this.f16138a;
        View view = this.f16139b;
        viewGroup.endViewTransition(view);
        boolean z = this.f16140c;
        t44 t44Var = this.f16141d;
        if (z) {
            int i = t44Var.f15851a;
            view.getClass();
            ba0.m1362a(i, view, viewGroup);
        }
        uj0 uj0Var = this.f16142e;
        ((t44) uj0Var.f17038c.f19021a).m9942c(uj0Var);
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Animator from operation " + t44Var + " has ended.");
        }
    }
}
