package com.zen.music.zenmusic.liquid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.Map;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class LiquidGlassSurfaceView extends View {
    private int builtAtRevision;
    private Boolean builtForDark;
    private final Path clipPath;
    private final float density;
    private final Paint fillPaint;
    private final Paint hairlinePaint;
    private float radiusPx;
    private final RectF rect;
    private final Paint rimPaint;
    private final Paint sheenPaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiquidGlassSurfaceView(Context context, Map<String, ? extends Object> map) {
        super(context);
        context.getClass();
        float f = context.getResources().getDisplayMetrics().density;
        this.density = f;
        Object obj = map != null ? map.get("radius") : null;
        Number number = obj instanceof Number ? (Number) obj : null;
        this.radiusPx = (number != null ? number.floatValue() : 20.0f) * f;
        this.fillPaint = new Paint(1);
        this.hairlinePaint = new Paint(1);
        this.sheenPaint = new Paint(1);
        this.rimPaint = new Paint(1);
        this.clipPath = new Path();
        this.rect = new RectF();
        this.builtAtRevision = -1;
    }

    private final void buildShaders(float f, float f2) {
        ZenLiquidGlassEngine zenLiquidGlassEngine = ZenLiquidGlassEngine.INSTANCE;
        boolean dark = zenLiquidGlassEngine.getDark();
        this.builtAtRevision = zenLiquidGlassEngine.getRevision();
        this.builtForDark = Boolean.valueOf(dark);
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        this.rect.set(0.0f, 0.0f, f, f2);
        this.clipPath.reset();
        Path path = this.clipPath;
        RectF rectF = this.rect;
        float f3 = this.radiusPx;
        path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        int i = dark ? 46 : 89;
        int i2 = dark ? 18 : 40;
        Paint paint = this.fillPaint;
        int iArgb = Color.argb(i, 255, 255, 255);
        int iArgb2 = Color.argb(i2, 255, 255, 255);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f2, iArgb, iArgb2, tileMode));
        int i3 = dark ? 92 : 153;
        this.hairlinePaint.setStyle(Paint.Style.STROKE);
        this.hairlinePaint.setStrokeWidth(this.density);
        this.hairlinePaint.setShader(new LinearGradient(0.0f, 0.0f, f, 0.0f, new int[]{Color.argb(0, 255, 255, 255), Color.argb(i3, 255, 255, 255), Color.argb(0, 255, 255, 255)}, new float[]{0.0f, 0.42f, 1.0f}, tileMode));
        this.sheenPaint.setShader(new LinearGradient(0.0f, 0.0f, f, f2, new int[]{Color.argb(0, 255, 255, 255), Color.argb(dark ? 20 : 46, 255, 255, 255), Color.argb(0, 255, 255, 255)}, new float[]{0.12f, 0.42f, 0.85f}, tileMode));
        int accentArgb = zenLiquidGlassEngine.getAccentArgb();
        int i4 = dark ? 48 : 38;
        Paint paint2 = this.rimPaint;
        RectF rectF2 = this.rect;
        float f4 = rectF2.right;
        float f5 = this.radiusPx;
        paint2.setShader(new RadialGradient(f4 - f5, rectF2.bottom - f5, f5 * 1.6f, new int[]{Color.argb(i4, Color.red(accentArgb), Color.green(accentArgb), Color.blue(accentArgb)), Color.argb(0, Color.red(accentArgb), Color.green(accentArgb), Color.blue(accentArgb))}, new float[]{0.0f, 1.0f}, tileMode));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        ZenLiquidGlassEngine zenLiquidGlassEngine = ZenLiquidGlassEngine.INSTANCE;
        boolean dark = zenLiquidGlassEngine.getDark();
        if (this.builtAtRevision != zenLiquidGlassEngine.getRevision() || !nz1.m7903b(this.builtForDark, Boolean.valueOf(dark))) {
            buildShaders(getWidth(), getHeight());
        }
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        RectF rectF = this.rect;
        float f = this.radiusPx;
        canvas.drawRoundRect(rectF, f, f, this.fillPaint);
        RectF rectF2 = this.rect;
        float f2 = this.radiusPx;
        canvas.drawRoundRect(rectF2, f2, f2, this.hairlinePaint);
        int iSave = canvas.save();
        canvas.clipPath(this.clipPath);
        canvas.drawRect(this.rect, this.sheenPaint);
        RectF rectF3 = this.rect;
        float f3 = rectF3.right;
        float f4 = this.radiusPx;
        canvas.drawCircle(f3 - f4, rectF3.bottom - f4, f4 * 1.6f, this.rimPaint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        buildShaders(i, i2);
    }

    public /* synthetic */ LiquidGlassSurfaceView(Context context, Map map, int i, si0 si0Var) {
        this(context, (i & 2) != 0 ? null : map);
    }
}
