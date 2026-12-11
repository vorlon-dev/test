package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ai2 extends C1473ga {

    /* JADX INFO: renamed from: N */
    public static final int[] f343N = {C1261R.attr.state_indeterminate};

    /* JADX INFO: renamed from: O */
    public static final int[] f344O = {C1261R.attr.state_error};

    /* JADX INFO: renamed from: P */
    public static final int[][] f345P = {new int[]{R.attr.state_enabled, C1261R.attr.state_error}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: Q */
    public static final int f346Q = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* JADX INFO: renamed from: A */
    public Drawable f347A;

    /* JADX INFO: renamed from: B */
    public Drawable f348B;

    /* JADX INFO: renamed from: C */
    public boolean f349C;

    /* JADX INFO: renamed from: D */
    public ColorStateList f350D;

    /* JADX INFO: renamed from: E */
    public ColorStateList f351E;

    /* JADX INFO: renamed from: F */
    public PorterDuff.Mode f352F;

    /* JADX INFO: renamed from: G */
    public int f353G;

    /* JADX INFO: renamed from: H */
    public int[] f354H;

    /* JADX INFO: renamed from: I */
    public boolean f355I;

    /* JADX INFO: renamed from: J */
    public CharSequence f356J;

    /* JADX INFO: renamed from: K */
    public CompoundButton.OnCheckedChangeListener f357K;

    /* JADX INFO: renamed from: L */
    public final C1380e9 f358L;

    /* JADX INFO: renamed from: M */
    public final yh2 f359M;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f360e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet f361f;

    /* JADX INFO: renamed from: v */
    public ColorStateList f362v;

    /* JADX INFO: renamed from: w */
    public boolean f363w;

    /* JADX INFO: renamed from: x */
    public boolean f364x;

    /* JADX INFO: renamed from: y */
    public boolean f365y;

    /* JADX INFO: renamed from: z */
    public CharSequence f366z;

    public ai2(Context context, AttributeSet attributeSet) {
        int resourceId;
        ColorStateList colorStateListM10764c;
        int resourceId2;
        ColorStateList colorStateListM10764c2;
        int resourceId3;
        super(jd1.m6425d0(context, attributeSet, C1261R.attr.checkboxStyle, C1261R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet);
        this.f360e = new LinkedHashSet();
        this.f361f = new LinkedHashSet();
        Context context2 = getContext();
        C1380e9 c1380e9 = new C1380e9(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = bp3.f1658a;
        Drawable drawable = resources.getDrawable(C1261R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        c1380e9.f15646a = drawable;
        drawable.setCallback(c1380e9.f4157f);
        new C1305d9(c1380e9.f15646a.getConstantState());
        this.f358L = c1380e9;
        this.f359M = new yh2(this);
        Context context3 = getContext();
        this.f347A = getButtonDrawable();
        this.f350D = getSuperButtonTintList();
        setSupportButtonTintList(null);
        u30.m10288l(context3, attributeSet, C1261R.attr.checkboxStyle, C1261R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        int[] iArr = gk3.f5966f;
        u30.m10290m(context3, attributeSet, iArr, C1261R.attr.checkboxStyle, C1261R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, C1261R.attr.checkboxStyle, C1261R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        this.f348B = (!typedArrayObtainStyledAttributes.hasValue(2) || (resourceId3 = typedArrayObtainStyledAttributes.getResourceId(2, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(2) : vx5.m10766e(context3, resourceId3);
        if (this.f347A != null && yk3.m11652o(context3, C1261R.attr.isMaterial3Theme, false)) {
            int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId4 == f346Q && resourceId5 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f347A = vx5.m10766e(context3, C1261R.drawable.mtrl_checkbox_button);
                this.f349C = true;
                if (this.f348B == null) {
                    this.f348B = vx5.m10766e(context3, C1261R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f351E = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateListM10764c2 = vx5.m10764c(context3, resourceId2)) == null) ? (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateListM10764c = vx5.m10764c(context3, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateListM10764c : colorStateListM10764c2;
        int i = typedArrayObtainStyledAttributes.getInt(4, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f352F = w95.m10955q(i);
        this.f363w = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.f364x = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f365y = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.f366z = typedArrayObtainStyledAttributes.getText(8);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(7, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        m384a();
    }

    private String getButtonStateDescription() {
        int i = this.f353G;
        if (i == 1) {
            return getResources().getString(C1261R.string.mtrl_checkbox_state_description_checked);
        }
        return i == 0 ? getResources().getString(C1261R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(C1261R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f362v == null) {
            int iM10185m = tx3.m10185m(this, C1261R.attr.colorControlActivated);
            int iM10185m2 = tx3.m10185m(this, C1261R.attr.colorError);
            int iM10185m3 = tx3.m10185m(this, C1261R.attr.colorSurface);
            int iM10185m4 = tx3.m10185m(this, C1261R.attr.colorOnSurface);
            this.f362v = new ColorStateList(f345P, new int[]{tx3.m10189q(iM10185m3, iM10185m2, 1.0f), tx3.m10189q(iM10185m3, iM10185m, 1.0f), tx3.m10189q(iM10185m3, iM10185m4, 0.54f), tx3.m10189q(iM10185m3, iM10185m4, 0.38f), tx3.m10189q(iM10185m3, iM10185m4, 0.38f)});
        }
        return this.f362v;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f350D;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* JADX INFO: renamed from: a */
    public final void m384a() {
        int intrinsicHeight;
        int intrinsicWidth;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C3073z4 c3073z4;
        Drawable drawableMutate = this.f347A;
        ColorStateList colorStateList3 = this.f350D;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (buttonTintMode != null) {
                drawableMutate.setTintMode(buttonTintMode);
            }
        }
        this.f347A = drawableMutate;
        Drawable drawableMutate2 = this.f348B;
        ColorStateList colorStateList4 = this.f351E;
        PorterDuff.Mode mode = this.f352F;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
        }
        this.f348B = drawableMutate2;
        if (this.f349C) {
            C1380e9 c1380e9 = this.f358L;
            if (c1380e9 != null) {
                C0513c9 c0513c9 = c1380e9.f4153b;
                Drawable drawable = c1380e9.f15646a;
                yh2 yh2Var = this.f359M;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (yh2Var.f19676a == null) {
                        yh2Var.f19676a = new C0015a9(yh2Var);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(yh2Var.f19676a);
                }
                ArrayList arrayList = c1380e9.f4156e;
                if (arrayList != null && yh2Var != null) {
                    arrayList.remove(yh2Var);
                    if (c1380e9.f4156e.size() == 0 && (c3073z4 = c1380e9.f4155d) != null) {
                        c0513c9.f2119b.removeListener(c3073z4);
                        c1380e9.f4155d = null;
                    }
                }
                Drawable drawable2 = c1380e9.f15646a;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (yh2Var.f19676a == null) {
                        yh2Var.f19676a = new C0015a9(yh2Var);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(yh2Var.f19676a);
                } else if (yh2Var != null) {
                    if (c1380e9.f4156e == null) {
                        c1380e9.f4156e = new ArrayList();
                    }
                    if (!c1380e9.f4156e.contains(yh2Var)) {
                        c1380e9.f4156e.add(yh2Var);
                        if (c1380e9.f4155d == null) {
                            c1380e9.f4155d = new C3073z4(c1380e9, 1);
                        }
                        c0513c9.f2119b.addListener(c1380e9.f4155d);
                    }
                }
            }
            Drawable drawable3 = this.f347A;
            if ((drawable3 instanceof AnimatedStateListDrawable) && c1380e9 != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(C1261R.id.checked, C1261R.id.unchecked, c1380e9, false);
                ((AnimatedStateListDrawable) this.f347A).addTransition(C1261R.id.indeterminate, C1261R.id.unchecked, c1380e9, false);
            }
        }
        Drawable drawable4 = this.f347A;
        if (drawable4 != null && (colorStateList2 = this.f350D) != null) {
            drawable4.setTintList(colorStateList2);
        }
        Drawable drawable5 = this.f348B;
        if (drawable5 != null && (colorStateList = this.f351E) != null) {
            drawable5.setTintList(colorStateList);
        }
        Drawable drawable6 = this.f347A;
        Drawable drawable7 = this.f348B;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            if (drawable7.getIntrinsicWidth() == -1 || drawable7.getIntrinsicHeight() == -1) {
                int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                intrinsicHeight = drawable6.getIntrinsicHeight();
                intrinsicWidth = intrinsicWidth2;
            } else if (drawable7.getIntrinsicWidth() > drawable6.getIntrinsicWidth() || drawable7.getIntrinsicHeight() > drawable6.getIntrinsicHeight()) {
                float intrinsicWidth3 = drawable7.getIntrinsicWidth() / drawable7.getIntrinsicHeight();
                if (intrinsicWidth3 >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    intrinsicWidth = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth / intrinsicWidth3);
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (intrinsicWidth3 * intrinsicHeight);
                }
            } else {
                intrinsicWidth = drawable7.getIntrinsicWidth();
                intrinsicHeight = drawable7.getIntrinsicHeight();
            }
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f347A;
    }

    public Drawable getButtonIconDrawable() {
        return this.f348B;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f351E;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f352F;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f350D;
    }

    public int getCheckedState() {
        return this.f353G;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f366z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f353G == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f363w && this.f350D == null && this.f351E == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f343N);
        }
        if (this.f365y) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f344O);
        }
        for (int i2 = 0; i2 < iArrOnCreateDrawableState.length; i2++) {
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
            }
            this.f354H = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.f354H = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f364x || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        WeakHashMap weakHashMap = cs4.f3237a;
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (getLayoutDirection() == 1 ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f365y) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f366z));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof zh2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        zh2 zh2Var = (zh2) parcelable;
        super.onRestoreInstanceState(zh2Var.getSuperState());
        setCheckedState(zh2Var.f20526a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        zh2 zh2Var = new zh2(super.onSaveInstanceState());
        zh2Var.f20526a = getCheckedState();
        return zh2Var;
    }

    @Override // p000.C1473ga, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(vx5.m10766e(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f348B = drawable;
        m384a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(vx5.m10766e(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f351E == colorStateList) {
            return;
        }
        this.f351E = colorStateList;
        m384a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f352F == mode) {
            return;
        }
        this.f352F = mode;
        m384a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f350D == colorStateList) {
            return;
        }
        this.f350D = colorStateList;
        m384a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m384a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.f364x = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        AutofillManager autofillManagerM11302h;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f353G != i) {
            this.f353G = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && this.f356J == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f355I) {
                return;
            }
            this.f355I = true;
            LinkedHashSet linkedHashSet = this.f361f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    xh2.m11303i();
                    return;
                }
            }
            if (this.f353G != 2 && (onCheckedChangeListener = this.f357K) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i2 >= 26 && (autofillManagerM11302h = xh2.m11302h(getContext().getSystemService(qg1.m9195c()))) != null) {
                autofillManagerM11302h.notifyValueChanged(this);
            }
            this.f355I = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f366z = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.f365y == z) {
            return;
        }
        this.f365y = z;
        refreshDrawableState();
        Iterator it = this.f360e.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            xh2.m11303i();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f357K = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f356J = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f363w = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // p000.C1473ga, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f347A = drawable;
        this.f349C = false;
        m384a();
    }
}
