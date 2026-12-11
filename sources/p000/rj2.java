package p000;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rj2 implements ga4 {

    /* JADX INFO: renamed from: A */
    public sj2 f14796A;

    /* JADX INFO: renamed from: B */
    public MenuItem.OnActionExpandListener f14797B;

    /* JADX INFO: renamed from: a */
    public final int f14799a;

    /* JADX INFO: renamed from: b */
    public final int f14800b;

    /* JADX INFO: renamed from: c */
    public final int f14801c;

    /* JADX INFO: renamed from: d */
    public final int f14802d;

    /* JADX INFO: renamed from: e */
    public CharSequence f14803e;

    /* JADX INFO: renamed from: f */
    public CharSequence f14804f;

    /* JADX INFO: renamed from: g */
    public Intent f14805g;

    /* JADX INFO: renamed from: h */
    public char f14806h;

    /* JADX INFO: renamed from: j */
    public char f14808j;

    /* JADX INFO: renamed from: l */
    public Drawable f14810l;

    /* JADX INFO: renamed from: n */
    public final kj2 f14812n;

    /* JADX INFO: renamed from: o */
    public e84 f14813o;

    /* JADX INFO: renamed from: p */
    public MenuItem.OnMenuItemClickListener f14814p;

    /* JADX INFO: renamed from: q */
    public CharSequence f14815q;

    /* JADX INFO: renamed from: r */
    public CharSequence f14816r;

    /* JADX INFO: renamed from: y */
    public int f14823y;

    /* JADX INFO: renamed from: z */
    public View f14824z;

    /* JADX INFO: renamed from: i */
    public int f14807i = 4096;

    /* JADX INFO: renamed from: k */
    public int f14809k = 4096;

    /* JADX INFO: renamed from: m */
    public int f14811m = 0;

    /* JADX INFO: renamed from: s */
    public ColorStateList f14817s = null;

    /* JADX INFO: renamed from: t */
    public PorterDuff.Mode f14818t = null;

    /* JADX INFO: renamed from: u */
    public boolean f14819u = false;

    /* JADX INFO: renamed from: v */
    public boolean f14820v = false;

    /* JADX INFO: renamed from: w */
    public boolean f14821w = false;

    /* JADX INFO: renamed from: x */
    public int f14822x = 16;

    /* JADX INFO: renamed from: C */
    public boolean f14798C = false;

    public rj2(kj2 kj2Var, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f14812n = kj2Var;
        this.f14799a = i2;
        this.f14800b = i;
        this.f14801c = i3;
        this.f14802d = i4;
        this.f14803e = charSequence;
        this.f14823y = i5;
    }

    /* JADX INFO: renamed from: c */
    public static void m9524c(int i, int i2, String str, StringBuilder sb) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // p000.ga4
    /* JADX INFO: renamed from: a */
    public final ga4 mo4086a(sj2 sj2Var) {
        this.f14824z = null;
        this.f14796A = sj2Var;
        this.f14812n.m6836p(true);
        sj2 sj2Var2 = this.f14796A;
        if (sj2Var2 != null) {
            sj2Var2.f15482a = new r55(this, 19);
            sj2Var2.f15483b.setVisibilityListener(sj2Var2);
        }
        return this;
    }

    @Override // p000.ga4
    /* JADX INFO: renamed from: b */
    public final sj2 mo4087b() {
        return this.f14796A;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f14823y & 8) == 0) {
            return false;
        }
        if (this.f14824z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f14797B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f14812n.mo3336d(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final Drawable m9525d(Drawable drawable) {
        if (drawable != null && this.f14821w && (this.f14819u || this.f14820v)) {
            drawable = drawable.mutate();
            if (this.f14819u) {
                drawable.setTintList(this.f14817s);
            }
            if (this.f14820v) {
                drawable.setTintMode(this.f14818t);
            }
            this.f14821w = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9526e() {
        sj2 sj2Var;
        if ((this.f14823y & 8) != 0) {
            if (this.f14824z == null && (sj2Var = this.f14796A) != null) {
                this.f14824z = sj2Var.f15483b.onCreateActionView(this);
            }
            if (this.f14824z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m9526e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f14797B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f14812n.mo3338f(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m9527f(boolean z) {
        int i = this.f14822x;
        if (z) {
            this.f14822x = i | 32;
        } else {
            this.f14822x = i & (-33);
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f14824z;
        if (view != null) {
            return view;
        }
        sj2 sj2Var = this.f14796A;
        if (sj2Var == null) {
            return null;
        }
        View viewOnCreateActionView = sj2Var.f15483b.onCreateActionView(this);
        this.f14824z = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f14809k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f14808j;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f14815q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f14800b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f14810l;
        if (drawable != null) {
            return m9525d(drawable);
        }
        int i = this.f14811m;
        if (i == 0) {
            return null;
        }
        Drawable drawableM10766e = vx5.m10766e(this.f14812n.f9269a, i);
        this.f14811m = 0;
        this.f14810l = drawableM10766e;
        return m9525d(drawableM10766e);
    }

    @Override // p000.ga4, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f14817s;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f14818t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f14805g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f14799a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f14807i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f14806h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f14801c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f14813o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f14803e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f14804f;
        return charSequence != null ? charSequence : this.f14803e;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f14816r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f14813o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f14798C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f14822x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f14822x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f14822x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        sj2 sj2Var = this.f14796A;
        if (sj2Var == null || !sj2Var.f15483b.overridesItemVisibility()) {
            return (this.f14822x & 8) == 0;
        }
        return (this.f14822x & 8) == 0 && this.f14796A.f15483b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i2;
        kj2 kj2Var = this.f14812n;
        Context context = kj2Var.f9269a;
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.f14824z = viewInflate;
        this.f14796A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i2 = this.f14799a) > 0) {
            viewInflate.setId(i2);
        }
        kj2Var.f9279k = true;
        kj2Var.m6836p(true);
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f14808j == c && this.f14809k == i) {
            return this;
        }
        this.f14808j = Character.toLowerCase(c);
        this.f14809k = KeyEvent.normalizeMetaState(i);
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.f14822x;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f14822x = i2;
        if (i != i2) {
            this.f14812n.m6836p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i = this.f14822x;
        int i2 = i & 4;
        kj2 kj2Var = this.f14812n;
        if (i2 == 0) {
            int i3 = (i & (-3)) | (z ? 2 : 0);
            this.f14822x = i3;
            if (i != i3) {
                kj2Var.m6836p(false);
            }
            return this;
        }
        ArrayList arrayList = kj2Var.f9274f;
        int size = arrayList.size();
        kj2Var.m6843w();
        for (int i4 = 0; i4 < size; i4++) {
            rj2 rj2Var = (rj2) arrayList.get(i4);
            if (rj2Var.f14800b == this.f14800b && (rj2Var.f14822x & 4) != 0 && rj2Var.isCheckable()) {
                boolean z2 = rj2Var == this;
                int i5 = rj2Var.f14822x;
                int i6 = (z2 ? 2 : 0) | (i5 & (-3));
                rj2Var.f14822x = i6;
                if (i5 != i6) {
                    rj2Var.f14812n.m6836p(false);
                }
            }
        }
        kj2Var.m6842v();
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final ga4 setContentDescription(CharSequence charSequence) {
        this.f14815q = charSequence;
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        int i = this.f14822x;
        if (z) {
            this.f14822x = i | 16;
        } else {
            this.f14822x = i & (-17);
        }
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f14810l = null;
        this.f14811m = i;
        this.f14821w = true;
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f14817s = colorStateList;
        this.f14819u = true;
        this.f14821w = true;
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f14818t = mode;
        this.f14820v = true;
        this.f14821w = true;
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f14805g = intent;
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.f14806h == c && this.f14807i == i) {
            return this;
        }
        this.f14806h = c;
        this.f14807i = KeyEvent.normalizeMetaState(i);
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f14797B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f14814p = onMenuItemClickListener;
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f14806h = c;
        this.f14807i = KeyEvent.normalizeMetaState(i);
        this.f14808j = Character.toLowerCase(c2);
        this.f14809k = KeyEvent.normalizeMetaState(i2);
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            C0522cg.m1952l("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
            return;
        }
        this.f14823y = i;
        kj2 kj2Var = this.f14812n;
        kj2Var.f9279k = true;
        kj2Var.m6836p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f14803e = charSequence;
        this.f14812n.m6836p(false);
        e84 e84Var = this.f14813o;
        if (e84Var != null) {
            e84Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f14804f = charSequence;
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // p000.ga4, android.view.MenuItem
    public final ga4 setTooltipText(CharSequence charSequence) {
        this.f14816r = charSequence;
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i = this.f14822x;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f14822x = i2;
        if (i != i2) {
            kj2 kj2Var = this.f14812n;
            kj2Var.f9276h = true;
            kj2Var.m6836p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f14803e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f14811m = 0;
        this.f14810l = drawable;
        this.f14821w = true;
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.f14812n.f9269a.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.f14806h == c) {
            return this;
        }
        this.f14806h = c;
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f14806h = c;
        this.f14808j = Character.toLowerCase(c2);
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.f14808j == c) {
            return this;
        }
        this.f14808j = Character.toLowerCase(c);
        this.f14812n.m6836p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.f14824z = view;
        this.f14796A = null;
        if (view != null && view.getId() == -1 && (i = this.f14799a) > 0) {
            view.setId(i);
        }
        kj2 kj2Var = this.f14812n;
        kj2Var.f9279k = true;
        kj2Var.m6836p(true);
        return this;
    }
}
