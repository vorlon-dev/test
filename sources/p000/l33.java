package p000;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l33 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final View f9646a;

    /* JADX INFO: renamed from: b */
    public ViewTreeObserver f9647b;

    /* JADX INFO: renamed from: c */
    public final Runnable f9648c;

    public l33(View view, Runnable runnable) {
        this.f9646a = view;
        this.f9647b = view.getViewTreeObserver();
        this.f9648c = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static void m7072a(View view, Runnable runnable) {
        if (view == null) {
            C0522cg.m1954n("view == null");
            return;
        }
        l33 l33Var = new l33(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(l33Var);
        view.addOnAttachStateChangeListener(l33Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f9647b.isAlive();
        View view = this.f9646a;
        if (zIsAlive) {
            this.f9647b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f9648c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f9647b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f9647b.isAlive();
        View view2 = this.f9646a;
        if (zIsAlive) {
            this.f9647b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
