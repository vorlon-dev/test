package p000;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ws4 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f18536a;

    public ws4(View view) {
        this.f18536a = new WeakReference(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m11085a(float f) {
        View view = (View) this.f18536a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11086b() {
        View view = (View) this.f18536a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11087c(long j) {
        View view = (View) this.f18536a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11088d(ys4 ys4Var) {
        View view = (View) this.f18536a.get();
        if (view != null) {
            if (ys4Var != null) {
                view.animate().setListener(new kk4(ys4Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11089e(float f) {
        View view = (View) this.f18536a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
