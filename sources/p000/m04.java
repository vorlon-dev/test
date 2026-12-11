package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m04 {

    /* JADX INFO: renamed from: a */
    public w95 f10291a;

    /* JADX INFO: renamed from: b */
    public w95 f10292b;

    /* JADX INFO: renamed from: c */
    public w95 f10293c;

    /* JADX INFO: renamed from: d */
    public w95 f10294d;

    /* JADX INFO: renamed from: e */
    public aa0 f10295e;

    /* JADX INFO: renamed from: f */
    public aa0 f10296f;

    /* JADX INFO: renamed from: g */
    public aa0 f10297g;

    /* JADX INFO: renamed from: h */
    public aa0 f10298h;

    /* JADX INFO: renamed from: i */
    public xp0 f10299i;

    /* JADX INFO: renamed from: j */
    public xp0 f10300j;

    /* JADX INFO: renamed from: k */
    public xp0 f10301k;

    /* JADX INFO: renamed from: l */
    public xp0 f10302l;

    /* JADX INFO: renamed from: a */
    public static l04 m7357a(Context context, AttributeSet attributeSet, int i, int i2) {
        C2139j c2139j = new C2139j(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gk3.f5968h, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        if (resourceId2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, resourceId2);
        }
        TypedArray typedArrayObtainStyledAttributes2 = contextThemeWrapper.obtainStyledAttributes(gk3.f5972l);
        try {
            int i3 = typedArrayObtainStyledAttributes2.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes2.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes2.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes2.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes2.getInt(1, i3);
            aa0 aa0VarM7358b = m7358b(typedArrayObtainStyledAttributes2, 5, c2139j);
            aa0 aa0VarM7358b2 = m7358b(typedArrayObtainStyledAttributes2, 8, aa0VarM7358b);
            aa0 aa0VarM7358b3 = m7358b(typedArrayObtainStyledAttributes2, 9, aa0VarM7358b);
            aa0 aa0VarM7358b4 = m7358b(typedArrayObtainStyledAttributes2, 7, aa0VarM7358b);
            aa0 aa0VarM7358b5 = m7358b(typedArrayObtainStyledAttributes2, 6, aa0VarM7358b);
            l04 l04Var = new l04();
            l04Var.f9572a = ym4.m11694i(i4);
            l04Var.f9576e = aa0VarM7358b2;
            l04Var.f9573b = ym4.m11694i(i5);
            l04Var.f9577f = aa0VarM7358b3;
            l04Var.f9574c = ym4.m11694i(i6);
            l04Var.f9578g = aa0VarM7358b4;
            l04Var.f9575d = ym4.m11694i(i7);
            l04Var.f9579h = aa0VarM7358b5;
            return l04Var;
        } finally {
            typedArrayObtainStyledAttributes2.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static aa0 m7358b(TypedArray typedArray, int i, aa0 aa0Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new C2139j(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new fn3(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return aa0Var;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7359c(RectF rectF) {
        boolean z = this.f10302l.getClass().equals(xp0.class) && this.f10300j.getClass().equals(xp0.class) && this.f10299i.getClass().equals(xp0.class) && this.f10301k.getClass().equals(xp0.class);
        float fMo269a = this.f10295e.mo269a(rectF);
        return z && ((this.f10296f.mo269a(rectF) > fMo269a ? 1 : (this.f10296f.mo269a(rectF) == fMo269a ? 0 : -1)) == 0 && (this.f10298h.mo269a(rectF) > fMo269a ? 1 : (this.f10298h.mo269a(rectF) == fMo269a ? 0 : -1)) == 0 && (this.f10297g.mo269a(rectF) > fMo269a ? 1 : (this.f10297g.mo269a(rectF) == fMo269a ? 0 : -1)) == 0) && ((this.f10292b instanceof pr3) && (this.f10291a instanceof pr3) && (this.f10293c instanceof pr3) && (this.f10294d instanceof pr3));
    }

    /* JADX INFO: renamed from: d */
    public final l04 m7360d() {
        l04 l04Var = new l04();
        l04Var.f9572a = this.f10291a;
        l04Var.f9573b = this.f10292b;
        l04Var.f9574c = this.f10293c;
        l04Var.f9575d = this.f10294d;
        l04Var.f9576e = this.f10295e;
        l04Var.f9577f = this.f10296f;
        l04Var.f9578g = this.f10297g;
        l04Var.f9579h = this.f10298h;
        l04Var.f9580i = this.f10299i;
        l04Var.f9581j = this.f10300j;
        l04Var.f9582k = this.f10301k;
        l04Var.f9583l = this.f10302l;
        return l04Var;
    }
}
