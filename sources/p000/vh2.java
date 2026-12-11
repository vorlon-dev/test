package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.zen.music.zenmusic.C1261R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class vh2 extends C1381ea implements Checkable, x04 {

    /* JADX INFO: renamed from: E */
    public static final int[] f17693E = {R.attr.state_checkable};

    /* JADX INFO: renamed from: F */
    public static final int[] f17694F = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    public int f17695A;

    /* JADX INFO: renamed from: B */
    public boolean f17696B;

    /* JADX INFO: renamed from: C */
    public boolean f17697C;

    /* JADX INFO: renamed from: D */
    public int f17698D;

    /* JADX INFO: renamed from: d */
    public final wh2 f17699d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet f17700e;

    /* JADX INFO: renamed from: f */
    public PorterDuff.Mode f17701f;

    /* JADX INFO: renamed from: v */
    public ColorStateList f17702v;

    /* JADX INFO: renamed from: w */
    public Drawable f17703w;

    /* JADX INFO: renamed from: x */
    public int f17704x;

    /* JADX INFO: renamed from: y */
    public int f17705y;

    /* JADX INFO: renamed from: z */
    public int f17706z;

    public vh2(Context context, AttributeSet attributeSet) {
        int resourceId;
        Drawable drawableM10766e;
        super(jd1.m6425d0(context, attributeSet, C1261R.attr.materialButtonStyle, C1261R.style.Widget_MaterialComponents_Button), attributeSet, C1261R.attr.materialButtonStyle);
        this.f17700e = new LinkedHashSet();
        this.f17696B = false;
        this.f17697C = false;
        Context context2 = getContext();
        u30.m10288l(context2, attributeSet, C1261R.attr.materialButtonStyle, C1261R.style.Widget_MaterialComponents_Button);
        int[] iArr = gk3.f5965e;
        u30.m10290m(context2, attributeSet, iArr, C1261R.attr.materialButtonStyle, C1261R.style.Widget_MaterialComponents_Button, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, C1261R.attr.materialButtonStyle, C1261R.style.Widget_MaterialComponents_Button);
        this.f17695A = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        int i = typedArrayObtainStyledAttributes.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f17701f = w95.m10955q(i);
        this.f17702v = im4.m4993l(getContext(), typedArrayObtainStyledAttributes, 14);
        this.f17703w = (!typedArrayObtainStyledAttributes.hasValue(10) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(10, 0)) == 0 || (drawableM10766e = vx5.m10766e(getContext(), resourceId)) == null) ? typedArrayObtainStyledAttributes.getDrawable(10) : drawableM10766e;
        this.f17698D = typedArrayObtainStyledAttributes.getInteger(11, 1);
        this.f17704x = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        wh2 wh2Var = new wh2(this, m04.m7357a(context2, attributeSet, C1261R.attr.materialButtonStyle, C1261R.style.Widget_MaterialComponents_Button).m7018a());
        this.f17699d = wh2Var;
        wh2Var.f18334c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        wh2Var.f18335d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        wh2Var.f18336e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        wh2Var.f18337f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1);
            wh2Var.f18338g = dimensionPixelSize;
            float f = dimensionPixelSize;
            l04 l04VarM7360d = wh2Var.f18333b.m7360d();
            l04VarM7360d.f9576e = new C2139j(f);
            l04VarM7360d.f9577f = new C2139j(f);
            l04VarM7360d.f9578g = new C2139j(f);
            l04VarM7360d.f9579h = new C2139j(f);
            wh2Var.m11018c(l04VarM7360d.m7018a());
            wh2Var.f18347p = true;
        }
        wh2Var.f18339h = typedArrayObtainStyledAttributes.getDimensionPixelSize(20, 0);
        wh2Var.f18340i = w95.m10955q(typedArrayObtainStyledAttributes.getInt(7, -1));
        wh2Var.f18341j = im4.m4993l(getContext(), typedArrayObtainStyledAttributes, 6);
        wh2Var.f18342k = im4.m4993l(getContext(), typedArrayObtainStyledAttributes, 19);
        wh2Var.f18343l = im4.m4993l(getContext(), typedArrayObtainStyledAttributes, 16);
        wh2Var.f18348q = typedArrayObtainStyledAttributes.getBoolean(5, false);
        wh2Var.f18351t = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        wh2Var.f18349r = typedArrayObtainStyledAttributes.getBoolean(21, true);
        WeakHashMap weakHashMap = cs4.f3237a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            wh2Var.f18346o = true;
            setSupportBackgroundTintList(wh2Var.f18341j);
            setSupportBackgroundTintMode(wh2Var.f18340i);
        } else {
            wh2Var.m11020e();
        }
        setPaddingRelative(paddingStart + wh2Var.f18334c, paddingTop + wh2Var.f18336e, paddingEnd + wh2Var.f18335d, paddingBottom + wh2Var.f18337f);
        typedArrayObtainStyledAttributes.recycle();
        setCompoundDrawablePadding(this.f17695A);
        m10683c(this.f17703w != null);
    }

    private String getA11yClassName() {
        wh2 wh2Var = this.f17699d;
        return ((wh2Var == null || !wh2Var.f18348q) ? Button.class : CompoundButton.class).getName();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        int iMax = 0;
        for (int i = 0; i < lineCount; i++) {
            CharSequence charSequenceSubSequence = getText().subSequence(getLayout().getLineStart(i), getLayout().getLineEnd(i));
            TextPaint paint = getPaint();
            String string = charSequenceSubSequence.toString();
            if (getTransformationMethod() != null) {
                string = getTransformationMethod().getTransformation(string, this).toString();
            }
            iMax = Math.max(iMax, Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth()));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10681a() {
        wh2 wh2Var = this.f17699d;
        return (wh2Var == null || wh2Var.f18346o) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final void m10682b() {
        int i = this.f17698D;
        if (i == 1 || i == 2) {
            setCompoundDrawablesRelative(this.f17703w, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.f17703w, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.f17703w, null, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10683c(boolean z) {
        Drawable drawable = this.f17703w;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f17703w = drawableMutate;
            drawableMutate.setTintList(this.f17702v);
            PorterDuff.Mode mode = this.f17701f;
            if (mode != null) {
                this.f17703w.setTintMode(mode);
            }
            int intrinsicWidth = this.f17704x;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f17703w.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f17704x;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f17703w.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f17703w;
            int i = this.f17705y;
            int i2 = this.f17706z;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.f17703w.setVisible(true, z);
        }
        if (z) {
            m10682b();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i3 = this.f17698D;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.f17703w) || (((i3 == 3 || i3 == 4) && drawable5 != this.f17703w) || ((i3 == 16 || i3 == 32) && drawable4 != this.f17703w))) {
            m10682b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10684d(int i, int i2) {
        if (this.f17703w == null || getLayout() == null) {
            return;
        }
        int i3 = this.f17698D;
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.f17705y = 0;
                if (i3 == 16) {
                    this.f17706z = 0;
                    m10683c(false);
                    return;
                }
                int intrinsicHeight = this.f17704x;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f17703w.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f17695A) - getPaddingBottom()) / 2);
                if (this.f17706z != iMax) {
                    this.f17706z = iMax;
                    m10683c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f17706z = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.f17698D;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f17705y = 0;
            m10683c(false);
            return;
        }
        int intrinsicWidth = this.f17704x;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f17703w.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = cs4.f3237a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.f17695A) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f17698D == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.f17705y != paddingEnd) {
            this.f17705y = paddingEnd;
            m10683c(false);
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m10681a()) {
            return this.f17699d.f18338g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f17703w;
    }

    public int getIconGravity() {
        return this.f17698D;
    }

    public int getIconPadding() {
        return this.f17695A;
    }

    public int getIconSize() {
        return this.f17704x;
    }

    public ColorStateList getIconTint() {
        return this.f17702v;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f17701f;
    }

    public int getInsetBottom() {
        return this.f17699d.f18337f;
    }

    public int getInsetTop() {
        return this.f17699d.f18336e;
    }

    public ColorStateList getRippleColor() {
        if (m10681a()) {
            return this.f17699d.f18343l;
        }
        return null;
    }

    public m04 getShapeAppearanceModel() {
        if (m10681a()) {
            return this.f17699d.f18333b;
        }
        C0522cg.m1953m("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (m10681a()) {
            return this.f17699d.f18342k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m10681a()) {
            return this.f17699d.f18339h;
        }
        return 0;
    }

    @Override // p000.C1381ea
    public ColorStateList getSupportBackgroundTintList() {
        return m10681a() ? this.f17699d.f18341j : super.getSupportBackgroundTintList();
    }

    @Override // p000.C1381ea
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m10681a() ? this.f17699d.f18340i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f17696B;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m10681a()) {
            di2 di2VarM11017b = this.f17699d.m11017b(false);
            kq0 kq0Var = di2VarM11017b.f3718a.f2273b;
            if (kq0Var == null || !kq0Var.f9401a) {
                return;
            }
            float elevation = 0.0f;
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                WeakHashMap weakHashMap = cs4.f3237a;
                elevation += ((View) parent).getElevation();
            }
            ci2 ci2Var = di2VarM11017b.f3718a;
            if (ci2Var.f2283l != elevation) {
                ci2Var.f2283l = elevation;
                di2VarM11017b.m3115h();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        wh2 wh2Var = this.f17699d;
        if (wh2Var != null && wh2Var.f18348q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f17693E);
        }
        if (this.f17696B) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f17694F);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // p000.C1381ea, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f17696B);
    }

    @Override // p000.C1381ea, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        wh2 wh2Var = this.f17699d;
        accessibilityNodeInfo.setCheckable(wh2Var != null && wh2Var.f18348q);
        accessibilityNodeInfo.setChecked(this.f17696B);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // p000.C1381ea, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m10684d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof uh2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        uh2 uh2Var = (uh2) parcelable;
        super.onRestoreInstanceState(uh2Var.f6263a);
        setChecked(uh2Var.f17020c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        uh2 uh2Var = new uh2(super.onSaveInstanceState());
        uh2Var.f17020c = this.f17696B;
        return uh2Var;
    }

    @Override // p000.C1381ea, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m10684d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f17699d.f18349r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f17703w != null) {
            if (this.f17703w.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!m10681a()) {
            super.setBackgroundColor(i);
            return;
        }
        wh2 wh2Var = this.f17699d;
        if (wh2Var.m11017b(false) != null) {
            wh2Var.m11017b(false).setTint(i);
        }
    }

    @Override // p000.C1381ea, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m10681a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        wh2 wh2Var = this.f17699d;
        wh2Var.f18346o = true;
        vh2 vh2Var = wh2Var.f18332a;
        vh2Var.setSupportBackgroundTintList(wh2Var.f18341j);
        vh2Var.setSupportBackgroundTintMode(wh2Var.f18340i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // p000.C1381ea, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? vx5.m10766e(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (m10681a()) {
            this.f17699d.f18348q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        wh2 wh2Var = this.f17699d;
        if (wh2Var == null || !wh2Var.f18348q || !isEnabled() || this.f17696B == z) {
            return;
        }
        this.f17696B = z;
        refreshDrawableState();
        getParent();
        if (this.f17697C) {
            return;
        }
        this.f17697C = true;
        Iterator it = this.f17700e.iterator();
        if (!it.hasNext()) {
            this.f17697C = false;
        } else {
            it.next().getClass();
            xh2.m11303i();
        }
    }

    public void setCornerRadius(int i) {
        if (m10681a()) {
            wh2 wh2Var = this.f17699d;
            if (wh2Var.f18347p && wh2Var.f18338g == i) {
                return;
            }
            wh2Var.f18338g = i;
            wh2Var.f18347p = true;
            float f = i;
            l04 l04VarM7360d = wh2Var.f18333b.m7360d();
            l04VarM7360d.f9576e = new C2139j(f);
            l04VarM7360d.f9577f = new C2139j(f);
            l04VarM7360d.f9578g = new C2139j(f);
            l04VarM7360d.f9579h = new C2139j(f);
            wh2Var.m11018c(l04VarM7360d.m7018a());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m10681a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m10681a()) {
            di2 di2VarM11017b = this.f17699d.m11017b(false);
            ci2 ci2Var = di2VarM11017b.f3718a;
            if (ci2Var.f2284m != f) {
                ci2Var.f2284m = f;
                di2VarM11017b.m3115h();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f17703w != drawable) {
            this.f17703w = drawable;
            m10683c(true);
            m10684d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.f17698D != i) {
            this.f17698D = i;
            m10684d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f17695A != i) {
            this.f17695A = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? vx5.m10766e(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            C0522cg.m1952l("iconSize cannot be less than 0");
        } else if (this.f17704x != i) {
            this.f17704x = i;
            m10683c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f17702v != colorStateList) {
            this.f17702v = colorStateList;
            m10683c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f17701f != mode) {
            this.f17701f = mode;
            m10683c(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(vx5.m10764c(getContext(), i));
    }

    public void setInsetBottom(int i) {
        wh2 wh2Var = this.f17699d;
        wh2Var.m11019d(wh2Var.f18336e, i);
    }

    public void setInsetTop(int i) {
        wh2 wh2Var = this.f17699d;
        wh2Var.m11019d(i, wh2Var.f18337f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m10681a()) {
            wh2 wh2Var = this.f17699d;
            vh2 vh2Var = wh2Var.f18332a;
            if (wh2Var.f18343l != colorStateList) {
                wh2Var.f18343l = colorStateList;
                if (vh2Var.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) vh2Var.getBackground()).setColor(xq3.m11373a(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (m10681a()) {
            setRippleColor(vx5.m10764c(getContext(), i));
        }
    }

    @Override // p000.x04
    public void setShapeAppearanceModel(m04 m04Var) {
        if (m10681a()) {
            this.f17699d.m11018c(m04Var);
        } else {
            C0522cg.m1953m("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (m10681a()) {
            wh2 wh2Var = this.f17699d;
            wh2Var.f18345n = z;
            wh2Var.m11021f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m10681a()) {
            wh2 wh2Var = this.f17699d;
            if (wh2Var.f18342k != colorStateList) {
                wh2Var.f18342k = colorStateList;
                wh2Var.m11021f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (m10681a()) {
            setStrokeColor(vx5.m10764c(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (m10681a()) {
            wh2 wh2Var = this.f17699d;
            if (wh2Var.f18339h != i) {
                wh2Var.f18339h = i;
                wh2Var.m11021f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m10681a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // p000.C1381ea
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!m10681a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        wh2 wh2Var = this.f17699d;
        if (wh2Var.f18341j != colorStateList) {
            wh2Var.f18341j = colorStateList;
            if (wh2Var.m11017b(false) != null) {
                wh2Var.m11017b(false).setTintList(wh2Var.f18341j);
            }
        }
    }

    @Override // p000.C1381ea
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!m10681a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        wh2 wh2Var = this.f17699d;
        if (wh2Var.f18340i != mode) {
            wh2Var.f18340i = mode;
            if (wh2Var.m11017b(false) == null || wh2Var.f18340i == null) {
                return;
            }
            wh2Var.m11017b(false).setTintMode(wh2Var.f18340i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        m10684d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.f17699d.f18349r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f17696B);
    }

    public void setOnPressedChangeListenerInternal(th2 th2Var) {
    }
}
