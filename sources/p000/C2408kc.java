package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: kc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2408kc extends TextView {

    /* JADX INFO: renamed from: a */
    public final C1307da f9087a;

    /* JADX INFO: renamed from: b */
    public final C1475gc f9088b;

    /* JADX INFO: renamed from: c */
    public final bm0 f9089c;

    /* JADX INFO: renamed from: d */
    public C1382eb f9090d;

    /* JADX INFO: renamed from: e */
    public boolean f9091e;

    /* JADX INFO: renamed from: f */
    public kl5 f9092f;

    /* JADX INFO: renamed from: v */
    public Future f9093v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2408kc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        hf4.m4509a(context);
        this.f9091e = false;
        this.f9092f = null;
        zc4.m11955a(this, getContext());
        C1307da c1307da = new C1307da(this);
        this.f9087a = c1307da;
        c1307da.m2936d(attributeSet, i);
        C1475gc c1475gc = new C1475gc(this);
        this.f9088b = c1475gc;
        c1475gc.m4132f(attributeSet, i);
        c1475gc.m4129b();
        bm0 bm0Var = new bm0(3, false);
        bm0Var.f1636b = this;
        this.f9089c = bm0Var;
        getEmojiTextViewHelper().m3347a(attributeSet, i);
    }

    private C1382eb getEmojiTextViewHelper() {
        if (this.f9090d == null) {
            this.f9090d = new C1382eb(this);
        }
        return this.f9090d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f9087a;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (dt4.f3903c) {
            return super.getAutoSizeMaxTextSize();
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            return Math.round(c1475gc.f5769i.f13320e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (dt4.f3903c) {
            return super.getAutoSizeMinTextSize();
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            return Math.round(c1475gc.f5769i.f13319d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (dt4.f3903c) {
            return super.getAutoSizeStepGranularity();
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            return Math.round(c1475gc.f5769i.f13318c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (dt4.f3903c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1475gc c1475gc = this.f9088b;
        return c1475gc != null ? c1475gc.f5769i.f13321f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (dt4.f3903c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            return c1475gc.f5769i.f13316a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i15.m4791w(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC1517hc getSuperCaller() {
        if (this.f9092f == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.f9092f = new C2360jc(this);
            } else if (i >= 28) {
                this.f9092f = new C1565ic(this);
            } else if (i >= 26) {
                this.f9092f = new kl5(this, 4);
            }
        }
        return this.f9092f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f9087a;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f9087a;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f9088b.m4130d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f9088b.m4131e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f9093v;
        if (future != null) {
            try {
                this.f9093v = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                i15.m4782n(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        bm0 bm0Var;
        if (Build.VERSION.SDK_INT >= 28 || (bm0Var = this.f9089c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) bm0Var.f1637c;
        return textClassifier == null ? AbstractC0018ac.m316a((TextView) bm0Var.f1636b) : textClassifier;
    }

    public he3 getTextMetricsParamsCompat() {
        return i15.m4782n(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f9088b.getClass();
        C1475gc.m4127h(editorInfo, inputConnectionOnCreateInputConnection, this);
        rl5.m9599s(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C1475gc c1475gc = this.f9088b;
        if (c1475gc == null || dt4.f3903c) {
            return;
        }
        c1475gc.f5769i.m8820a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.f9093v;
        if (future != null) {
            try {
                this.f9093v = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                i15.m4782n(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            C2651pc c2651pc = c1475gc.f5769i;
            if (dt4.f3903c || !c2651pc.m8822f()) {
                return;
            }
            c2651pc.m8820a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m3348b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (dt4.f3903c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4134i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (dt4.f3903c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4135j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (dt4.f3903c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4136k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f9087a;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f9087a;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? vx5.m10766e(context, i) : null, i2 != 0 ? vx5.m10766e(context, i2) : null, i3 != 0 ? vx5.m10766e(context, i3) : null, i4 != 0 ? vx5.m10766e(context, i4) : null);
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? vx5.m10766e(context, i) : null, i2 != 0 ? vx5.m10766e(context, i2) : null, i3 != 0 ? vx5.m10766e(context, i3) : null, i4 != 0 ? vx5.m10766e(context, i4) : null);
        C1475gc c1475gc = this.f9088b;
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

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((pd6) getEmojiTextViewHelper().f4211b.f9110b).mo2766v(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo4475s(i);
        } else {
            i15.m4785q(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo4473i(i);
        } else {
            i15.m4786r(this, i);
        }
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().mo4474m(i, f);
        } else if (i2 >= 34) {
            AbstractC3025y2.m11465h(this, i, f);
        } else {
            i15.m4787s(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(ie3 ie3Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        i15.m4782n(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f9087a;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f9087a;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1475gc c1475gc = this.f9088b;
        c1475gc.m4137l(colorStateList);
        c1475gc.m4129b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1475gc c1475gc = this.f9088b;
        c1475gc.m4138m(mode);
        c1475gc.m4129b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4133g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        bm0 bm0Var;
        if (Build.VERSION.SDK_INT >= 28 || (bm0Var = this.f9089c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            bm0Var.f1637c = textClassifier;
        }
    }

    public void setTextFuture(Future<ie3> future) {
        this.f9093v = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(he3 he3Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = he3Var.f6573b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(he3Var.f6572a);
        setBreakStrategy(he3Var.f6574c);
        setHyphenationFrequency(he3Var.f6575d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = dt4.f3903c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            C2651pc c2651pc = c1475gc.f5769i;
            if (z || c2651pc.m8822f()) {
                return;
            }
            c2651pc.m8823g(i, f);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (this.f9091e) {
            return;
        }
        if (typeface == null || i <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            u30 u30Var = nm4.f11270a;
            if (context == null) {
                C0522cg.m1952l("Context cannot be null");
                return;
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        this.f9091e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.f9091e = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        i15.m4787s(this, i);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f9088b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    public C2408kc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
