package p000;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class di2 extends Drawable implements x04 {

    /* JADX INFO: renamed from: L */
    public static final Paint f3706L;

    /* JADX INFO: renamed from: A */
    public final Region f3707A;

    /* JADX INFO: renamed from: B */
    public m04 f3708B;

    /* JADX INFO: renamed from: C */
    public final Paint f3709C;

    /* JADX INFO: renamed from: D */
    public final Paint f3710D;

    /* JADX INFO: renamed from: E */
    public final k04 f3711E;

    /* JADX INFO: renamed from: F */
    public final kd1 f3712F;

    /* JADX INFO: renamed from: G */
    public final o04 f3713G;

    /* JADX INFO: renamed from: H */
    public PorterDuffColorFilter f3714H;

    /* JADX INFO: renamed from: I */
    public PorterDuffColorFilter f3715I;

    /* JADX INFO: renamed from: J */
    public final RectF f3716J;

    /* JADX INFO: renamed from: K */
    public final boolean f3717K;

    /* JADX INFO: renamed from: a */
    public ci2 f3718a;

    /* JADX INFO: renamed from: b */
    public final v04[] f3719b;

    /* JADX INFO: renamed from: c */
    public final v04[] f3720c;

    /* JADX INFO: renamed from: d */
    public final BitSet f3721d;

    /* JADX INFO: renamed from: e */
    public boolean f3722e;

    /* JADX INFO: renamed from: f */
    public final Matrix f3723f;

    /* JADX INFO: renamed from: v */
    public final Path f3724v;

    /* JADX INFO: renamed from: w */
    public final Path f3725w;

    /* JADX INFO: renamed from: x */
    public final RectF f3726x;

    /* JADX INFO: renamed from: y */
    public final RectF f3727y;

    /* JADX INFO: renamed from: z */
    public final Region f3728z;

    static {
        Paint paint = new Paint(1);
        f3706L = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public di2(ci2 ci2Var) {
        this.f3719b = new v04[4];
        this.f3720c = new v04[4];
        this.f3721d = new BitSet(8);
        this.f3723f = new Matrix();
        this.f3724v = new Path();
        this.f3725w = new Path();
        this.f3726x = new RectF();
        this.f3727y = new RectF();
        this.f3728z = new Region();
        this.f3707A = new Region();
        Paint paint = new Paint(1);
        this.f3709C = paint;
        Paint paint2 = new Paint(1);
        this.f3710D = paint2;
        this.f3711E = new k04();
        this.f3713G = Looper.getMainLooper().getThread() == Thread.currentThread() ? n04.f10912a : new o04();
        this.f3716J = new RectF();
        this.f3717K = true;
        this.f3718a = ci2Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m3114g();
        m3113f(getState());
        this.f3712F = new kd1(this, 15);
    }

    /* JADX INFO: renamed from: a */
    public final void m3108a(RectF rectF, Path path) {
        ci2 ci2Var = this.f3718a;
        this.f3713G.m7938a(ci2Var.f2272a, ci2Var.f2280i, rectF, this.f3712F, path);
        if (this.f3718a.f2279h != 1.0f) {
            Matrix matrix = this.f3723f;
            matrix.reset();
            float f = this.f3718a.f2279h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f3716J, true);
    }

    /* JADX INFO: renamed from: b */
    public final int m3109b(int i) {
        int i2;
        ci2 ci2Var = this.f3718a;
        float f = ci2Var.f2284m + 0.0f + ci2Var.f2283l;
        kq0 kq0Var = ci2Var.f2273b;
        if (kq0Var == null || !kq0Var.f9401a || n10.m7611d(i, 255) != kq0Var.f9404d) {
            return i;
        }
        float f2 = kq0Var.f9405e;
        float fMin = (f2 <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iM10189q = tx3.m10189q(n10.m7611d(i, 255), kq0Var.f9402b, fMin);
        if (fMin > 0.0f && (i2 = kq0Var.f9403c) != 0) {
            iM10189q = n10.m7609b(n10.m7611d(i2, kq0.f9400f), iM10189q);
        }
        return n10.m7611d(iM10189q, iAlpha);
    }

    /* JADX INFO: renamed from: c */
    public final void m3110c(Canvas canvas) {
        if (this.f3721d.cardinality() > 0) {
            Log.w("di2", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.f3718a.f2286o;
        Path path = this.f3724v;
        k04 k04Var = this.f3711E;
        if (i != 0) {
            canvas.drawPath(path, (Paint) k04Var.f8833d);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            v04 v04Var = this.f3719b[i2];
            int i3 = this.f3718a.f2285n;
            Matrix matrix = v04.f17393b;
            v04Var.mo8715a(matrix, k04Var, i3, canvas);
            this.f3720c[i2].mo8715a(matrix, k04Var, this.f3718a.f2285n, canvas);
        }
        if (this.f3717K) {
            int iSin = (int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.f3718a.f2286o));
            int iCos = (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.f3718a.f2286o));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, f3706L);
            canvas.translate(iSin, iCos);
        }
    }

    /* JADX INFO: renamed from: d */
    public final RectF m3111d() {
        Rect bounds = getBounds();
        RectF rectF = this.f3726x;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        PorterDuffColorFilter porterDuffColorFilter = this.f3714H;
        Paint paint = this.f3709C;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i = this.f3718a.f2282k;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f3715I;
        Paint paint2 = this.f3710D;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.f3718a.f2281j);
        int alpha2 = paint2.getAlpha();
        int i2 = this.f3718a.f2282k;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.f3722e;
        RectF rectF = this.f3727y;
        Path path = this.f3725w;
        Path path2 = this.f3724v;
        if (z) {
            float f = -(m3112e() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            m04 m04Var = this.f3718a.f2272a;
            l04 l04VarM7360d = m04Var.m7360d();
            aa0 c1428f7 = m04Var.f10295e;
            if (!(c1428f7 instanceof fn3)) {
                c1428f7 = new C1428f7(f, c1428f7);
            }
            l04VarM7360d.f9576e = c1428f7;
            aa0 c1428f8 = m04Var.f10296f;
            if (!(c1428f8 instanceof fn3)) {
                c1428f8 = new C1428f7(f, c1428f8);
            }
            l04VarM7360d.f9577f = c1428f8;
            aa0 c1428f9 = m04Var.f10298h;
            if (!(c1428f9 instanceof fn3)) {
                c1428f9 = new C1428f7(f, c1428f9);
            }
            l04VarM7360d.f9579h = c1428f9;
            aa0 c1428f10 = m04Var.f10297g;
            if (!(c1428f10 instanceof fn3)) {
                c1428f10 = new C1428f7(f, c1428f10);
            }
            l04VarM7360d.f9578g = c1428f10;
            m04 m04VarM7018a = l04VarM7360d.m7018a();
            this.f3708B = m04VarM7018a;
            float f2 = this.f3718a.f2280i;
            rectF.set(m3111d());
            float strokeWidth = m3112e() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f3713G.m7938a(m04VarM7018a, f2, rectF, null, path);
            m3108a(m3111d(), path2);
            this.f3722e = false;
        }
        ci2 ci2Var = this.f3718a;
        ci2Var.getClass();
        if (ci2Var.f2285n > 0 && !this.f3718a.f2272a.m7359c(m3111d()) && !path2.isConvex() && Build.VERSION.SDK_INT < 29) {
            canvas.save();
            canvas.translate((int) (((double) this.f3718a.f2286o) * Math.sin(Math.toRadians(0.0d))), (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.f3718a.f2286o)));
            if (this.f3717K) {
                RectF rectF2 = this.f3716J;
                int iWidth = (int) (rectF2.width() - getBounds().width());
                int iHeight = (int) (rectF2.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    C0522cg.m1953m("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    return;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f3718a.f2285n * 2) + ((int) rectF2.width()) + iWidth, (this.f3718a.f2285n * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f3 = (getBounds().left - this.f3718a.f2285n) - iWidth;
                float f4 = (getBounds().top - this.f3718a.f2285n) - iHeight;
                canvas2.translate(-f3, -f4);
                m3110c(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                bitmapCreateBitmap.recycle();
                canvas.restore();
            } else {
                m3110c(canvas);
                canvas.restore();
            }
        }
        ci2 ci2Var2 = this.f3718a;
        Paint.Style style = ci2Var2.f2287p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            m04 m04Var2 = ci2Var2.f2272a;
            RectF rectFM3111d = m3111d();
            if (m04Var2.m7359c(rectFM3111d)) {
                float fMo269a = m04Var2.f10296f.mo269a(rectFM3111d) * this.f3718a.f2280i;
                canvas.drawRoundRect(rectFM3111d, fMo269a, fMo269a, paint);
            } else {
                canvas.drawPath(path2, paint);
            }
        }
        if (m3112e()) {
            m04 m04Var3 = this.f3708B;
            rectF.set(m3111d());
            float strokeWidth2 = m3112e() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth2, strokeWidth2);
            if (m04Var3.m7359c(rectF)) {
                float fMo269a2 = m04Var3.f10296f.mo269a(rectF) * this.f3718a.f2280i;
                canvas.drawRoundRect(rectF, fMo269a2, fMo269a2, paint2);
            } else {
                canvas.drawPath(path, paint2);
            }
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3112e() {
        Paint.Style style = this.f3718a.f2287p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f3710D.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3113f(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f3718a.f2274c == null || color2 == (colorForState2 = this.f3718a.f2274c.getColorForState(iArr, (color2 = (paint2 = this.f3709C).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.f3718a.f2275d == null || color == (colorForState = this.f3718a.f2275d.getColorForState(iArr, (color = (paint = this.f3710D).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3114g() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f3714H;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f3715I;
        ci2 ci2Var = this.f3718a;
        ColorStateList colorStateList = ci2Var.f2276e;
        PorterDuff.Mode mode = ci2Var.f2277f;
        if (colorStateList == null || mode == null) {
            int color = this.f3709C.getColor();
            int iM3109b = m3109b(color);
            porterDuffColorFilter = iM3109b != color ? new PorterDuffColorFilter(iM3109b, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(m3109b(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.f3714H = porterDuffColorFilter;
        this.f3718a.getClass();
        this.f3715I = null;
        this.f3718a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f3714H) && Objects.equals(porterDuffColorFilter3, this.f3715I)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f3718a.f2282k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f3718a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.f3718a.getClass();
        if (this.f3718a.f2272a.m7359c(m3111d())) {
            outline.setRoundRect(getBounds(), this.f3718a.f2272a.f10295e.mo269a(m3111d()) * this.f3718a.f2280i);
            return;
        }
        RectF rectFM3111d = m3111d();
        Path path = this.f3724v;
        m3108a(rectFM3111d, path);
        if (path.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f3718a.f2278g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f3728z;
        region.set(bounds);
        RectF rectFM3111d = m3111d();
        Path path = this.f3724v;
        m3108a(rectFM3111d, path);
        Region region2 = this.f3707A;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    /* JADX INFO: renamed from: h */
    public final void m3115h() {
        ci2 ci2Var = this.f3718a;
        float f = ci2Var.f2284m + 0.0f;
        ci2Var.f2285n = (int) Math.ceil(0.75f * f);
        this.f3718a.f2286o = (int) Math.ceil(f * 0.25f);
        m3114g();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f3722e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f3718a.f2276e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f3718a.getClass();
        ColorStateList colorStateList2 = this.f3718a.f2275d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f3718a.f2274c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        ci2 ci2Var = this.f3718a;
        ci2 ci2Var2 = new ci2();
        ci2Var2.f2274c = null;
        ci2Var2.f2275d = null;
        ci2Var2.f2276e = null;
        ci2Var2.f2277f = PorterDuff.Mode.SRC_IN;
        ci2Var2.f2278g = null;
        ci2Var2.f2279h = 1.0f;
        ci2Var2.f2280i = 1.0f;
        ci2Var2.f2282k = 255;
        ci2Var2.f2283l = 0.0f;
        ci2Var2.f2284m = 0.0f;
        ci2Var2.f2285n = 0;
        ci2Var2.f2286o = 0;
        ci2Var2.f2287p = Paint.Style.FILL_AND_STROKE;
        ci2Var2.f2272a = ci2Var.f2272a;
        ci2Var2.f2273b = ci2Var.f2273b;
        ci2Var2.f2281j = ci2Var.f2281j;
        ci2Var2.f2274c = ci2Var.f2274c;
        ci2Var2.f2275d = ci2Var.f2275d;
        ci2Var2.f2277f = ci2Var.f2277f;
        ci2Var2.f2276e = ci2Var.f2276e;
        ci2Var2.f2282k = ci2Var.f2282k;
        ci2Var2.f2279h = ci2Var.f2279h;
        ci2Var2.f2286o = ci2Var.f2286o;
        ci2Var2.f2280i = ci2Var.f2280i;
        ci2Var2.f2283l = ci2Var.f2283l;
        ci2Var2.f2284m = ci2Var.f2284m;
        ci2Var2.f2285n = ci2Var.f2285n;
        ci2Var2.f2287p = ci2Var.f2287p;
        Rect rect = ci2Var.f2278g;
        if (rect != null) {
            ci2Var2.f2278g = new Rect(rect);
        }
        this.f3718a = ci2Var2;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f3722e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z = m3113f(iArr) || m3114g();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        ci2 ci2Var = this.f3718a;
        if (ci2Var.f2282k != i) {
            ci2Var.f2282k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f3718a.getClass();
        super.invalidateSelf();
    }

    @Override // p000.x04
    public final void setShapeAppearanceModel(m04 m04Var) {
        this.f3718a.f2272a = m04Var;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f3718a.f2276e = colorStateList;
        m3114g();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        ci2 ci2Var = this.f3718a;
        if (ci2Var.f2277f != mode) {
            ci2Var.f2277f = mode;
            m3114g();
            super.invalidateSelf();
        }
    }

    public di2(m04 m04Var) {
        ci2 ci2Var = new ci2();
        ci2Var.f2274c = null;
        ci2Var.f2275d = null;
        ci2Var.f2276e = null;
        ci2Var.f2277f = PorterDuff.Mode.SRC_IN;
        ci2Var.f2278g = null;
        ci2Var.f2279h = 1.0f;
        ci2Var.f2280i = 1.0f;
        ci2Var.f2282k = 255;
        ci2Var.f2283l = 0.0f;
        ci2Var.f2284m = 0.0f;
        ci2Var.f2285n = 0;
        ci2Var.f2286o = 0;
        ci2Var.f2287p = Paint.Style.FILL_AND_STROKE;
        ci2Var.f2272a = m04Var;
        ci2Var.f2273b = null;
        this(ci2Var);
    }
}
