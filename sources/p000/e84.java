package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e84 extends kj2 implements SubMenu {

    /* JADX INFO: renamed from: A */
    public final kj2 f4148A;

    /* JADX INFO: renamed from: B */
    public final rj2 f4149B;

    public e84(Context context, kj2 kj2Var, rj2 rj2Var) {
        super(context);
        this.f4148A = kj2Var;
        this.f4149B = rj2Var;
    }

    @Override // p000.kj2
    /* JADX INFO: renamed from: d */
    public final boolean mo3336d(rj2 rj2Var) {
        return this.f4148A.mo3336d(rj2Var);
    }

    @Override // p000.kj2
    /* JADX INFO: renamed from: e */
    public final boolean mo3337e(kj2 kj2Var, MenuItem menuItem) {
        return super.mo3337e(kj2Var, menuItem) || this.f4148A.mo3337e(kj2Var, menuItem);
    }

    @Override // p000.kj2
    /* JADX INFO: renamed from: f */
    public final boolean mo3338f(rj2 rj2Var) {
        return this.f4148A.mo3338f(rj2Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f4149B;
    }

    @Override // p000.kj2
    /* JADX INFO: renamed from: j */
    public final String mo3339j() {
        rj2 rj2Var = this.f4149B;
        int i = rj2Var != null ? rj2Var.f14799a : 0;
        if (i == 0) {
            return null;
        }
        return n32.m7629e(i, "android:menu:actionviewstates:");
    }

    @Override // p000.kj2
    /* JADX INFO: renamed from: k */
    public final kj2 mo3340k() {
        return this.f4148A.mo3340k();
    }

    @Override // p000.kj2
    /* JADX INFO: renamed from: m */
    public final boolean mo3341m() {
        return this.f4148A.mo3341m();
    }

    @Override // p000.kj2
    /* JADX INFO: renamed from: n */
    public final boolean mo3342n() {
        return this.f4148A.mo3342n();
    }

    @Override // p000.kj2
    /* JADX INFO: renamed from: o */
    public final boolean mo3343o() {
        return this.f4148A.mo3343o();
    }

    @Override // p000.kj2, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.f4148A.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m6841u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m6841u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m6841u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f4149B.setIcon(drawable);
        return this;
    }

    @Override // p000.kj2, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f4148A.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.f4149B.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        m6841u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        m6841u(i, null, 0, null, null);
        return this;
    }
}
