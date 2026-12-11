package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hw0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final View f6825a;

    /* JADX INFO: renamed from: b */
    public boolean f6826b = false;

    public hw0(View view) {
        this.f6825a = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ft4 ft4Var = bt4.f1727a;
        View view = this.f6825a;
        ft4Var.mo3449U(view, 1.0f);
        if (this.f6826b) {
            view.setLayerType(0, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        WeakHashMap weakHashMap = cs4.f3237a;
        View view = this.f6825a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f6826b = true;
            view.setLayerType(2, null);
        }
    }
}
