package com.google.android.material.theme;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.zen.music.zenmusic.C1261R;
import p000.C0515ca;
import p000.C1381ea;
import p000.C1473ga;
import p000.C2407kb;
import p000.C2408kc;
import p000.C2786sc;
import p000.ai2;
import p000.bi2;
import p000.ei2;
import p000.gk3;
import p000.im4;
import p000.jd1;
import p000.sh2;
import p000.u30;
import p000.vh2;
import p000.yk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends C2786sc {
    @Override // p000.C2786sc
    /* JADX INFO: renamed from: a */
    public final C0515ca mo2126a(Context context, AttributeSet attributeSet) {
        return new sh2(context, attributeSet);
    }

    @Override // p000.C2786sc
    /* JADX INFO: renamed from: b */
    public final C1381ea mo2127b(Context context, AttributeSet attributeSet) {
        return new vh2(context, attributeSet);
    }

    @Override // p000.C2786sc
    /* JADX INFO: renamed from: c */
    public final C1473ga mo2128c(Context context, AttributeSet attributeSet) {
        return new ai2(context, attributeSet);
    }

    @Override // p000.C2786sc
    /* JADX INFO: renamed from: d */
    public final C2407kb mo2129d(Context context, AttributeSet attributeSet) {
        bi2 bi2Var = new bi2(jd1.m6425d0(context, attributeSet, C1261R.attr.radioButtonStyle, C1261R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = bi2Var.getContext();
        u30.m10288l(context2, attributeSet, C1261R.attr.radioButtonStyle, C1261R.style.Widget_MaterialComponents_CompoundButton_RadioButton);
        int[] iArr = gk3.f5967g;
        u30.m10290m(context2, attributeSet, iArr, C1261R.attr.radioButtonStyle, C1261R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, C1261R.attr.radioButtonStyle, C1261R.style.Widget_MaterialComponents_CompoundButton_RadioButton);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            bi2Var.setButtonTintList(im4.m4993l(context2, typedArrayObtainStyledAttributes, 0));
        }
        bi2Var.f1559f = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        return bi2Var;
    }

    @Override // p000.C2786sc
    /* JADX INFO: renamed from: e */
    public final C2408kc mo2130e(Context context, AttributeSet attributeSet) {
        ei2 ei2Var = new ei2(jd1.m6425d0(context, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
        Context context2 = ei2Var.getContext();
        if (yk3.m11652o(context2, C1261R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = gk3.f5970j;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int iM3412g = ei2.m3412g(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iM3412g == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, gk3.f5969i);
                    int iM3412g2 = ei2.m3412g(ei2Var.getContext(), typedArrayObtainStyledAttributes3, 1, 2);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iM3412g2 >= 0) {
                        ei2Var.setLineHeight(iM3412g2);
                    }
                }
            }
        }
        return ei2Var;
    }
}
