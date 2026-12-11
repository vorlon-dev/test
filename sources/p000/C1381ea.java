package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: renamed from: ea */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C1381ea extends Button {

    /* JADX INFO: renamed from: a */
    public final C1307da f4173a;

    /* JADX INFO: renamed from: b */
    public final C1475gc f4174b;

    /* JADX INFO: renamed from: c */
    public C1382eb f4175c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1381ea(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        hf4.m4509a(context);
        zc4.m11955a(this, getContext());
        C1307da c1307da = new C1307da(this);
        this.f4173a = c1307da;
        c1307da.m2936d(attributeSet, i);
        C1475gc c1475gc = new C1475gc(this);
        this.f4174b = c1475gc;
        c1475gc.m4132f(attributeSet, i);
        c1475gc.m4129b();
        getEmojiTextViewHelper().m3347a(attributeSet, i);
    }

    private C1382eb getEmojiTextViewHelper() {
        if (this.f4175c == null) {
            this.f4175c = new C1382eb(this);
        }
        return this.f4175c;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f4173a;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1475gc c1475gc = this.f4174b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (dt4.f3903c) {
            return super.getAutoSizeMaxTextSize();
        }
        C1475gc c1475gc = this.f4174b;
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
        C1475gc c1475gc = this.f4174b;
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
        C1475gc c1475gc = this.f4174b;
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
        C1475gc c1475gc = this.f4174b;
        return c1475gc != null ? c1475gc.f5769i.f13321f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (dt4.f3903c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1475gc c1475gc = this.f4174b;
        if (c1475gc != null) {
            return c1475gc.f5769i.f13316a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i15.m4791w(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f4173a;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f4173a;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f4174b.m4130d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f4174b.m4131e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C1475gc c1475gc = this.f4174b;
        if (c1475gc == null || dt4.f3903c) {
            return;
        }
        c1475gc.f5769i.m8820a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C1475gc c1475gc = this.f4174b;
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
        C1475gc c1475gc = this.f4174b;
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
        C1475gc c1475gc = this.f4174b;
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
        C1475gc c1475gc = this.f4174b;
        if (c1475gc != null) {
            c1475gc.m4136k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f4173a;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f4173a;
        if (c1307da != null) {
            c1307da.m2938f(i);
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

    public void setSupportAllCaps(boolean z) {
        C1475gc c1475gc = this.f4174b;
        if (c1475gc != null) {
            c1475gc.f5761a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f4173a;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f4173a;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1475gc c1475gc = this.f4174b;
        c1475gc.m4137l(colorStateList);
        c1475gc.m4129b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1475gc c1475gc = this.f4174b;
        c1475gc.m4138m(mode);
        c1475gc.m4129b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1475gc c1475gc = this.f4174b;
        if (c1475gc != null) {
            c1475gc.m4133g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = dt4.f3903c;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        C1475gc c1475gc = this.f4174b;
        if (c1475gc != null) {
            C2651pc c2651pc = c1475gc.f5769i;
            if (z || c2651pc.m8822f()) {
                return;
            }
            c2651pc.m8823g(i, f);
        }
    }
}
