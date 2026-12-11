package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sh2 extends C0515ca {

    /* JADX INFO: renamed from: e */
    public final p82 f15454e;

    /* JADX INFO: renamed from: f */
    public final AccessibilityManager f15455f;

    /* JADX INFO: renamed from: v */
    public final int f15456v;

    /* JADX INFO: renamed from: w */
    public final float f15457w;

    /* JADX INFO: renamed from: x */
    public int f15458x;

    /* JADX INFO: renamed from: y */
    public ColorStateList f15459y;

    public sh2(Context context, AttributeSet attributeSet) {
        super(jd1.m6425d0(context, attributeSet, C1261R.attr.autoCompleteTextViewStyle, 0), attributeSet, C1261R.attr.autoCompleteTextViewStyle);
        new Rect();
        Context context2 = getContext();
        u30.m10288l(context2, attributeSet, C1261R.attr.autoCompleteTextViewStyle, C1261R.style.Widget_AppCompat_AutoCompleteTextView);
        int[] iArr = gk3.f5964d;
        u30.m10290m(context2, attributeSet, iArr, C1261R.attr.autoCompleteTextViewStyle, C1261R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, C1261R.attr.autoCompleteTextViewStyle, C1261R.style.Widget_AppCompat_AutoCompleteTextView);
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f15456v = typedArrayObtainStyledAttributes.getResourceId(2, C1261R.layout.mtrl_auto_complete_simple_item);
        this.f15457w = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, C1261R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        this.f15458x = typedArrayObtainStyledAttributes.getColor(3, 0);
        this.f15459y = im4.m4993l(context2, typedArrayObtainStyledAttributes, 4);
        this.f15455f = (AccessibilityManager) context2.getSystemService("accessibility");
        p82 p82Var = new p82(context2, null, C1261R.attr.listPopupWindowStyle, 0);
        this.f15454e = p82Var;
        p82Var.f13236N = true;
        C2359jb c2359jb = p82Var.f13237O;
        c2359jb.setFocusable(true);
        p82Var.f13226D = this;
        c2359jb.setInputMethodMode(2);
        p82Var.mo8794m(getAdapter());
        p82Var.f13227E = new C2867ub(this, 1);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setSimpleItems(typedArrayObtainStyledAttributes.getResourceId(5, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public static void m9845a(sh2 sh2Var, Object obj) {
        sh2Var.setText(sh2Var.convertSelectionToString(obj), false);
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
        }
        return super.getHint();
    }

    public float getPopupElevation() {
        return this.f15457w;
    }

    public int getSimpleItemSelectedColor() {
        return this.f15458x;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f15459y;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            getAdapter();
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, 0), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f15454e.mo8794m(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f15454e.f13228F = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i) {
        super.setRawInputType(i);
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
        }
    }

    public void setSimpleItemSelectedColor(int i) {
        this.f15458x = i;
        if (getAdapter() instanceof rh2) {
            ((rh2) getAdapter()).m9512a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f15459y = colorStateList;
        if (getAdapter() instanceof rh2) {
            ((rh2) getAdapter()).m9512a();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new rh2(this, getContext(), this.f15456v, strArr));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        AccessibilityManager accessibilityManager = this.f15455f;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            super.showDropDown();
        } else {
            this.f15454e.show();
        }
    }

    public void setSimpleItems(int i) {
        setSimpleItems(getResources().getStringArray(i));
    }
}
