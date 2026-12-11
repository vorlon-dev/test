package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: xv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3017xv extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public static final int[] f19203f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: a */
    public boolean f19204a;

    /* JADX INFO: renamed from: b */
    public boolean f19205b;

    /* JADX INFO: renamed from: c */
    public final Rect f19206c;

    /* JADX INFO: renamed from: d */
    public final Rect f19207d;

    /* JADX INFO: renamed from: e */
    public final kx4 f19208e;

    public C3017xv(Context context) {
        ColorStateList colorStateListValueOf;
        super(context, null, C1261R.attr.cardViewStyle);
        Rect rect = new Rect();
        this.f19206c = rect;
        this.f19207d = new Rect();
        kx4 kx4Var = new kx4(this);
        this.f19208e = kx4Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, ak3.f411a, C1261R.attr.cardViewStyle, C1261R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f19203f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(C1261R.color.cardview_light_background) : getResources().getColor(C1261R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f19204a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f19205b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        jr3 jr3Var = new jr3(colorStateListValueOf, dimension);
        kx4Var.f9527a = jr3Var;
        setBackgroundDrawable(jr3Var);
        setClipToOutline(true);
        setElevation(dimension2);
        vx5.m10774o(kx4Var, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((jr3) this.f19208e.f9527a).f8640h;
    }

    public float getCardElevation() {
        return ((C3017xv) this.f19208e.f9528b).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f19206c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f19206c.left;
    }

    public int getContentPaddingRight() {
        return this.f19206c.right;
    }

    public int getContentPaddingTop() {
        return this.f19206c.top;
    }

    public float getMaxCardElevation() {
        return ((jr3) this.f19208e.f9527a).f8637e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f19205b;
    }

    public float getRadius() {
        return ((jr3) this.f19208e.f9527a).f8633a;
    }

    public boolean getUseCompatPadding() {
        return this.f19204a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        jr3 jr3Var = (jr3) this.f19208e.f9527a;
        if (colorStateListValueOf == null) {
            jr3Var.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        jr3Var.f8640h = colorStateListValueOf;
        jr3Var.f8634b.setColor(colorStateListValueOf.getColorForState(jr3Var.getState(), jr3Var.f8640h.getDefaultColor()));
        jr3Var.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((C3017xv) this.f19208e.f9528b).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        vx5.m10774o(this.f19208e, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f19205b) {
            this.f19205b = z;
            kx4 kx4Var = this.f19208e;
            vx5.m10774o(kx4Var, ((jr3) kx4Var.f9527a).f8637e);
        }
    }

    public void setRadius(float f) {
        jr3 jr3Var = (jr3) this.f19208e.f9527a;
        if (f == jr3Var.f8633a) {
            return;
        }
        jr3Var.f8633a = f;
        jr3Var.m6576b(null);
        jr3Var.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f19204a != z) {
            this.f19204a = z;
            kx4 kx4Var = this.f19208e;
            vx5.m10774o(kx4Var, ((jr3) kx4Var.f9527a).f8637e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        jr3 jr3Var = (jr3) this.f19208e.f9527a;
        if (colorStateList == null) {
            jr3Var.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        jr3Var.f8640h = colorStateList;
        jr3Var.f8634b.setColor(colorStateList.getColorForState(jr3Var.getState(), jr3Var.f8640h.getDefaultColor()));
        jr3Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }
}
