package p000;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: zy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C3115zy extends Drawable implements Animatable {

    /* JADX INFO: renamed from: v */
    public static final LinearInterpolator f20832v = new LinearInterpolator();

    /* JADX INFO: renamed from: w */
    public static final ow0 f20833w = new ow0();

    /* JADX INFO: renamed from: x */
    public static final int[] f20834x = {-16777216};

    /* JADX INFO: renamed from: a */
    public final C3065yy f20835a;

    /* JADX INFO: renamed from: b */
    public float f20836b;

    /* JADX INFO: renamed from: c */
    public final Resources f20837c;

    /* JADX INFO: renamed from: d */
    public final ValueAnimator f20838d;

    /* JADX INFO: renamed from: e */
    public float f20839e;

    /* JADX INFO: renamed from: f */
    public boolean f20840f;

    public C3115zy(Context context) {
        context.getClass();
        this.f20837c = context.getResources();
        C3065yy c3065yy = new C3065yy();
        this.f20835a = c3065yy;
        c3065yy.f20124i = f20834x;
        c3065yy.m11806a(0);
        c3065yy.f20123h = 2.5f;
        c3065yy.f20117b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C2980wy(this, c3065yy));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f20832v);
        valueAnimatorOfFloat.addListener(new C3020xy(this, c3065yy));
        this.f20838d = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: d */
    public static void m12118d(float f, C3065yy c3065yy) {
        if (f <= 0.75f) {
            c3065yy.f20136u = c3065yy.f20124i[c3065yy.f20125j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = c3065yy.f20124i;
        int i = c3065yy.f20125j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        int i4 = (i2 >> 24) & 255;
        int i5 = (i2 >> 16) & 255;
        int i6 = (i2 >> 8) & 255;
        int i7 = i2 & 255;
        c3065yy.f20136u = ((i4 + ((int) ((((i3 >> 24) & 255) - i4) * f2))) << 24) | ((i5 + ((int) ((((i3 >> 16) & 255) - i5) * f2))) << 16) | ((i6 + ((int) ((((i3 >> 8) & 255) - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & 255) - i7))));
    }

    /* JADX INFO: renamed from: a */
    public final void m12119a(float f, C3065yy c3065yy, boolean z) {
        float interpolation;
        if (this.f20840f) {
            m12118d(f, c3065yy);
            float fFloor = (float) (Math.floor(c3065yy.f20128m / 0.8f) + 1.0d);
            float f2 = c3065yy.f20126k;
            float f3 = c3065yy.f20127l;
            c3065yy.f20120e = (((f3 - 0.01f) - f2) * f) + f2;
            c3065yy.f20121f = f3;
            float f4 = c3065yy.f20128m;
            c3065yy.f20122g = n32.m7625a(fFloor, f4, f, f4);
            return;
        }
        if (f != 1.0f || z) {
            float f5 = c3065yy.f20128m;
            float interpolation2 = c3065yy.f20126k;
            ow0 ow0Var = f20833w;
            if (f < 0.5f) {
                interpolation = (ow0Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation2;
            } else {
                float f6 = interpolation2 + 0.79f;
                interpolation2 = f6 - (((1.0f - ow0Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation = f6;
            }
            float f7 = (0.20999998f * f) + f5;
            float f8 = (f + this.f20839e) * 216.0f;
            c3065yy.f20120e = interpolation2;
            c3065yy.f20121f = interpolation;
            c3065yy.f20122g = f7;
            this.f20836b = f8;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12120b(float f, float f2, float f3, float f4) {
        float f5 = this.f20837c.getDisplayMetrics().density;
        float f6 = f2 * f5;
        C3065yy c3065yy = this.f20835a;
        c3065yy.f20123h = f6;
        c3065yy.f20117b.setStrokeWidth(f6);
        c3065yy.f20132q = f * f5;
        c3065yy.m11806a(0);
        c3065yy.f20133r = (int) (f3 * f5);
        c3065yy.f20134s = (int) (f4 * f5);
    }

    /* JADX INFO: renamed from: c */
    public final void m12121c(int i) {
        if (i == 0) {
            m12120b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m12120b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f20836b, bounds.exactCenterX(), bounds.exactCenterY());
        C3065yy c3065yy = this.f20835a;
        Paint paint = c3065yy.f20117b;
        RectF rectF = c3065yy.f20116a;
        float f = c3065yy.f20132q;
        float fMin = (c3065yy.f20123h / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((c3065yy.f20133r * c3065yy.f20131p) / 2.0f, c3065yy.f20123h / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = c3065yy.f20120e;
        float f3 = c3065yy.f20122g;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((c3065yy.f20121f + f3) * 360.0f) - f4;
        paint.setColor(c3065yy.f20136u);
        paint.setAlpha(c3065yy.f20135t);
        float f6 = c3065yy.f20123h / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, c3065yy.f20119d);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, paint);
        Paint paint2 = c3065yy.f20118c;
        if (c3065yy.f20129n) {
            Path path = c3065yy.f20130o;
            if (path == null) {
                Path path2 = new Path();
                c3065yy.f20130o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (c3065yy.f20133r * c3065yy.f20131p) / 2.0f;
            c3065yy.f20130o.moveTo(0.0f, 0.0f);
            c3065yy.f20130o.lineTo(c3065yy.f20133r * c3065yy.f20131p, 0.0f);
            Path path3 = c3065yy.f20130o;
            float f9 = c3065yy.f20133r;
            float f10 = c3065yy.f20131p;
            path3.lineTo((f9 * f10) / 2.0f, c3065yy.f20134s * f10);
            c3065yy.f20130o.offset((rectF.centerX() + fMin2) - f8, (c3065yy.f20123h / 2.0f) + rectF.centerY());
            c3065yy.f20130o.close();
            paint2.setColor(c3065yy.f20136u);
            paint2.setAlpha(c3065yy.f20135t);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(c3065yy.f20130o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f20835a.f20135t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f20838d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f20835a.f20135t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f20835a.f20117b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.f20838d;
        valueAnimator.cancel();
        C3065yy c3065yy = this.f20835a;
        float f = c3065yy.f20120e;
        c3065yy.f20126k = f;
        float f2 = c3065yy.f20121f;
        c3065yy.f20127l = f2;
        c3065yy.f20128m = c3065yy.f20122g;
        if (f2 != f) {
            this.f20840f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        c3065yy.m11806a(0);
        c3065yy.f20126k = 0.0f;
        c3065yy.f20127l = 0.0f;
        c3065yy.f20128m = 0.0f;
        c3065yy.f20120e = 0.0f;
        c3065yy.f20121f = 0.0f;
        c3065yy.f20122g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f20838d.cancel();
        this.f20836b = 0.0f;
        C3065yy c3065yy = this.f20835a;
        if (c3065yy.f20129n) {
            c3065yy.f20129n = false;
        }
        c3065yy.m11806a(0);
        c3065yy.f20126k = 0.0f;
        c3065yy.f20127l = 0.0f;
        c3065yy.f20128m = 0.0f;
        c3065yy.f20120e = 0.0f;
        c3065yy.f20121f = 0.0f;
        c3065yy.f20122g = 0.0f;
        invalidateSelf();
    }
}
