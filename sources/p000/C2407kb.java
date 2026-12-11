package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: kb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2407kb extends RadioButton implements kf4 {

    /* JADX INFO: renamed from: a */
    public final C1562ia f9064a;

    /* JADX INFO: renamed from: b */
    public final C1307da f9065b;

    /* JADX INFO: renamed from: c */
    public final C1475gc f9066c;

    /* JADX INFO: renamed from: d */
    public C1382eb f9067d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2407kb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C1261R.attr.radioButtonStyle);
        hf4.m4509a(context);
        zc4.m11955a(this, getContext());
        C1562ia c1562ia = new C1562ia(this);
        this.f9064a = c1562ia;
        c1562ia.m4886c(attributeSet, C1261R.attr.radioButtonStyle);
        C1307da c1307da = new C1307da(this);
        this.f9065b = c1307da;
        c1307da.m2936d(attributeSet, C1261R.attr.radioButtonStyle);
        C1475gc c1475gc = new C1475gc(this);
        this.f9066c = c1475gc;
        c1475gc.m4132f(attributeSet, C1261R.attr.radioButtonStyle);
        getEmojiTextViewHelper().m3347a(attributeSet, C1261R.attr.radioButtonStyle);
    }

    private C1382eb getEmojiTextViewHelper() {
        if (this.f9067d == null) {
            this.f9067d = new C1382eb(this);
        }
        return this.f9067d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f9065b;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1475gc c1475gc = this.f9066c;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f9065b;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f9065b;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    @Override // p000.kf4
    public ColorStateList getSupportButtonTintList() {
        C1562ia c1562ia = this.f9064a;
        if (c1562ia != null) {
            return c1562ia.f7089a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C1562ia c1562ia = this.f9064a;
        if (c1562ia != null) {
            return c1562ia.f7090b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f9066c.m4130d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f9066c.m4131e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m3348b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f9065b;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f9065b;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C1562ia c1562ia = this.f9064a;
        if (c1562ia != null) {
            if (c1562ia.f7093e) {
                c1562ia.f7093e = false;
            } else {
                c1562ia.f7093e = true;
                c1562ia.m4884a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f9066c;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f9066c;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m3349c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((pd6) getEmojiTextViewHelper().f4211b.f9110b).mo2766v(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f9065b;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f9065b;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    @Override // p000.kf4
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C1562ia c1562ia = this.f9064a;
        if (c1562ia != null) {
            c1562ia.f7089a = colorStateList;
            c1562ia.f7091c = true;
            c1562ia.m4884a();
        }
    }

    @Override // p000.kf4
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C1562ia c1562ia = this.f9064a;
        if (c1562ia != null) {
            c1562ia.f7090b = mode;
            c1562ia.f7092d = true;
            c1562ia.m4884a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1475gc c1475gc = this.f9066c;
        c1475gc.m4137l(colorStateList);
        c1475gc.m4129b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1475gc c1475gc = this.f9066c;
        c1475gc.m4138m(mode);
        c1475gc.m4129b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(vx5.m10766e(getContext(), i));
    }
}
