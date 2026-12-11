package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: renamed from: ia */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1562ia {

    /* JADX INFO: renamed from: a */
    public ColorStateList f7089a = null;

    /* JADX INFO: renamed from: b */
    public PorterDuff.Mode f7090b = null;

    /* JADX INFO: renamed from: c */
    public boolean f7091c = false;

    /* JADX INFO: renamed from: d */
    public boolean f7092d = false;

    /* JADX INFO: renamed from: e */
    public boolean f7093e;

    /* JADX INFO: renamed from: f */
    public final TextView f7094f;

    public /* synthetic */ C1562ia(TextView textView) {
        this.f7094f = textView;
    }

    /* JADX INFO: renamed from: a */
    public void m4884a() {
        CompoundButton compoundButton = (CompoundButton) this.f7094f;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f7091c || this.f7092d) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f7091c) {
                    drawableMutate.setTintList(this.f7089a);
                }
                if (this.f7092d) {
                    drawableMutate.setTintMode(this.f7090b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4885b() {
        C1515ha c1515ha = (C1515ha) this.f7094f;
        Drawable checkMarkDrawable = c1515ha.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f7091c || this.f7092d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f7091c) {
                    drawableMutate.setTintList(this.f7089a);
                }
                if (this.f7092d) {
                    drawableMutate.setTintMode(this.f7090b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c1515ha.getDrawableState());
                }
                c1515ha.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m4886c(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f7094f;
        Context context = compoundButton.getContext();
        int[] iArr = hk3.f6670m;
        jf4 jf4VarM6474i = jf4.m6474i(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        cs4.m2775h(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) jf4VarM6474i.f8404c, i);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(vx5.m10766e(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(vx5.m10766e(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(vx5.m10766e(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(jf4VarM6474i.m6478e(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(oo0.m8553b(typedArray.getInt(3, -1), null));
            }
        } finally {
            jf4VarM6474i.m6483k();
        }
    }
}
