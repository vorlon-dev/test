package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: gc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1475gc {

    /* JADX INFO: renamed from: a */
    public final TextView f5761a;

    /* JADX INFO: renamed from: b */
    public o60 f5762b;

    /* JADX INFO: renamed from: c */
    public o60 f5763c;

    /* JADX INFO: renamed from: d */
    public o60 f5764d;

    /* JADX INFO: renamed from: e */
    public o60 f5765e;

    /* JADX INFO: renamed from: f */
    public o60 f5766f;

    /* JADX INFO: renamed from: g */
    public o60 f5767g;

    /* JADX INFO: renamed from: h */
    public o60 f5768h;

    /* JADX INFO: renamed from: i */
    public final C2651pc f5769i;

    /* JADX INFO: renamed from: j */
    public int f5770j = 0;

    /* JADX INFO: renamed from: k */
    public int f5771k = -1;

    /* JADX INFO: renamed from: l */
    public Typeface f5772l;

    /* JADX INFO: renamed from: m */
    public boolean f5773m;

    public C1475gc(TextView textView) {
        this.f5761a = textView;
        this.f5769i = new C2651pc(textView);
    }

    /* JADX INFO: renamed from: c */
    public static o60 m4126c(Context context, C0471bb c0471bb, int i) {
        ColorStateList colorStateListM11730g;
        synchronized (c0471bb) {
            colorStateListM11730g = c0471bb.f1417a.m11730g(context, i);
        }
        if (colorStateListM11730g == null) {
            return null;
        }
        o60 o60Var = new o60();
        o60Var.f11633b = true;
        o60Var.f11634c = colorStateListM11730g;
        return o60Var;
    }

    /* JADX INFO: renamed from: h */
    public static void m4127h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            AbstractC2942w2.m10824g(editorInfo, text);
            return;
        }
        text.getClass();
        if (i >= 30) {
            AbstractC2942w2.m10824g(editorInfo, text);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = text.length();
        if (i4 < 0 || i2 > length) {
            dq0.m3153c(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            dq0.m3153c(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            dq0.m3153c(editorInfo, text, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int iMin = Math.min(text.length() - i2, i8 - Math.min(i4, (int) (((double) i8) * 0.8d)));
        int iMin2 = Math.min(i4, i8 - iMin);
        int i9 = i4 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i9))) {
            i9++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i2 + iMin) - 1))) {
            iMin--;
        }
        int i10 = iMin2 + i7;
        dq0.m3153c(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + iMin2), text.subSequence(i2, iMin + i2)) : text.subSequence(i9, i10 + iMin + i9), iMin2, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m4128a(Drawable drawable, o60 o60Var) {
        if (drawable == null || o60Var == null) {
            return;
        }
        C0471bb.m1390d(drawable, o60Var, this.f5761a.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public final void m4129b() {
        o60 o60Var = this.f5762b;
        TextView textView = this.f5761a;
        if (o60Var != null || this.f5763c != null || this.f5764d != null || this.f5765e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m4128a(compoundDrawables[0], this.f5762b);
            m4128a(compoundDrawables[1], this.f5763c);
            m4128a(compoundDrawables[2], this.f5764d);
            m4128a(compoundDrawables[3], this.f5765e);
        }
        if (this.f5766f == null && this.f5767g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m4128a(compoundDrawablesRelative[0], this.f5766f);
        m4128a(compoundDrawablesRelative[2], this.f5767g);
    }

    /* JADX INFO: renamed from: d */
    public final ColorStateList m4130d() {
        o60 o60Var = this.f5768h;
        if (o60Var != null) {
            return (ColorStateList) o60Var.f11634c;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final PorterDuff.Mode m4131e() {
        o60 o60Var = this.f5768h;
        if (o60Var != null) {
            return (PorterDuff.Mode) o60Var.f11635d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:231:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:233:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:236:0x03af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:239:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:241:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:243:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final void m4132f(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        int i2;
        float dimensionPixelSize;
        int i3;
        ColorStateList colorStateList;
        int resourceId;
        int i4;
        int resourceId2;
        TextView textView = this.f5761a;
        Context context = textView.getContext();
        C0471bb c0471bbM1388a = C0471bb.m1388a();
        int[] iArr = hk3.f6665h;
        jf4 jf4VarM6474i = jf4.m6474i(context, attributeSet, iArr, i);
        cs4.m2775h(textView, textView.getContext(), iArr, attributeSet, (TypedArray) jf4VarM6474i.f8404c, i);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f5762b = m4126c(context, c0471bbM1388a, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f5763c = m4126c(context, c0471bbM1388a, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f5764d = m4126c(context, c0471bbM1388a, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f5765e = m4126c(context, c0471bbM1388a, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f5766f = m4126c(context, c0471bbM1388a, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f5767g = m4126c(context, c0471bbM1388a, typedArray.getResourceId(6, 0));
        }
        jf4VarM6474i.m6483k();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = hk3.f6679v;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            jf4 jf4Var = new jf4(context, typedArrayObtainStyledAttributes);
            if (z3 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z2 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z = true;
            }
            m4139n(context, jf4Var);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = (Build.VERSION.SDK_INT < 26 || !typedArrayObtainStyledAttributes.hasValue(13)) ? null : typedArrayObtainStyledAttributes.getString(13);
            jf4Var.m6483k();
        } else {
            z = false;
            z2 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        jf4 jf4Var2 = new jf4(context, typedArrayObtainStyledAttributes2);
        if (!z3 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z2 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z = true;
        }
        boolean z4 = z2;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26 && typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i5 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m4139n(context, jf4Var2);
        jf4Var2.m6483k();
        if (!z3 && z) {
            textView.setAllCaps(z4);
        }
        Typeface typeface = this.f5772l;
        if (typeface != null) {
            if (this.f5771k == -1) {
                textView.setTypeface(typeface, this.f5770j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            AbstractC1383ec.m3360d(textView, string);
        }
        if (string2 != null) {
            AbstractC1309dc.m2961b(textView, AbstractC1309dc.m2960a(string2));
        }
        C2651pc c2651pc = this.f5769i;
        Context context2 = c2651pc.f13325j;
        int[] iArr3 = hk3.f6666i;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = c2651pc.f13324i;
        cs4.m2775h(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c2651pc.f13316a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i6 = 0; i6 < length; i6++) {
                    iArr4[i6] = typedArrayObtainTypedArray.getDimensionPixelSize(i6, -1);
                }
                c2651pc.f13321f = C2651pc.m8817b(iArr4);
                c2651pc.m8825i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c2651pc.m8826j()) {
            c2651pc.f13316a = 0;
        } else if (c2651pc.f13316a == 1) {
            if (!c2651pc.f13322g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i4 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i4 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i4, 112.0f, displayMetrics);
                }
                float f = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c2651pc.m8827k(dimension2, f, dimension);
            }
            c2651pc.m8824h();
        }
        if (dt4.f3903c && c2651pc.f13316a != 0) {
            int[] iArr5 = c2651pc.f13321f;
            if (iArr5.length > 0) {
                if (AbstractC1383ec.m3357a(textView) != -1.0f) {
                    AbstractC1383ec.m3358b(textView, Math.round(c2651pc.f13319d), Math.round(c2651pc.f13320e), Math.round(c2651pc.f13318c), 0);
                } else {
                    AbstractC1383ec.m3359c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableM1391b = resourceId4 != -1 ? c0471bbM1388a.m1391b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableM1391b2 = resourceId5 != -1 ? c0471bbM1388a.m1391b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableM1391b3 = resourceId6 != -1 ? c0471bbM1388a.m1391b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableM1391b4 = resourceId7 != -1 ? c0471bbM1388a.m1391b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableM1391b5 = resourceId8 != -1 ? c0471bbM1388a.m1391b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableM1391b6 = resourceId9 != -1 ? c0471bbM1388a.m1391b(context, resourceId9) : null;
        if (drawableM1391b5 != null || drawableM1391b6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableM1391b5 == null) {
                drawableM1391b5 = compoundDrawablesRelative[0];
            }
            if (drawableM1391b2 == null) {
                drawableM1391b2 = compoundDrawablesRelative[1];
            }
            if (drawableM1391b6 == null) {
                drawableM1391b6 = compoundDrawablesRelative[2];
            }
            if (drawableM1391b4 == null) {
                drawableM1391b4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableM1391b5, drawableM1391b2, drawableM1391b6, drawableM1391b4);
        } else if (drawableM1391b != null || drawableM1391b2 != null || drawableM1391b3 != null || drawableM1391b4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableM1391b == null) {
                    drawableM1391b = compoundDrawables[0];
                }
                if (drawableM1391b2 == null) {
                    drawableM1391b2 = compoundDrawables[1];
                }
                if (drawableM1391b3 == null) {
                    drawableM1391b3 = compoundDrawables[2];
                }
                if (drawableM1391b4 == null) {
                    drawableM1391b4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableM1391b, drawableM1391b2, drawableM1391b3, drawableM1391b4);
            } else {
                if (drawableM1391b2 == null) {
                    drawableM1391b2 = compoundDrawablesRelative2[1];
                }
                if (drawableM1391b4 == null) {
                    drawableM1391b4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableM1391b2, compoundDrawablesRelative2[2], drawableM1391b4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = vx5.m10764c(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(oo0.m8553b(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i2 = -1;
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i7 = typedValuePeekValue.data;
                int i8 = i7 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i7);
                i3 = i8;
                i2 = -1;
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != i2) {
                i15.m4785q(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != i2) {
                i15.m4786r(textView, dimensionPixelSize3);
            }
            if (dimensionPixelSize != -1.0f) {
                if (i3 == i2) {
                    i15.m4787s(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    AbstractC3025y2.m11465h(textView, i3, dimensionPixelSize);
                } else {
                    i15.m4787s(textView, Math.round(TypedValue.applyDimension(i3, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        i2 = -1;
        dimensionPixelSize = -1.0f;
        i3 = i2;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i2) {
            i15.m4785q(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i2) {
            i15.m4786r(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != -1.0f) {
            if (i3 == i2) {
                i15.m4787s(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                AbstractC3025y2.m11465h(textView, i3, dimensionPixelSize);
            } else {
                i15.m4787s(textView, Math.round(TypedValue.applyDimension(i3, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4133g(Context context, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, hk3.f6679v);
        jf4 jf4Var = new jf4(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f5761a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m4139n(context, jf4Var);
        if (Build.VERSION.SDK_INT >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            AbstractC1383ec.m3360d(textView, string);
        }
        jf4Var.m6483k();
        Typeface typeface = this.f5772l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f5770j);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m4134i(int i, int i2, int i3, int i4) {
        C2651pc c2651pc = this.f5769i;
        if (c2651pc.m8826j()) {
            DisplayMetrics displayMetrics = c2651pc.f13325j.getResources().getDisplayMetrics();
            c2651pc.m8827k(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (c2651pc.m8824h()) {
                c2651pc.m8820a();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4135j(int[] iArr, int i) {
        C2651pc c2651pc = this.f5769i;
        if (c2651pc.m8826j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c2651pc.f13325j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                c2651pc.f13321f = C2651pc.m8817b(iArrCopyOf);
                if (!c2651pc.m8825i()) {
                    a73.m205p(Arrays.toString(iArr), "None of the preset sizes is valid: ");
                    return;
                }
            } else {
                c2651pc.f13322g = false;
            }
            if (c2651pc.m8824h()) {
                c2651pc.m8820a();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4136k(int i) {
        C2651pc c2651pc = this.f5769i;
        if (c2651pc.m8826j()) {
            if (i == 0) {
                c2651pc.f13316a = 0;
                c2651pc.f13319d = -1.0f;
                c2651pc.f13320e = -1.0f;
                c2651pc.f13318c = -1.0f;
                c2651pc.f13321f = new int[0];
                c2651pc.f13317b = false;
                return;
            }
            if (i != 1) {
                C0522cg.m1952l(n32.m7629e(i, "Unknown auto-size text type: "));
                return;
            }
            DisplayMetrics displayMetrics = c2651pc.f13325j.getResources().getDisplayMetrics();
            c2651pc.m8827k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c2651pc.m8824h()) {
                c2651pc.m8820a();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4137l(ColorStateList colorStateList) {
        if (this.f5768h == null) {
            this.f5768h = new o60();
        }
        o60 o60Var = this.f5768h;
        o60Var.f11634c = colorStateList;
        o60Var.f11633b = colorStateList != null;
        this.f5762b = o60Var;
        this.f5763c = o60Var;
        this.f5764d = o60Var;
        this.f5765e = o60Var;
        this.f5766f = o60Var;
        this.f5767g = o60Var;
    }

    /* JADX INFO: renamed from: m */
    public final void m4138m(PorterDuff.Mode mode) {
        if (this.f5768h == null) {
            this.f5768h = new o60();
        }
        o60 o60Var = this.f5768h;
        o60Var.f11635d = mode;
        o60Var.f11632a = mode != null;
        this.f5762b = o60Var;
        this.f5763c = o60Var;
        this.f5764d = o60Var;
        this.f5765e = o60Var;
        this.f5766f = o60Var;
        this.f5767g = o60Var;
    }

    /* JADX INFO: renamed from: n */
    public final void m4139n(Context context, jf4 jf4Var) {
        String string;
        int i = this.f5770j;
        TypedArray typedArray = (TypedArray) jf4Var.f8404c;
        this.f5770j = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.f5771k = i3;
            if (i3 != -1) {
                this.f5770j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f5773m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.f5772l = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.f5772l = Typeface.SERIF;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.f5772l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f5772l = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.f5771k;
        int i7 = this.f5770j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM6481h = jf4Var.m6481h(i5, this.f5770j, new C0472bc(this, i6, i7, new WeakReference(this.f5761a)));
                if (typefaceM6481h != null) {
                    if (i2 < 28 || this.f5771k == -1) {
                        this.f5772l = typefaceM6481h;
                    } else {
                        this.f5772l = AbstractC1434fc.m3594a(Typeface.create(typefaceM6481h, 0), this.f5771k, (this.f5770j & 2) != 0);
                    }
                }
                this.f5773m = this.f5772l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f5772l != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f5771k == -1) {
            this.f5772l = Typeface.create(string, this.f5770j);
        } else {
            this.f5772l = AbstractC1434fc.m3594a(Typeface.create(string, 0), this.f5771k, (this.f5770j & 2) != 0);
        }
    }
}
