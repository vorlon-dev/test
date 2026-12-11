package p000;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fs4 {

    /* JADX INFO: renamed from: u */
    public static final es4 f5364u = new es4();

    /* JADX INFO: renamed from: a */
    public int f5365a;

    /* JADX INFO: renamed from: c */
    public float[] f5367c;

    /* JADX INFO: renamed from: d */
    public float[] f5368d;

    /* JADX INFO: renamed from: e */
    public float[] f5369e;

    /* JADX INFO: renamed from: f */
    public float[] f5370f;

    /* JADX INFO: renamed from: g */
    public int[] f5371g;

    /* JADX INFO: renamed from: h */
    public int[] f5372h;

    /* JADX INFO: renamed from: i */
    public int[] f5373i;

    /* JADX INFO: renamed from: j */
    public int f5374j;

    /* JADX INFO: renamed from: k */
    public VelocityTracker f5375k;

    /* JADX INFO: renamed from: l */
    public final float f5376l;

    /* JADX INFO: renamed from: m */
    public final float f5377m;

    /* JADX INFO: renamed from: n */
    public final int f5378n;

    /* JADX INFO: renamed from: o */
    public final OverScroller f5379o;

    /* JADX INFO: renamed from: p */
    public final no0 f5380p;

    /* JADX INFO: renamed from: q */
    public View f5381q;

    /* JADX INFO: renamed from: r */
    public boolean f5382r;

    /* JADX INFO: renamed from: s */
    public final lo0 f5383s;

    /* JADX INFO: renamed from: b */
    public int f5366b = -1;

    /* JADX INFO: renamed from: t */
    public final RunnableC0022af f5384t = new RunnableC0022af(this, 25);

    public fs4(Context context, lo0 lo0Var, no0 no0Var) {
        this.f5383s = lo0Var;
        this.f5380p = no0Var;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5378n = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        viewConfiguration.getScaledTouchSlop();
        this.f5376l = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f5377m = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5379o = new OverScroller(context, f5364u);
    }

    /* JADX INFO: renamed from: a */
    public final void m3872a() {
        this.f5366b = -1;
        float[] fArr = this.f5367c;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f5368d, 0.0f);
            Arrays.fill(this.f5369e, 0.0f);
            Arrays.fill(this.f5370f, 0.0f);
            Arrays.fill(this.f5371g, 0);
            Arrays.fill(this.f5372h, 0);
            Arrays.fill(this.f5373i, 0);
            this.f5374j = 0;
        }
        VelocityTracker velocityTracker = this.f5375k;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5375k = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m3873b(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.f5383s.getWidth();
        float f = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i) / width) - 0.5f) * 0.47123894f)) * f) + f;
        int iAbs = Math.abs(i2);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    /* JADX WARN: Code duplicated, block: B:24:0x008e  */
    /* JADX INFO: renamed from: c */
    public final void m3874c(float f) {
        mo0 mo0Var;
        nu4 nu4Var;
        mo0 mo0Var2;
        nu4 nu4Var2;
        this.f5382r = true;
        this.f5381q.getClass();
        no0 no0Var = this.f5380p;
        lo0 lo0Var = no0Var.f11286n;
        lo0.C2481b c2481b = lo0Var.f10103d;
        c2481b.getClass();
        int i = c2481b.f10105b;
        if (!lo0Var.f10102c) {
            lo0.C2481b c2481b2 = lo0Var.f10103d;
            c2481b2.getClass();
            int i2 = c2481b2.f10109f;
            int i3 = no0Var.f11285m;
            lo0.C2481b c2481b3 = lo0Var.f10103d;
            if (i2 == 1) {
                c2481b3.getClass();
                if (i3 <= c2481b3.f10113j) {
                    lo0.C2481b c2481b4 = lo0Var.f10103d;
                    c2481b4.getClass();
                    if (f > c2481b4.f10111h) {
                        lo0.C2481b c2481b5 = lo0Var.f10103d;
                        c2481b5.getClass();
                        i = c2481b5.f10112i;
                        lo0Var.f10102c = true;
                        mo0Var2 = lo0Var.f10100a;
                        if (mo0Var2 != null) {
                            ut1 ut1Var = ((cu1) mo0Var2).f3264a;
                            nu4Var2 = ut1Var.f17185s;
                            if (nu4Var2 != null) {
                                ju4 ju4Var = nu4Var2.f11403b;
                                ((wj1) ju4Var.f8719d).m9398a(new uj1(ju4Var.f8716a));
                            }
                            xd4.m11264f(true, new bu1(ut1Var, null));
                        }
                    }
                } else {
                    lo0.C2481b c2481b6 = lo0Var.f10103d;
                    c2481b6.getClass();
                    i = c2481b6.f10112i;
                    lo0Var.f10102c = true;
                    mo0Var2 = lo0Var.f10100a;
                    if (mo0Var2 != null) {
                        ut1 ut1Var2 = ((cu1) mo0Var2).f3264a;
                        nu4Var2 = ut1Var2.f17185s;
                        if (nu4Var2 != null) {
                            ju4 ju4Var2 = nu4Var2.f11403b;
                            ((wj1) ju4Var2.f8719d).m9398a(new uj1(ju4Var2.f8716a));
                        }
                        xd4.m11264f(true, new bu1(ut1Var2, null));
                    }
                }
            } else {
                c2481b3.getClass();
                if (i3 >= c2481b3.f10113j) {
                    lo0.C2481b c2481b7 = lo0Var.f10103d;
                    c2481b7.getClass();
                    if (f < c2481b7.f10111h) {
                        lo0.C2481b c2481b8 = lo0Var.f10103d;
                        c2481b8.getClass();
                        i = c2481b8.f10112i;
                        lo0Var.f10102c = true;
                        mo0Var = lo0Var.f10100a;
                        if (mo0Var != null) {
                            ut1 ut1Var3 = ((cu1) mo0Var).f3264a;
                            nu4Var = ut1Var3.f17185s;
                            if (nu4Var != null) {
                                ju4 ju4Var3 = nu4Var.f11403b;
                                ((wj1) ju4Var3.f8719d).m9398a(new uj1(ju4Var3.f8716a));
                            }
                            xd4.m11264f(true, new bu1(ut1Var3, null));
                        }
                    }
                } else {
                    lo0.C2481b c2481b9 = lo0Var.f10103d;
                    c2481b9.getClass();
                    i = c2481b9.f10112i;
                    lo0Var.f10102c = true;
                    mo0Var = lo0Var.f10100a;
                    if (mo0Var != null) {
                        ut1 ut1Var4 = ((cu1) mo0Var).f3264a;
                        nu4Var = ut1Var4.f17185s;
                        if (nu4Var != null) {
                            ju4 ju4Var4 = nu4Var.f11403b;
                            ((wj1) ju4Var4.f8719d).m9398a(new uj1(ju4Var4.f8716a));
                        }
                        xd4.m11264f(true, new bu1(ut1Var4, null));
                    }
                }
            }
        }
        fs4 fs4Var = lo0Var.f10101b;
        fs4Var.getClass();
        lo0.C2481b c2481b10 = lo0Var.f10103d;
        c2481b10.getClass();
        int i4 = c2481b10.f10107d;
        if (!fs4Var.f5382r) {
            C0522cg.m1953m("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
            return;
        }
        if (fs4Var.m3876e(i4, i, (int) fs4Var.f5375k.getXVelocity(fs4Var.f5366b), (int) fs4Var.f5375k.getYVelocity(fs4Var.f5366b))) {
            WeakHashMap weakHashMap = cs4.f3237a;
            lo0Var.postInvalidateOnAnimation();
        }
        this.f5382r = false;
        if (this.f5365a == 1) {
            m3881j(0);
        }
    }

    /* JADX INFO: renamed from: d */
    public final View m3875d(int i, int i2) {
        lo0 lo0Var = this.f5383s;
        for (int childCount = lo0Var.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = lo0Var.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3876e(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.f5381q.getLeft();
        int top = this.f5381q.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        OverScroller overScroller = this.f5379o;
        if (i5 == 0 && i6 == 0) {
            overScroller.abortAnimation();
            m3881j(0);
            return false;
        }
        int i7 = (int) this.f5377m;
        int i8 = (int) this.f5376l;
        int iAbs = Math.abs(i3);
        if (iAbs < i7) {
            i3 = 0;
        } else if (iAbs > i8) {
            i3 = i3 > 0 ? i8 : -i8;
        }
        int iAbs2 = Math.abs(i4);
        if (iAbs2 < i7) {
            i4 = 0;
        } else if (iAbs2 > i8) {
            i4 = i4 > 0 ? i8 : -i8;
        }
        int iAbs3 = Math.abs(i5);
        int iAbs4 = Math.abs(i6);
        int iAbs5 = Math.abs(i3);
        int iAbs6 = Math.abs(i4);
        int i9 = iAbs5 + iAbs6;
        int i10 = iAbs3 + iAbs4;
        if (i3 != 0) {
            f = iAbs5;
            f2 = i9;
        } else {
            f = iAbs3;
            f2 = i10;
        }
        float f5 = f / f2;
        if (i4 != 0) {
            f3 = iAbs6;
            f4 = i9;
        } else {
            f3 = iAbs4;
            f4 = i10;
        }
        overScroller.startScroll(left, top, i5, i6, (int) ((m3873b(i6, i4, 0) * (f3 / f4)) + (m3873b(i5, i3, 0) * f5)));
        m3881j(2);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3877f(int i) {
        if ((this.f5374j & (1 << i)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m3878g() {
        VelocityTracker velocityTracker = this.f5375k;
        float f = this.f5376l;
        velocityTracker.computeCurrentVelocity(1000, f);
        Math.abs(this.f5375k.getXVelocity(this.f5366b));
        float yVelocity = this.f5375k.getYVelocity(this.f5366b);
        float fAbs = Math.abs(yVelocity);
        if (fAbs < this.f5377m) {
            f = 0.0f;
        } else if (fAbs <= f) {
            f = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f = -f;
        }
        m3874c(f);
    }

    /* JADX INFO: renamed from: h */
    public final void m3879h(float f, float f2, int i) {
        float[] fArr = this.f5367c;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f5368d;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f5369e;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f5370f;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f5371g;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f5372h;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f5373i;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f5367c = fArr2;
            this.f5368d = fArr3;
            this.f5369e = fArr4;
            this.f5370f = fArr5;
            this.f5371g = iArr;
            this.f5372h = iArr2;
            this.f5373i = iArr3;
        }
        float[] fArr9 = this.f5367c;
        this.f5369e[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.f5368d;
        this.f5370f[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this.f5371g;
        int i3 = (int) f;
        int i4 = (int) f2;
        lo0 lo0Var = this.f5383s;
        int left = lo0Var.getLeft();
        int i5 = this.f5378n;
        int i6 = i3 < left + i5 ? 1 : 0;
        if (i4 < lo0Var.getTop() + i5) {
            i6 |= 4;
        }
        if (i3 > lo0Var.getRight() - i5) {
            i6 |= 2;
        }
        if (i4 > lo0Var.getBottom() - i5) {
            i6 |= 8;
        }
        iArr7[i] = i6;
        this.f5374j |= 1 << i;
    }

    /* JADX INFO: renamed from: i */
    public final void m3880i(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m3877f(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f5369e[pointerId] = x;
                this.f5370f[pointerId] = y;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3881j(int i) {
        this.f5383s.removeCallbacks(this.f5384t);
        if (this.f5365a != i) {
            this.f5365a = i;
            if (i == 0) {
                this.f5381q = null;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3882k(View view, int i) {
        if (view == this.f5381q && this.f5366b == i) {
            return true;
        }
        if (view != null) {
            this.f5366b = i;
            ViewParent parent = view.getParent();
            lo0 lo0Var = this.f5383s;
            if (parent == lo0Var) {
                this.f5381q = view;
                this.f5366b = i;
                m3881j(1);
                return true;
            }
            a34.m142o(lo0Var, ")", "captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
        }
        return false;
    }
}
