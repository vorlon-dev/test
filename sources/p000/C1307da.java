package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: da */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1307da {

    /* JADX INFO: renamed from: a */
    public final View f3539a;

    /* JADX INFO: renamed from: d */
    public o60 f3542d;

    /* JADX INFO: renamed from: e */
    public o60 f3543e;

    /* JADX INFO: renamed from: f */
    public o60 f3544f;

    /* JADX INFO: renamed from: c */
    public int f3541c = -1;

    /* JADX INFO: renamed from: b */
    public final C0471bb f3540b = C0471bb.m1388a();

    public C1307da(View view) {
        this.f3539a = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m2933a() {
        View view = this.f3539a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f3542d != null) {
                if (this.f3544f == null) {
                    this.f3544f = new o60();
                }
                o60 o60Var = this.f3544f;
                o60Var.f11634c = null;
                o60Var.f11633b = false;
                o60Var.f11635d = null;
                o60Var.f11632a = false;
                WeakHashMap weakHashMap = cs4.f3237a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    o60Var.f11633b = true;
                    o60Var.f11634c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    o60Var.f11632a = true;
                    o60Var.f11635d = backgroundTintMode;
                }
                if (o60Var.f11633b || o60Var.f11632a) {
                    C0471bb.m1390d(background, o60Var, view.getDrawableState());
                    return;
                }
            }
            o60 o60Var2 = this.f3543e;
            if (o60Var2 != null) {
                C0471bb.m1390d(background, o60Var2, view.getDrawableState());
                return;
            }
            o60 o60Var3 = this.f3542d;
            if (o60Var3 != null) {
                C0471bb.m1390d(background, o60Var3, view.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final ColorStateList m2934b() {
        o60 o60Var = this.f3543e;
        if (o60Var != null) {
            return (ColorStateList) o60Var.f11634c;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final PorterDuff.Mode m2935c() {
        o60 o60Var = this.f3543e;
        if (o60Var != null) {
            return (PorterDuff.Mode) o60Var.f11635d;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m2936d(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListM11730g;
        View view = this.f3539a;
        Context context = view.getContext();
        int[] iArr = hk3.f6682y;
        jf4 jf4VarM6474i = jf4.m6474i(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        View view2 = this.f3539a;
        cs4.m2775h(view2, view2.getContext(), iArr, attributeSet, (TypedArray) jf4VarM6474i.f8404c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.f3541c = typedArray.getResourceId(0, -1);
                C0471bb c0471bb = this.f3540b;
                Context context2 = view.getContext();
                int i2 = this.f3541c;
                synchronized (c0471bb) {
                    colorStateListM11730g = c0471bb.f1417a.m11730g(context2, i2);
                }
                if (colorStateListM11730g != null) {
                    m2939g(colorStateListM11730g);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(jf4VarM6474i.m6478e(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(oo0.m8553b(typedArray.getInt(2, -1), null));
            }
            jf4VarM6474i.m6483k();
        } catch (Throwable th) {
            jf4VarM6474i.m6483k();
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2937e() {
        this.f3541c = -1;
        m2939g(null);
        m2933a();
    }

    /* JADX INFO: renamed from: f */
    public final void m2938f(int i) {
        ColorStateList colorStateListM11730g;
        this.f3541c = i;
        C0471bb c0471bb = this.f3540b;
        if (c0471bb != null) {
            Context context = this.f3539a.getContext();
            synchronized (c0471bb) {
                colorStateListM11730g = c0471bb.f1417a.m11730g(context, i);
            }
        } else {
            colorStateListM11730g = null;
        }
        m2939g(colorStateListM11730g);
        m2933a();
    }

    /* JADX INFO: renamed from: g */
    public final void m2939g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f3542d == null) {
                this.f3542d = new o60();
            }
            o60 o60Var = this.f3542d;
            o60Var.f11634c = colorStateList;
            o60Var.f11633b = true;
        } else {
            this.f3542d = null;
        }
        m2933a();
    }

    /* JADX INFO: renamed from: h */
    public final void m2940h(ColorStateList colorStateList) {
        if (this.f3543e == null) {
            this.f3543e = new o60();
        }
        o60 o60Var = this.f3543e;
        o60Var.f11634c = colorStateList;
        o60Var.f11633b = true;
        m2933a();
    }

    /* JADX INFO: renamed from: i */
    public final void m2941i(PorterDuff.Mode mode) {
        if (this.f3543e == null) {
            this.f3543e = new o60();
        }
        o60 o60Var = this.f3543e;
        o60Var.f11635d = mode;
        o60Var.f11632a = true;
        m2933a();
    }
}
