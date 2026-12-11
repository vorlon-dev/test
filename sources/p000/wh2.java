package p000;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.zen.music.zenmusic.C1261R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wh2 {

    /* JADX INFO: renamed from: a */
    public final vh2 f18332a;

    /* JADX INFO: renamed from: b */
    public m04 f18333b;

    /* JADX INFO: renamed from: c */
    public int f18334c;

    /* JADX INFO: renamed from: d */
    public int f18335d;

    /* JADX INFO: renamed from: e */
    public int f18336e;

    /* JADX INFO: renamed from: f */
    public int f18337f;

    /* JADX INFO: renamed from: g */
    public int f18338g;

    /* JADX INFO: renamed from: h */
    public int f18339h;

    /* JADX INFO: renamed from: i */
    public PorterDuff.Mode f18340i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f18341j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f18342k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f18343l;

    /* JADX INFO: renamed from: m */
    public di2 f18344m;

    /* JADX INFO: renamed from: q */
    public boolean f18348q;

    /* JADX INFO: renamed from: s */
    public RippleDrawable f18350s;

    /* JADX INFO: renamed from: t */
    public int f18351t;

    /* JADX INFO: renamed from: n */
    public boolean f18345n = false;

    /* JADX INFO: renamed from: o */
    public boolean f18346o = false;

    /* JADX INFO: renamed from: p */
    public boolean f18347p = false;

    /* JADX INFO: renamed from: r */
    public boolean f18349r = true;

    public wh2(vh2 vh2Var, m04 m04Var) {
        this.f18332a = vh2Var;
        this.f18333b = m04Var;
    }

    /* JADX INFO: renamed from: a */
    public final x04 m11016a() {
        RippleDrawable rippleDrawable = this.f18350s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.f18350s.getNumberOfLayers();
        RippleDrawable rippleDrawable2 = this.f18350s;
        return numberOfLayers > 2 ? (x04) rippleDrawable2.getDrawable(2) : (x04) rippleDrawable2.getDrawable(1);
    }

    /* JADX INFO: renamed from: b */
    public final di2 m11017b(boolean z) {
        RippleDrawable rippleDrawable = this.f18350s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (di2) ((LayerDrawable) ((InsetDrawable) this.f18350s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    public final void m11018c(m04 m04Var) {
        this.f18333b = m04Var;
        if (m11017b(false) != null) {
            m11017b(false).setShapeAppearanceModel(m04Var);
        }
        if (m11017b(true) != null) {
            m11017b(true).setShapeAppearanceModel(m04Var);
        }
        if (m11016a() != null) {
            m11016a().setShapeAppearanceModel(m04Var);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11019d(int i, int i2) {
        WeakHashMap weakHashMap = cs4.f3237a;
        vh2 vh2Var = this.f18332a;
        int paddingStart = vh2Var.getPaddingStart();
        int paddingTop = vh2Var.getPaddingTop();
        int paddingEnd = vh2Var.getPaddingEnd();
        int paddingBottom = vh2Var.getPaddingBottom();
        int i3 = this.f18336e;
        int i4 = this.f18337f;
        this.f18337f = i2;
        this.f18336e = i;
        if (!this.f18346o) {
            m11020e();
        }
        vh2Var.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    /* JADX INFO: renamed from: e */
    public final void m11020e() {
        di2 di2Var = new di2(this.f18333b);
        vh2 vh2Var = this.f18332a;
        di2Var.f3718a.f2273b = new kq0(vh2Var.getContext());
        di2Var.m3115h();
        di2Var.setTintList(this.f18341j);
        PorterDuff.Mode mode = this.f18340i;
        if (mode != null) {
            di2Var.setTintMode(mode);
        }
        float f = this.f18339h;
        ColorStateList colorStateList = this.f18342k;
        di2Var.f3718a.f2281j = f;
        di2Var.invalidateSelf();
        ci2 ci2Var = di2Var.f3718a;
        if (ci2Var.f2275d != colorStateList) {
            ci2Var.f2275d = colorStateList;
            di2Var.onStateChange(di2Var.getState());
        }
        di2 di2Var2 = new di2(this.f18333b);
        di2Var2.setTint(0);
        float f2 = this.f18339h;
        int iM10185m = this.f18345n ? tx3.m10185m(vh2Var, C1261R.attr.colorSurface) : 0;
        di2Var2.f3718a.f2281j = f2;
        di2Var2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM10185m);
        ci2 ci2Var2 = di2Var2.f3718a;
        if (ci2Var2.f2275d != colorStateListValueOf) {
            ci2Var2.f2275d = colorStateListValueOf;
            di2Var2.onStateChange(di2Var2.getState());
        }
        di2 di2Var3 = new di2(this.f18333b);
        this.f18344m = di2Var3;
        di2Var3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(xq3.m11373a(this.f18343l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{di2Var2, di2Var}), this.f18334c, this.f18336e, this.f18335d, this.f18337f), this.f18344m);
        this.f18350s = rippleDrawable;
        vh2Var.setInternalBackground(rippleDrawable);
        di2 di2VarM11017b = m11017b(false);
        if (di2VarM11017b != null) {
            float f3 = this.f18351t;
            ci2 ci2Var3 = di2VarM11017b.f3718a;
            if (ci2Var3.f2284m != f3) {
                ci2Var3.f2284m = f3;
                di2VarM11017b.m3115h();
            }
            di2VarM11017b.setState(vh2Var.getDrawableState());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11021f() {
        di2 di2VarM11017b = m11017b(false);
        di2 di2VarM11017b2 = m11017b(true);
        if (di2VarM11017b != null) {
            float f = this.f18339h;
            ColorStateList colorStateList = this.f18342k;
            di2VarM11017b.f3718a.f2281j = f;
            di2VarM11017b.invalidateSelf();
            ci2 ci2Var = di2VarM11017b.f3718a;
            if (ci2Var.f2275d != colorStateList) {
                ci2Var.f2275d = colorStateList;
                di2VarM11017b.onStateChange(di2VarM11017b.getState());
            }
            if (di2VarM11017b2 != null) {
                float f2 = this.f18339h;
                int iM10185m = this.f18345n ? tx3.m10185m(this.f18332a, C1261R.attr.colorSurface) : 0;
                di2VarM11017b2.f3718a.f2281j = f2;
                di2VarM11017b2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM10185m);
                ci2 ci2Var2 = di2VarM11017b2.f3718a;
                if (ci2Var2.f2275d != colorStateListValueOf) {
                    ci2Var2.f2275d = colorStateListValueOf;
                    di2VarM11017b2.onStateChange(di2VarM11017b2.getState());
                }
            }
        }
    }
}
