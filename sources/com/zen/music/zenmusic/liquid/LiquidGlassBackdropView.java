package com.zen.music.zenmusic.liquid;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.LinearInterpolator;
import kotlin.Unit;
import p000.C2465le;
import p000.l91;
import p000.nz1;
import p000.w72;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class LiquidGlassBackdropView extends View {
    private ValueAnimator animator;
    private final float[] blobAlpha;
    private final int[] blobColorsDark;
    private final int[] blobColorsLight;
    private final float[] blobPhase;
    private final float[] blobRadius;
    private final float[] blobSpeed;
    private long lastFrameMs;
    private boolean needsRedraw;
    private final Paint paint;
    private float phase;
    private final l91 themeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiquidGlassBackdropView(Context context) {
        super(context);
        context.getClass();
        this.paint = new Paint(1);
        this.needsRedraw = true;
        this.themeListener = new C2465le(this, 9);
        this.blobColorsDark = new int[]{-10794102, -15445141, -8766626, -13747572, -12620198};
        this.blobColorsLight = new int[]{-867122, -4204302, -3281960, -2568974, -858944};
        this.blobRadius = new float[]{0.62f, 0.55f, 0.5f, 0.58f, 0.45f};
        this.blobSpeed = new float[]{0.11f, 0.16f, 0.08f, 0.13f, 0.19f};
        this.blobPhase = new float[]{0.0f, 1.4f, 2.6f, 4.1f, 5.3f};
        this.blobAlpha = new float[]{0.55f, 0.5f, 0.45f, 0.4f, 0.35f};
    }

    private final long getFrameIntervalMs() {
        String tier = ZenLiquidGlassEngine.INSTANCE.getTier();
        return (!nz1.m7903b(tier, "high") && nz1.m7903b(tier, "mid")) ? 24L : 0L;
    }

    private final void kick() {
        stopAnim();
        startAnim();
    }

    private final void startAnim() {
        this.needsRedraw = true;
        if (nz1.m7903b(ZenLiquidGlassEngine.INSTANCE.getTier(), "low")) {
            invalidate();
            return;
        }
        stopAnim();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 6.2831855f);
        valueAnimatorOfFloat.setDuration(30000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new w72(this, 0));
        valueAnimatorOfFloat.start();
        this.animator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnim$lambda$0$0(LiquidGlassBackdropView liquidGlassBackdropView, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        liquidGlassBackdropView.phase = ((Float) animatedValue).floatValue();
        if (liquidGlassBackdropView.getFrameIntervalMs() == 0) {
            liquidGlassBackdropView.postInvalidateOnAnimation();
            return;
        }
        long jNanoTime = System.nanoTime() / 1000000;
        if (jNanoTime - liquidGlassBackdropView.lastFrameMs >= liquidGlassBackdropView.getFrameIntervalMs()) {
            liquidGlassBackdropView.lastFrameMs = jNanoTime;
            liquidGlassBackdropView.postInvalidateOnAnimation();
        }
    }

    private final void stopAnim() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit themeListener$lambda$0(LiquidGlassBackdropView liquidGlassBackdropView) {
        liquidGlassBackdropView.needsRedraw = true;
        liquidGlassBackdropView.kick();
        return Unit.INSTANCE;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ZenLiquidGlassEngine.INSTANCE.addListener(this.themeListener);
        startAnim();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ZenLiquidGlassEngine.INSTANCE.removeListener(this.themeListener);
        stopAnim();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        boolean dark = ZenLiquidGlassEngine.INSTANCE.getDark();
        Canvas canvas2 = canvas;
        canvas2.drawColor(dark ? -16316660 : -723461);
        int[] iArr = dark ? this.blobColorsDark : this.blobColorsLight;
        float width = getWidth();
        float height = getHeight();
        float fMax = Math.max(width, height);
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            float fCos = ((((float) Math.cos((this.phase * this.blobSpeed[i] * 6.0f) + this.blobPhase[i])) * 0.36f) + 0.5f) * width;
            float fSin = ((((float) Math.sin((this.blobPhase[i] * 1.7f) + (this.phase * this.blobSpeed[i] * 4.5f))) * 0.34f) + 0.5f) * height;
            float f = fMax * this.blobRadius[i];
            float[] fArr = this.blobAlpha;
            int i2 = (int) ((dark ? fArr[i] : fArr[i] * 0.9f) * 255.0f);
            int i3 = iArr[i];
            this.paint.setShader(new RadialGradient(fCos, fSin, f, new int[]{Color.argb(i2, Color.red(i3), Color.green(i3), Color.blue(i3)), Color.argb(0, Color.red(i3), Color.green(i3), Color.blue(i3))}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            canvas2.drawRect(0.0f, 0.0f, width, height, this.paint);
            i++;
            canvas2 = canvas;
        }
        int accentArgb = ZenLiquidGlassEngine.INSTANCE.getAccentArgb();
        this.paint.setShader(new RadialGradient(((((float) Math.cos((this.phase * 0.54f) + 2.2f)) * 0.3f) + 0.5f) * width, ((((float) Math.sin((this.phase * 0.54f) + 3.4f)) * 0.3f) + 0.5f) * height, fMax * 0.4f, new int[]{Color.argb((int) ((dark ? 0.34f : 0.3f) * 255.0f), Color.red(accentArgb), Color.green(accentArgb), Color.blue(accentArgb)), Color.argb(0, Color.red(accentArgb), Color.green(accentArgb), Color.blue(accentArgb))}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, width, height, this.paint);
        this.paint.setShader(null);
        this.needsRedraw = false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            startAnim();
        } else {
            stopAnim();
        }
    }
}
