package p000;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jr3 extends Drawable {

    /* JADX INFO: renamed from: a */
    public float f8633a;

    /* JADX INFO: renamed from: b */
    public final Paint f8634b;

    /* JADX INFO: renamed from: c */
    public final RectF f8635c;

    /* JADX INFO: renamed from: d */
    public final Rect f8636d;

    /* JADX INFO: renamed from: e */
    public float f8637e;

    /* JADX INFO: renamed from: h */
    public ColorStateList f8640h;

    /* JADX INFO: renamed from: i */
    public PorterDuffColorFilter f8641i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f8642j;

    /* JADX INFO: renamed from: f */
    public boolean f8638f = false;

    /* JADX INFO: renamed from: g */
    public boolean f8639g = true;

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode f8643k = PorterDuff.Mode.SRC_IN;

    public jr3(ColorStateList colorStateList, float f) {
        this.f8633a = f;
        Paint paint = new Paint(5);
        this.f8634b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f8640h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f8640h.getDefaultColor()));
        this.f8635c = new RectF();
        this.f8636d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m6575a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: b */
    public final void m6576b(Rect rect) {
        float f;
        if (rect == null) {
            rect = getBounds();
        }
        float f2 = rect.left;
        float f3 = rect.top;
        float f4 = rect.right;
        float f5 = rect.bottom;
        RectF rectF = this.f8635c;
        rectF.set(f2, f3, f4, f5);
        Rect rect2 = this.f8636d;
        rect2.set(rect);
        if (this.f8638f) {
            float f6 = this.f8637e;
            float f7 = this.f8633a;
            boolean z = this.f8639g;
            if (z) {
                f = (float) (((1.0d - kr3.f9419a) * ((double) f7)) + ((double) (1.5f * f6)));
            } else {
                int i = kr3.f9420b;
                f = 1.5f * f6;
            }
            if (z) {
                f6 = (float) (((1.0d - kr3.f9419a) * ((double) f7)) + ((double) f6));
            }
            rect2.inset((int) Math.ceil(f6), (int) Math.ceil(f));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        PorterDuffColorFilter porterDuffColorFilter = this.f8641i;
        Paint paint = this.f8634b;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f8641i);
            z = true;
        }
        RectF rectF = this.f8635c;
        float f = this.f8633a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f8636d, this.f8633a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f8642j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f8640h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m6576b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f8640h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f8634b;
        boolean z = colorForState != paint.getColor();
        if (z) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f8642j;
        if (colorStateList2 == null || (mode = this.f8643k) == null) {
            return z;
        }
        this.f8641i = m6575a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f8634b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8634b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f8642j = colorStateList;
        this.f8641i = m6575a(colorStateList, this.f8643k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f8643k = mode;
        this.f8641i = m6575a(this.f8642j, mode);
        invalidateSelf();
    }
}
