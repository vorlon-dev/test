package p000;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: j5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2353j5 implements ga4 {

    /* JADX INFO: renamed from: a */
    public CharSequence f8166a;

    /* JADX INFO: renamed from: b */
    public CharSequence f8167b;

    /* JADX INFO: renamed from: c */
    public Intent f8168c;

    /* JADX INFO: renamed from: d */
    public char f8169d;

    /* JADX INFO: renamed from: e */
    public int f8170e;

    /* JADX INFO: renamed from: f */
    public char f8171f;

    /* JADX INFO: renamed from: g */
    public int f8172g;

    /* JADX INFO: renamed from: h */
    public Drawable f8173h;

    /* JADX INFO: renamed from: i */
    public Context f8174i;

    /* JADX INFO: renamed from: j */
    public CharSequence f8175j;

    /* JADX INFO: renamed from: k */
    public CharSequence f8176k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f8177l;

    /* JADX INFO: renamed from: m */
    public PorterDuff.Mode f8178m;

    /* JADX INFO: renamed from: n */
    public boolean f8179n;

    /* JADX INFO: renamed from: o */
    public boolean f8180o;

    /* JADX INFO: renamed from: p */
    public int f8181p;

    @Override // p000.ga4
    /* JADX INFO: renamed from: a */
    public final ga4 mo4086a(sj2 sj2Var) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.ga4
    /* JADX INFO: renamed from: b */
    public final sj2 mo4087b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m6309c() {
        Drawable drawable = this.f8173h;
        if (drawable != null) {
            if (this.f8179n || this.f8180o) {
                this.f8173h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f8173h = drawableMutate;
                if (this.f8179n) {
                    drawableMutate.setTintList(this.f8177l);
                }
                if (this.f8180o) {
                    this.f8173h.setTintMode(this.f8178m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f8172g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f8171f;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f8175j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f8173h;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f8177l;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f8178m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f8168c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f8170e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f8169d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f8166a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f8167b;
        return charSequence != null ? charSequence : this.f8166a;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f8176k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f8181p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f8181p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f8181p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f8181p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        this.f8171f = Character.toLowerCase(c);
        this.f8172g = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        this.f8181p = (z ? 1 : 0) | (this.f8181p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        this.f8181p = (z ? 2 : 0) | (this.f8181p & (-3));
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final ga4 setContentDescription(CharSequence charSequence) {
        this.f8175j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        this.f8181p = (z ? 16 : 0) | (this.f8181p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f8173h = this.f8174i.getDrawable(i);
        m6309c();
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f8177l = colorStateList;
        this.f8179n = true;
        m6309c();
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f8178m = mode;
        this.f8180o = true;
        m6309c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f8168c = intent;
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        this.f8169d = c;
        this.f8170e = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f8169d = c;
        this.f8170e = KeyEvent.normalizeMetaState(i);
        this.f8171f = Character.toLowerCase(c2);
        this.f8172g = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        this.f8166a = this.f8174i.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f8167b = charSequence;
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final ga4 setTooltipText(CharSequence charSequence) {
        this.f8176k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        this.f8181p = (this.f8181p & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f8175j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f8176k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        this.f8169d = c;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f8173h = drawable;
        m6309c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        this.f8171f = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f8166a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f8169d = c;
        this.f8171f = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        return this;
    }
}
