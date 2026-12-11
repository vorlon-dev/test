package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: renamed from: qc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2697qc extends ToggleButton {

    /* JADX INFO: renamed from: a */
    public final C1307da f14065a;

    /* JADX INFO: renamed from: b */
    public final C1475gc f14066b;

    /* JADX INFO: renamed from: c */
    public C1382eb f14067c;

    public C2697qc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        zc4.m11955a(this, getContext());
        C1307da c1307da = new C1307da(this);
        this.f14065a = c1307da;
        c1307da.m2936d(attributeSet, R.attr.buttonStyleToggle);
        C1475gc c1475gc = new C1475gc(this);
        this.f14066b = c1475gc;
        c1475gc.m4132f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().m3347a(attributeSet, R.attr.buttonStyleToggle);
    }

    private C1382eb getEmojiTextViewHelper() {
        if (this.f14067c == null) {
            this.f14067c = new C1382eb(this);
        }
        return this.f14067c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f14065a;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1475gc c1475gc = this.f14066b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f14065a;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f14065a;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f14066b.m4130d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f14066b.m4131e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m3348b(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f14065a;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f14065a;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f14066b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f14066b;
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
        C1307da c1307da = this.f14065a;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f14065a;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1475gc c1475gc = this.f14066b;
        c1475gc.m4137l(colorStateList);
        c1475gc.m4129b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1475gc c1475gc = this.f14066b;
        c1475gc.m4138m(mode);
        c1475gc.m4129b();
    }
}
