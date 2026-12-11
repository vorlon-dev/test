package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: ib */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1563ib extends MultiAutoCompleteTextView {

    /* JADX INFO: renamed from: d */
    public static final int[] f7102d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a */
    public final C1307da f7103a;

    /* JADX INFO: renamed from: b */
    public final C1475gc f7104b;

    /* JADX INFO: renamed from: c */
    public final wx4 f7105c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1563ib(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C1261R.attr.autoCompleteTextViewStyle);
        hf4.m4509a(context);
        zc4.m11955a(this, getContext());
        jf4 jf4VarM6474i = jf4.m6474i(getContext(), attributeSet, f7102d, C1261R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) jf4VarM6474i.f8404c).hasValue(0)) {
            setDropDownBackgroundDrawable(jf4VarM6474i.m6479f(0));
        }
        jf4VarM6474i.m6483k();
        C1307da c1307da = new C1307da(this);
        this.f7103a = c1307da;
        c1307da.m2936d(attributeSet, C1261R.attr.autoCompleteTextViewStyle);
        C1475gc c1475gc = new C1475gc(this);
        this.f7104b = c1475gc;
        c1475gc.m4132f(attributeSet, C1261R.attr.autoCompleteTextViewStyle);
        c1475gc.m4129b();
        wx4 wx4Var = new wx4(this);
        this.f7105c = wx4Var;
        wx4Var.m11133x(attributeSet, C1261R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListenerM11131v = wx4Var.m11131v(keyListener);
        if (keyListenerM11131v == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM11131v);
        setRawInputType(inputType);
        setFocusable(zIsFocusable);
        setClickable(zIsClickable);
        setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f7103a;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1475gc c1475gc = this.f7104b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f7103a;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f7103a;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7104b.m4130d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7104b.m4131e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        rl5.m9599s(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.f7105c.m11134y(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f7103a;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f7103a;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f7104b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f7104b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(vx5.m10766e(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f7105c.m11135z(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f7105c.m11131v(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f7103a;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f7103a;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1475gc c1475gc = this.f7104b;
        c1475gc.m4137l(colorStateList);
        c1475gc.m4129b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1475gc c1475gc = this.f7104b;
        c1475gc.m4138m(mode);
        c1475gc.m4129b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1475gc c1475gc = this.f7104b;
        if (c1475gc != null) {
            c1475gc.m4133g(context, i);
        }
    }
}
