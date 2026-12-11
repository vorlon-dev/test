package p000;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qj0 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ t44 f14188a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f14189b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f14190c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ rj0 f14191d;

    public qj0(t44 t44Var, ViewGroup viewGroup, View view, rj0 rj0Var) {
        this.f14188a = t44Var;
        this.f14189b = viewGroup;
        this.f14190c = view;
        this.f14191d = rj0Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        ViewGroup viewGroup = this.f14189b;
        viewGroup.post(new RunnableC0473bd(viewGroup, this.f14190c, this.f14191d, 8));
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f14188a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
        if (q71.m9101J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f14188a + " has reached onAnimationStart.");
        }
    }
}
