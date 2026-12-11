package p000;

import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uj2 implements MenuItem.OnActionExpandListener {

    /* JADX INFO: renamed from: a */
    public final MenuItem.OnActionExpandListener f17041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vj2 f17042b;

    public uj2(vj2 vj2Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f17042b = vj2Var;
        this.f17041a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f17041a.onMenuItemActionCollapse(this.f17042b.m1190c(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f17041a.onMenuItemActionExpand(this.f17042b.m1190c(menuItem));
    }
}
