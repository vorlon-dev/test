package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: zb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3085zb extends Spinner {

    /* JADX INFO: renamed from: x */
    public static final int[] f20404x = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a */
    public final C1307da f20405a;

    /* JADX INFO: renamed from: b */
    public final Context f20406b;

    /* JADX INFO: renamed from: c */
    public final C2650pb f20407c;

    /* JADX INFO: renamed from: d */
    public SpinnerAdapter f20408d;

    /* JADX INFO: renamed from: e */
    public final boolean f20409e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC3040yb f20410f;

    /* JADX INFO: renamed from: v */
    public int f20411v;

    /* JADX INFO: renamed from: w */
    public final Rect f20412w;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    public C3085zb(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, C1261R.attr.spinnerStyle);
        this.f20412w = new Rect();
        zc4.m11955a(this, getContext());
        int[] iArr = hk3.f6678u;
        jf4 jf4VarM6474i = jf4.m6474i(context, attributeSet, iArr, C1261R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        this.f20405a = new C1307da(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f20406b = new t80(context, resourceId);
        } else {
            this.f20406b = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f20404x, C1261R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i != 0) {
                        DialogInterfaceOnClickListenerC2785sb dialogInterfaceOnClickListenerC2785sb = new DialogInterfaceOnClickListenerC2785sb(this);
                        this.f20410f = dialogInterfaceOnClickListenerC2785sb;
                        dialogInterfaceOnClickListenerC2785sb.f15316c = typedArray.getString(2);
                    } else if (i == 1) {
                        C2952wb c2952wb = new C2952wb(this, this.f20406b, attributeSet);
                        jf4 jf4VarM6474i2 = jf4.m6474i(this.f20406b, attributeSet, iArr, C1261R.attr.spinnerStyle);
                        this.f20411v = ((TypedArray) jf4VarM6474i2.f8404c).getLayoutDimension(3, -2);
                        c2952wb.m8795o(jf4VarM6474i2.m6479f(1));
                        c2952wb.f18187R = typedArray.getString(2);
                        jf4VarM6474i2.m6483k();
                        this.f20410f = c2952wb;
                        this.f20407c = new C2650pb(this, this, c2952wb);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(C1261R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    jf4VarM6474i.m6483k();
                    this.f20409e = true;
                    spinnerAdapter = this.f20408d;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f20408d = null;
                    }
                    this.f20405a.m2936d(attributeSet, C1261R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            DialogInterfaceOnClickListenerC2785sb dialogInterfaceOnClickListenerC2785sb2 = new DialogInterfaceOnClickListenerC2785sb(this);
            this.f20410f = dialogInterfaceOnClickListenerC2785sb2;
            dialogInterfaceOnClickListenerC2785sb2.f15316c = typedArray.getString(2);
        } else if (i == 1) {
            C2952wb c2952wb2 = new C2952wb(this, this.f20406b, attributeSet);
            jf4 jf4VarM6474i3 = jf4.m6474i(this.f20406b, attributeSet, iArr, C1261R.attr.spinnerStyle);
            this.f20411v = ((TypedArray) jf4VarM6474i3.f8404c).getLayoutDimension(3, -2);
            c2952wb2.m8795o(jf4VarM6474i3.m6479f(1));
            c2952wb2.f18187R = typedArray.getString(2);
            jf4VarM6474i3.m6483k();
            this.f20410f = c2952wb2;
            this.f20407c = new C2650pb(this, this, c2952wb2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(C1261R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        jf4VarM6474i.m6483k();
        this.f20409e = true;
        spinnerAdapter = this.f20408d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f20408d = null;
        }
        this.f20405a.m2936d(attributeSet, C1261R.attr.spinnerStyle);
    }

    /* JADX INFO: renamed from: a */
    public final int m11910a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f20412w;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f20405a;
        if (c1307da != null) {
            c1307da.m2933a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        return interfaceC3040yb != null ? interfaceC3040yb.mo9789b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        return interfaceC3040yb != null ? interfaceC3040yb.mo9797l() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f20410f != null ? this.f20411v : super.getDropDownWidth();
    }

    public final InterfaceC3040yb getInternalPopup() {
        return this.f20410f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        return interfaceC3040yb != null ? interfaceC3040yb.mo9792f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f20406b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        return interfaceC3040yb != null ? interfaceC3040yb.mo9791d() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f20405a;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f20405a;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        if (interfaceC3040yb == null || !interfaceC3040yb.mo9788a()) {
            return;
        }
        interfaceC3040yb.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f20410f == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m11910a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C2994xb c2994xb = (C2994xb) parcelable;
        super.onRestoreInstanceState(c2994xb.getSuperState());
        if (!c2994xb.f18858a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC2696qb(this, 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C2994xb c2994xb = new C2994xb(super.onSaveInstanceState());
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        c2994xb.f18858a = interfaceC3040yb != null && interfaceC3040yb.mo9788a();
        return c2994xb;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C2650pb c2650pb = this.f20407c;
        if (c2650pb == null || !c2650pb.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        if (interfaceC3040yb == null) {
            return super.performClick();
        }
        if (interfaceC3040yb.mo9788a()) {
            return true;
        }
        interfaceC3040yb.mo9796k(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f20409e) {
            this.f20408d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        if (interfaceC3040yb != null) {
            Context context = this.f20406b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C2828tb c2828tb = new C2828tb();
            c2828tb.f15998a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c2828tb.f15999b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                AbstractC2739rb.m9488a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            interfaceC3040yb.mo8794m(c2828tb);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f20405a;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f20405a;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        if (interfaceC3040yb == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            interfaceC3040yb.mo9795j(i);
            interfaceC3040yb.mo9790c(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        if (interfaceC3040yb != null) {
            interfaceC3040yb.mo9794i(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f20410f != null) {
            this.f20411v = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        if (interfaceC3040yb != null) {
            interfaceC3040yb.mo9798o(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(vx5.m10766e(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC3040yb interfaceC3040yb = this.f20410f;
        if (interfaceC3040yb != null) {
            interfaceC3040yb.mo9793g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f20405a;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f20405a;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }
}
