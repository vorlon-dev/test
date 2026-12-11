package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ea4 {

    /* JADX INFO: renamed from: A */
    public CharSequence f4179A;

    /* JADX INFO: renamed from: B */
    public CharSequence f4180B;

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ fa4 f4183E;

    /* JADX INFO: renamed from: a */
    public final Menu f4184a;

    /* JADX INFO: renamed from: h */
    public boolean f4191h;

    /* JADX INFO: renamed from: i */
    public int f4192i;

    /* JADX INFO: renamed from: j */
    public int f4193j;

    /* JADX INFO: renamed from: k */
    public CharSequence f4194k;

    /* JADX INFO: renamed from: l */
    public CharSequence f4195l;

    /* JADX INFO: renamed from: m */
    public int f4196m;

    /* JADX INFO: renamed from: n */
    public char f4197n;

    /* JADX INFO: renamed from: o */
    public int f4198o;

    /* JADX INFO: renamed from: p */
    public char f4199p;

    /* JADX INFO: renamed from: q */
    public int f4200q;

    /* JADX INFO: renamed from: r */
    public int f4201r;

    /* JADX INFO: renamed from: s */
    public boolean f4202s;

    /* JADX INFO: renamed from: t */
    public boolean f4203t;

    /* JADX INFO: renamed from: u */
    public boolean f4204u;

    /* JADX INFO: renamed from: v */
    public int f4205v;

    /* JADX INFO: renamed from: w */
    public int f4206w;

    /* JADX INFO: renamed from: x */
    public String f4207x;

    /* JADX INFO: renamed from: y */
    public String f4208y;

    /* JADX INFO: renamed from: z */
    public sj2 f4209z;

    /* JADX INFO: renamed from: C */
    public ColorStateList f4181C = null;

    /* JADX INFO: renamed from: D */
    public PorterDuff.Mode f4182D = null;

    /* JADX INFO: renamed from: b */
    public int f4185b = 0;

    /* JADX INFO: renamed from: c */
    public int f4186c = 0;

    /* JADX INFO: renamed from: d */
    public int f4187d = 0;

    /* JADX INFO: renamed from: e */
    public int f4188e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f4189f = true;

    /* JADX INFO: renamed from: g */
    public boolean f4190g = true;

    public ea4(fa4 fa4Var, Menu menu) {
        this.f4183E = fa4Var;
        this.f4184a = menu;
    }

    /* JADX INFO: renamed from: a */
    public final Object m3345a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f4183E.f4915c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3346b(MenuItem menuItem) {
        fa4 fa4Var = this.f4183E;
        Context context = fa4Var.f4915c;
        boolean z = false;
        menuItem.setChecked(this.f4202s).setVisible(this.f4203t).setEnabled(this.f4204u).setCheckable(this.f4201r >= 1).setTitleCondensed(this.f4195l).setIcon(this.f4196m);
        int i = this.f4205v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.f4208y != null) {
            if (context.isRestricted()) {
                C0522cg.m1953m("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            if (fa4Var.f4916d == null) {
                fa4Var.f4916d = fa4.m3586a(context);
            }
            Object obj = fa4Var.f4916d;
            String str = this.f4208y;
            da4 da4Var = new da4();
            da4Var.f3551b = obj;
            Class<?> cls = obj.getClass();
            try {
                da4Var.f3552c = cls.getMethod(str, da4.f3549d);
                menuItem.setOnMenuItemClickListener(da4Var);
            } catch (Exception e) {
                StringBuilder sbM7642r = n32.m7642r("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbM7642r.append(cls.getName());
                InflateException inflateException = new InflateException(sbM7642r.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.f4201r >= 2) {
            if (menuItem instanceof rj2) {
                rj2 rj2Var = (rj2) menuItem;
                rj2Var.f14822x = (rj2Var.f14822x & (-5)) | 4;
            } else if (menuItem instanceof vj2) {
                vj2 vj2Var = (vj2) menuItem;
                ga4 ga4Var = vj2Var.f17726c;
                try {
                    if (vj2Var.f17727d == null) {
                        vj2Var.f17727d = ga4Var.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    vj2Var.f17727d.invoke(ga4Var, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.f4207x;
        if (str2 != null) {
            menuItem.setActionView((View) m3345a(str2, fa4.f4911e, fa4Var.f4913a));
            z = true;
        }
        int i2 = this.f4206w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        sj2 sj2Var = this.f4209z;
        if (sj2Var != null) {
            if (menuItem instanceof ga4) {
                ((ga4) menuItem).mo4086a(sj2Var);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f4179A;
        boolean z2 = menuItem instanceof ga4;
        if (z2) {
            ((ga4) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            rx1.m9699l(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f4180B;
        if (z2) {
            ((ga4) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            rx1.m9707t(menuItem, charSequence2);
        }
        char c = this.f4197n;
        int i3 = this.f4198o;
        if (z2) {
            ((ga4) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            rx1.m9697j(menuItem, c, i3);
        }
        char c2 = this.f4199p;
        int i4 = this.f4200q;
        if (z2) {
            ((ga4) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            rx1.m9703p(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.f4182D;
        if (mode != null) {
            if (z2) {
                ((ga4) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                rx1.m9702o(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f4181C;
        if (colorStateList != null) {
            if (z2) {
                ((ga4) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                rx1.m9701n(menuItem, colorStateList);
            }
        }
    }
}
