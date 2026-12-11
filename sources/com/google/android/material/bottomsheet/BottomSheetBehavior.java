package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;
import p000.C0522cg;
import p000.C1397eq;
import p000.ci2;
import p000.di2;
import p000.gk3;
import p000.im4;
import p000.kd1;
import p000.kq0;
import p000.m04;
import p000.q65;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends q65 {

    /* JADX INFO: renamed from: e */
    public final boolean f2494e;

    /* JADX INFO: renamed from: f */
    public int f2495f;

    /* JADX INFO: renamed from: g */
    public boolean f2496g;

    /* JADX INFO: renamed from: h */
    public final di2 f2497h;

    /* JADX INFO: renamed from: i */
    public final ColorStateList f2498i;

    /* JADX INFO: renamed from: j */
    public final m04 f2499j;

    /* JADX INFO: renamed from: k */
    public final ValueAnimator f2500k;

    /* JADX INFO: renamed from: l */
    public final boolean f2501l;

    /* JADX INFO: renamed from: m */
    public int f2502m;

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        this.f2494e = true;
        new kd1(this);
        this.f2502m = 4;
        new ArrayList();
        context.getResources().getDimensionPixelSize(C1261R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gk3.f5961a);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f2498i = im4.m4993l(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            this.f2499j = m04.m7357a(context, attributeSet, C1261R.attr.bottomSheetStyle, C1261R.style.Widget_Design_BottomSheet_Modal).m7018a();
        }
        m04 m04Var = this.f2499j;
        if (m04Var != null) {
            di2 di2Var = new di2(m04Var);
            this.f2497h = di2Var;
            di2Var.f3718a.f2273b = new kq0(context);
            di2Var.m3115h();
            ColorStateList colorStateList = this.f2498i;
            if (colorStateList != null) {
                di2 di2Var2 = this.f2497h;
                ci2 ci2Var = di2Var2.f3718a;
                if (ci2Var.f2274c != colorStateList) {
                    ci2Var.f2274c = colorStateList;
                    di2Var2.onStateChange(di2Var2.getState());
                }
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.f2497h.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2500k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f2500k.addUpdateListener(new C1397eq(this));
        typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue == null || (i2 = typedValuePeekValue.data) != -1) {
            m2125P(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            m2125P(i2);
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(8, false);
        if (this.f2501l != z) {
            this.f2501l = z;
            if (!z && (i = this.f2502m) == 5 && i != 4) {
                this.f2502m = 4;
            }
        }
        typedArrayObtainStyledAttributes.getBoolean(12, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f2494e != z2) {
            this.f2494e = z2;
            int i3 = (z2 && this.f2502m == 6) ? 3 : this.f2502m;
            if (this.f2502m != i3) {
                this.f2502m = i3;
            }
        }
        typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.getInt(10, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f <= 0.0f || f >= 1.0f) {
            C0522cg.m1952l("ratio must be a float value between 0 and 1");
            throw null;
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            if (typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0) < 0) {
                C0522cg.m1952l("offset must be greater than or equal to 0");
                throw null;
            }
        } else if (typedValuePeekValue2.data < 0) {
            C0522cg.m1952l("offset must be greater than or equal to 0");
            throw null;
        }
        typedArrayObtainStyledAttributes.getBoolean(16, false);
        typedArrayObtainStyledAttributes.getBoolean(17, false);
        typedArrayObtainStyledAttributes.getBoolean(18, false);
        typedArrayObtainStyledAttributes.getBoolean(19, true);
        typedArrayObtainStyledAttributes.getBoolean(13, false);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        typedArrayObtainStyledAttributes.getBoolean(15, false);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: P */
    public final void m2125P(int i) {
        boolean z = this.f2496g;
        if (i == -1) {
            if (z) {
                return;
            }
            this.f2496g = true;
        } else if (z || this.f2495f != i) {
            this.f2496g = false;
            this.f2495f = Math.max(0, i);
        }
    }

    public BottomSheetBehavior() {
        this.f2494e = true;
        new kd1(this);
        this.f2502m = 4;
        new ArrayList();
    }
}
