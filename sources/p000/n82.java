package p000;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n82 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ p82 f11029a;

    public n82(p82 p82Var) {
        this.f11029a = p82Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        p82 p82Var = this.f11029a;
        l82 l82Var = p82Var.f13229G;
        C2359jb c2359jb = p82Var.f13237O;
        if (i != 1 || c2359jb.getInputMethodMode() == 2 || c2359jb.getContentView() == null) {
            return;
        }
        p82Var.f13233K.removeCallbacks(l82Var);
        l82Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
