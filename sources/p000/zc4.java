package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zc4 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f20432a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final int[] f20433b = {-16842910};

    /* JADX INFO: renamed from: c */
    public static final int[] f20434c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f20435d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e */
    public static final int[] f20436e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f */
    public static final int[] f20437f = new int[0];

    /* JADX INFO: renamed from: g */
    public static final int[] f20438g = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m11955a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(hk3.f6667j);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m11956b(Context context, int i) {
        ColorStateList colorStateListM11958d = m11958d(context, i);
        if (colorStateListM11958d != null && colorStateListM11958d.isStateful()) {
            return colorStateListM11958d.getColorForState(f20433b, colorStateListM11958d.getDefaultColor());
        }
        ThreadLocal threadLocal = f20432a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        int iM11957c = m11957c(context, i);
        return n10.m7611d(iM11957c, Math.round(Color.alpha(iM11957c) * f));
    }

    /* JADX INFO: renamed from: c */
    public static int m11957c(Context context, int i) {
        int[] iArr = f20438g;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m11958d(Context context, int i) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f20438g;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = vx5.m10764c(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
