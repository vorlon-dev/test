package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: ha */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1515ha extends CheckedTextView {

    /* JADX INFO: renamed from: a */
    public final C1562ia f6462a;

    /* JADX INFO: renamed from: b */
    public final C1307da f6463b;

    /* JADX INFO: renamed from: c */
    public final C1475gc f6464c;

    /* JADX INFO: renamed from: d */
    public C1382eb f6465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1515ha(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, C1261R.attr.checkedTextViewStyle);
        hf4.m4509a(context);
        zc4.m11955a(this, getContext());
        C1475gc c1475gc = new C1475gc(this);
        this.f6464c = c1475gc;
        c1475gc.m4132f(attributeSet, C1261R.attr.checkedTextViewStyle);
        c1475gc.m4129b();
        C1307da c1307da = new C1307da(this);
        this.f6463b = c1307da;
        c1307da.m2936d(attributeSet, C1261R.attr.checkedTextViewStyle);
        this.f6462a = new C1562ia(this);
        Context context2 = getContext();
        int[] iArr = hk3.f6669l;
        jf4 jf4VarM6474i = jf4.m6474i(context2, attributeSet, iArr, C1261R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        cs4.m2775h(this, getContext(), iArr, attributeSet, (TypedArray) jf4VarM6474i.f8404c, C1261R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(vx5.m10766e(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(vx5.m10766e(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(vx5.m10766e(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(jf4VarM6474i.m6478e(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(oo0.m8553b(typedArray.getInt(3, -1), null));
            }
            jf4VarM6474i.m6483k();
            getEmojiTextViewHelper().m3347a(attributeSet, C1261R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            jf4VarM6474i.m6483k();
            throw th;
        }
    }

    private C1382eb getEmojiTextViewHelper() {
        if (this.f6465d == null) {
            this.f6465d = new C1382eb(this);
        }
        return this.f6465d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1475gc c1475gc = this.f6464c;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
        C1307da c1307da = this.f6463b;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1562ia c1562ia = this.f6462a;
        if (c1562ia != null) {
            c1562ia.m4885b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i15.m4791w(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f6463b;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f6463b;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C1562ia c1562ia = this.f6462a;
        if (c1562ia != null) {
            return c1562ia.f7089a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C1562ia c1562ia = this.f6462a;
        if (c1562ia != null) {
            return c1562ia.f7090b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6464c.m4130d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6464c.m4131e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        rl5.m9599s(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m3348b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f6463b;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f6463b;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C1562ia c1562ia = this.f6462a;
        if (c1562ia != null) {
            if (c1562ia.f7093e) {
                c1562ia.f7093e = false;
            } else {
                c1562ia.f7093e = true;
                c1562ia.m4885b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f6464c;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f6464c;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(i15.m4793y(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m3349c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f6463b;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f6463b;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C1562ia c1562ia = this.f6462a;
        if (c1562ia != null) {
            c1562ia.f7089a = colorStateList;
            c1562ia.f7091c = true;
            c1562ia.m4885b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C1562ia c1562ia = this.f6462a;
        if (c1562ia != null) {
            c1562ia.f7090b = mode;
            c1562ia.f7092d = true;
            c1562ia.m4885b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1475gc c1475gc = this.f6464c;
        c1475gc.m4137l(colorStateList);
        c1475gc.m4129b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1475gc c1475gc = this.f6464c;
        c1475gc.m4138m(mode);
        c1475gc.m4129b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1475gc c1475gc = this.f6464c;
        if (c1475gc != null) {
            c1475gc.m4133g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(vx5.m10766e(getContext(), i));
    }
}
