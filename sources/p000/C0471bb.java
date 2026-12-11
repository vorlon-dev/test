package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: bb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0471bb {

    /* JADX INFO: renamed from: b */
    public static final PorterDuff.Mode f1415b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    public static C0471bb f1416c;

    /* JADX INFO: renamed from: a */
    public yo3 f1417a;

    /* JADX INFO: renamed from: a */
    public static synchronized C0471bb m1388a() {
        try {
            if (f1416c == null) {
                m1389c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1416c;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized void m1389c() {
        if (f1416c == null) {
            C0471bb c0471bb = new C0471bb();
            f1416c = c0471bb;
            c0471bb.f1417a = yo3.m11724c();
            yo3 yo3Var = f1416c.f1417a;
            C0017ab c0017ab = new C0017ab();
            c0017ab.f179a = new int[]{2131165294, 2131165292, 2131165218};
            c0017ab.f180b = new int[]{2131165242, C1261R.drawable.abc_seekbar_tick_mark_material, C1261R.drawable.abc_ic_menu_share_mtrl_alpha, C1261R.drawable.abc_ic_menu_copy_mtrl_am_alpha, C1261R.drawable.abc_ic_menu_cut_mtrl_alpha, C1261R.drawable.abc_ic_menu_selectall_mtrl_alpha, C1261R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
            c0017ab.f181c = new int[]{2131165291, 2131165293, 2131165235, C1261R.drawable.abc_text_cursor_material, 2131165288, 2131165289, 2131165290};
            c0017ab.f182d = new int[]{2131165267, C1261R.drawable.abc_cab_background_internal_bg, 2131165266};
            c0017ab.f183e = new int[]{C1261R.drawable.abc_tab_indicator_material, C1261R.drawable.abc_textfield_search_material};
            c0017ab.f184f = new int[]{C1261R.drawable.abc_btn_check_material, C1261R.drawable.abc_btn_radio_material, C1261R.drawable.abc_btn_check_material_anim, C1261R.drawable.abc_btn_radio_material_anim};
            synchronized (yo3Var) {
                yo3Var.f19894e = c0017ab;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1390d(Drawable drawable, o60 o60Var, int[] iArr) {
        PorterDuff.Mode mode = yo3.f19887f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = o60Var.f11633b;
        if (!z && !o60Var.f11632a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterM11725f = null;
        ColorStateList colorStateList = z ? (ColorStateList) o60Var.f11634c : null;
        PorterDuff.Mode mode2 = o60Var.f11632a ? (PorterDuff.Mode) o60Var.f11635d : yo3.f19887f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterM11725f = yo3.m11725f(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterM11725f);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Drawable m1391b(Context context, int i) {
        return this.f1417a.m11728d(context, i);
    }
}
