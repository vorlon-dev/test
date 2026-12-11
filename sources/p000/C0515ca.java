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
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: renamed from: ca */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C0515ca extends AutoCompleteTextView {

    /* JADX INFO: renamed from: d */
    public static final int[] f2133d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a */
    public final C1307da f2134a;

    /* JADX INFO: renamed from: b */
    public final C1475gc f2135b;

    /* JADX INFO: renamed from: c */
    public final wx4 f2136c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0515ca(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        hf4.m4509a(context);
        zc4.m11955a(this, getContext());
        jf4 jf4VarM6474i = jf4.m6474i(getContext(), attributeSet, f2133d, i);
        if (((TypedArray) jf4VarM6474i.f8404c).hasValue(0)) {
            setDropDownBackgroundDrawable(jf4VarM6474i.m6479f(0));
        }
        jf4VarM6474i.m6483k();
        C1307da c1307da = new C1307da(this);
        this.f2134a = c1307da;
        c1307da.m2936d(attributeSet, i);
        C1475gc c1475gc = new C1475gc(this);
        this.f2135b = c1475gc;
        c1475gc.m4132f(attributeSet, i);
        c1475gc.m4129b();
        wx4 wx4Var = new wx4(this);
        this.f2136c = wx4Var;
        wx4Var.m11133x(attributeSet, i);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerM11131v = wx4Var.m11131v(keyListener);
        if (keyListenerM11131v == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM11131v);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f2134a;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1475gc c1475gc = this.f2135b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i15.m4791w(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f2134a;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f2134a;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2135b.m4130d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2135b.m4131e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        rl5.m9599s(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.f2136c.m11134y(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f2134a;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f2134a;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f2135b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f2135b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(i15.m4793y(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(vx5.m10766e(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f2136c.m11135z(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f2136c.m11131v(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f2134a;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f2134a;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1475gc c1475gc = this.f2135b;
        c1475gc.m4137l(colorStateList);
        c1475gc.m4129b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1475gc c1475gc = this.f2135b;
        c1475gc.m4138m(mode);
        c1475gc.m4129b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1475gc c1475gc = this.f2135b;
        if (c1475gc != null) {
            c1475gc.m4133g(context, i);
        }
    }
}
