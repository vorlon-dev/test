package p000;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q82 implements View.OnTouchListener {

    /* JADX INFO: renamed from: G */
    public static final int f13967G = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: A */
    public boolean f13968A;

    /* JADX INFO: renamed from: B */
    public boolean f13969B;

    /* JADX INFO: renamed from: C */
    public boolean f13970C;

    /* JADX INFO: renamed from: D */
    public boolean f13971D;

    /* JADX INFO: renamed from: E */
    public boolean f13972E;

    /* JADX INFO: renamed from: F */
    public final vo0 f13973F;

    /* JADX INFO: renamed from: a */
    public final C3048yi f13974a;

    /* JADX INFO: renamed from: b */
    public final AccelerateInterpolator f13975b;

    /* JADX INFO: renamed from: c */
    public final vo0 f13976c;

    /* JADX INFO: renamed from: d */
    public RunnableC0022af f13977d;

    /* JADX INFO: renamed from: e */
    public final float[] f13978e;

    /* JADX INFO: renamed from: f */
    public final float[] f13979f;

    /* JADX INFO: renamed from: v */
    public final int f13980v;

    /* JADX INFO: renamed from: w */
    public final int f13981w;

    /* JADX INFO: renamed from: x */
    public final float[] f13982x;

    /* JADX INFO: renamed from: y */
    public final float[] f13983y;

    /* JADX INFO: renamed from: z */
    public final float[] f13984z;

    public q82(vo0 vo0Var) {
        C3048yi c3048yi = new C3048yi();
        c3048yi.f19693e = Long.MIN_VALUE;
        c3048yi.f19695g = -1L;
        c3048yi.f19694f = 0L;
        this.f13974a = c3048yi;
        this.f13975b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f13978e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f13979f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f13982x = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f13983y = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f13984z = fArr5;
        this.f13976c = vo0Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.f13980v = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f13981w = f13967G;
        c3048yi.f19689a = 500;
        c3048yi.f19690b = 500;
        this.f13973F = vo0Var;
    }

    /* JADX INFO: renamed from: b */
    public static float m9161b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX INFO: renamed from: a */
    public final float m9162a(int i, float f, float f2, float f3) {
        float fM9161b;
        float interpolation;
        float fM9161b2 = m9161b(this.f13978e[i] * f2, 0.0f, this.f13979f[i]);
        float fM9163c = m9163c(f2 - f, fM9161b2) - m9163c(f, fM9161b2);
        AccelerateInterpolator accelerateInterpolator = this.f13975b;
        if (fM9163c >= 0.0f) {
            if (fM9163c > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fM9163c);
            } else {
                fM9161b = 0.0f;
            }
            if (fM9161b == 0.0f) {
                return 0.0f;
            }
            float f4 = this.f13982x[i];
            float f5 = this.f13983y[i];
            float f6 = this.f13984z[i];
            float f7 = f4 * f3;
            return fM9161b > 0.0f ? m9161b(fM9161b * f7, f5, f6) : -m9161b((-fM9161b) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fM9163c);
        fM9161b = m9161b(interpolation, -1.0f, 1.0f);
        if (fM9161b == 0.0f) {
            return 0.0f;
        }
        float f8 = this.f13982x[i];
        float f9 = this.f13983y[i];
        float f10 = this.f13984z[i];
        float f11 = f8 * f3;
        if (fM9161b > 0.0f) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m9163c(float f, float f2) {
        if (f2 != 0.0f) {
            int i = this.f13980v;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.f13971D && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m9164d() {
        int i = 0;
        if (this.f13969B) {
            this.f13971D = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C3048yi c3048yi = this.f13974a;
        int i2 = (int) (jCurrentAnimationTimeMillis - c3048yi.f19693e);
        int i3 = c3048yi.f19690b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        c3048yi.f19697i = i;
        c3048yi.f19696h = c3048yi.m11628a(jCurrentAnimationTimeMillis);
        c3048yi.f19695g = jCurrentAnimationTimeMillis;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9165e() {
        vo0 vo0Var;
        int count;
        C3048yi c3048yi = this.f13974a;
        float f = c3048yi.f19692d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(c3048yi.f19691c);
        if (iAbs != 0 && (count = (vo0Var = this.f13973F).getCount()) != 0) {
            int childCount = vo0Var.getChildCount();
            int firstVisiblePosition = vo0Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && vo0Var.getChildAt(0).getTop() >= 0)) : !(i >= count && vo0Var.getChildAt(childCount - 1).getBottom() <= vo0Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f13972E
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7c
        L17:
            r7.m9164d()
            return r1
        L1b:
            r7.f13970C = r2
            r7.f13968A = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            vo0 r4 = r7.f13976c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.m9162a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.m9162a(r2, r9, r8, r3)
            yi r9 = r7.f13974a
            r9.f19691c = r0
            r9.f19692d = r8
            boolean r8 = r7.f13971D
            if (r8 != 0) goto L7c
            boolean r8 = r7.m9165e()
            if (r8 == 0) goto L7c
            af r8 = r7.f13977d
            if (r8 != 0) goto L60
            af r8 = new af
            r8.<init>(r7, r2)
            r7.f13977d = r8
        L60:
            r7.f13971D = r2
            r7.f13969B = r2
            boolean r8 = r7.f13968A
            if (r8 != 0) goto L75
            int r8 = r7.f13981w
            if (r8 <= 0) goto L75
            af r9 = r7.f13977d
            long r5 = (long) r8
            java.util.WeakHashMap r8 = p000.cs4.f3237a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7a
        L75:
            af r8 = r7.f13977d
            r8.run()
        L7a:
            r7.f13968A = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.q82.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
