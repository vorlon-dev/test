package p000;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.OverScroller;
import android.widget.RelativeLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lo0 extends RelativeLayout {
    public static final C2480a Companion = new C2480a(null);

    /* JADX INFO: renamed from: e */
    public static final int f10098e;

    /* JADX INFO: renamed from: f */
    public static final int f10099f;

    /* JADX INFO: renamed from: a */
    public mo0 f10100a;

    /* JADX INFO: renamed from: b */
    public final fs4 f10101b;

    /* JADX INFO: renamed from: c */
    public boolean f10102c;

    /* JADX INFO: renamed from: d */
    public C2481b f10103d;

    static {
        ct4.f3260a.getClass();
        f10098e = ct4.m2790a(28);
        f10099f = ct4.m2790a(64);
    }

    public lo0(Context context) {
        super(context);
        setClipChildren(false);
        this.f10101b = new fs4(getContext(), this, new no0(this));
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        fs4 fs4Var = this.f10101b;
        fs4Var.getClass();
        OverScroller overScroller = fs4Var.f5379o;
        if (fs4Var.f5365a == 2) {
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - fs4Var.f5381q.getLeft();
            int top = currY - fs4Var.f5381q.getTop();
            if (left != 0) {
                View view = fs4Var.f5381q;
                WeakHashMap weakHashMap = cs4.f3237a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = fs4Var.f5381q;
                WeakHashMap weakHashMap2 = cs4.f3237a;
                view2.offsetTopAndBottom(top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                fs4Var.f5383s.post(fs4Var.f5384t);
            }
        }
        if (fs4Var.f5365a == 2) {
            WeakHashMap weakHashMap3 = cs4.f3237a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        mo0 mo0Var;
        mo0 mo0Var2;
        mo0 mo0Var3;
        int i;
        motionEvent.getClass();
        if (this.f10102c) {
            return true;
        }
        int action = motionEvent.getAction();
        if ((action == 0 || action == 5) && (mo0Var = this.f10100a) != null) {
            ((cu1) mo0Var).f3264a.f17182p = false;
        }
        fs4 fs4Var = this.f10101b;
        fs4Var.getClass();
        no0 no0Var = fs4Var.f5380p;
        lo0 lo0Var = no0Var.f11286n;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            fs4Var.m3872a();
        }
        if (fs4Var.f5375k == null) {
            fs4Var.f5375k = VelocityTracker.obtain();
        }
        fs4Var.f5375k.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM3875d = fs4Var.m3875d((int) x, (int) y);
            fs4Var.m3879h(x, y, pointerId);
            fs4Var.m3882k(viewM3875d, pointerId);
            int i2 = fs4Var.f5371g[pointerId];
            return false;
        }
        if (actionMasked == 1) {
            if (fs4Var.f5365a == 1) {
                fs4Var.m3878g();
            }
            fs4Var.m3872a();
            return false;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (fs4Var.f5365a == 1) {
                    fs4Var.m3874c(0.0f);
                }
                fs4Var.m3872a();
                return false;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                fs4Var.m3879h(x2, y2, pointerId2);
                if (fs4Var.f5365a == 0) {
                    fs4Var.m3882k(fs4Var.m3875d((int) x2, (int) y2), pointerId2);
                    int i3 = fs4Var.f5371g[pointerId2];
                    return false;
                }
                int i4 = (int) x2;
                int i5 = (int) y2;
                View view = fs4Var.f5381q;
                if (view != null && i4 >= view.getLeft() && i4 < view.getRight() && i5 >= view.getTop() && i5 < view.getBottom()) {
                    fs4Var.m3882k(fs4Var.f5381q, pointerId2);
                    return false;
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (fs4Var.f5365a == 1 && pointerId3 == fs4Var.f5366b) {
                    int pointerCount = motionEvent.getPointerCount();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= pointerCount) {
                            i = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i6);
                        if (pointerId4 != fs4Var.f5366b) {
                            View viewM3875d2 = fs4Var.m3875d((int) motionEvent.getX(i6), (int) motionEvent.getY(i6));
                            View view2 = fs4Var.f5381q;
                            if (viewM3875d2 == view2 && fs4Var.m3882k(view2, pointerId4)) {
                                i = fs4Var.f5366b;
                                break;
                            }
                        }
                        i6++;
                    }
                    if (i == -1) {
                        fs4Var.m3878g();
                    }
                }
                float[] fArr = fs4Var.f5367c;
                if (fArr != null) {
                    int i7 = fs4Var.f5374j;
                    int i8 = 1 << pointerId3;
                    if ((i7 & i8) != 0) {
                        fArr[pointerId3] = 0.0f;
                        fs4Var.f5368d[pointerId3] = 0.0f;
                        fs4Var.f5369e[pointerId3] = 0.0f;
                        fs4Var.f5370f[pointerId3] = 0.0f;
                        fs4Var.f5371g[pointerId3] = 0;
                        fs4Var.f5372h[pointerId3] = 0;
                        fs4Var.f5373i[pointerId3] = 0;
                        fs4Var.f5374j = (~i8) & i7;
                        return false;
                    }
                }
            }
        } else {
            if (fs4Var.f5365a != 1) {
                int pointerCount2 = motionEvent.getPointerCount();
                for (int i9 = 0; i9 < pointerCount2; i9++) {
                    int pointerId5 = motionEvent.getPointerId(i9);
                    if (fs4Var.m3877f(pointerId5)) {
                        float x3 = motionEvent.getX(i9);
                        float y3 = motionEvent.getY(i9);
                        float f = x3 - fs4Var.f5367c[pointerId5];
                        float f2 = y3 - fs4Var.f5368d[pointerId5];
                        Math.abs(f);
                        Math.abs(f2);
                        int i10 = fs4Var.f5371g[pointerId5];
                        Math.abs(f2);
                        Math.abs(f);
                        int i11 = fs4Var.f5371g[pointerId5];
                        Math.abs(f);
                        Math.abs(f2);
                        int i12 = fs4Var.f5371g[pointerId5];
                        Math.abs(f2);
                        Math.abs(f);
                        int i13 = fs4Var.f5371g[pointerId5];
                        if (fs4Var.f5365a == 1) {
                            break;
                        }
                        fs4Var.m3875d((int) x3, (int) y3);
                    }
                }
                fs4Var.m3880i(motionEvent);
                return false;
            }
            if (fs4Var.m3877f(fs4Var.f5366b)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(fs4Var.f5366b);
                float x4 = motionEvent.getX(iFindPointerIndex);
                float y4 = motionEvent.getY(iFindPointerIndex);
                float[] fArr2 = fs4Var.f5369e;
                int i14 = fs4Var.f5366b;
                int i15 = (int) (x4 - fArr2[i14]);
                int i16 = (int) (y4 - fs4Var.f5370f[i14]);
                fs4Var.f5381q.getLeft();
                int top = fs4Var.f5381q.getTop() + i16;
                int left = fs4Var.f5381q.getLeft();
                int top2 = fs4Var.f5381q.getTop();
                if (i15 != 0) {
                    fs4Var.f5381q.getClass();
                    C2481b c2481b = lo0Var.f10103d;
                    c2481b.getClass();
                    int i17 = c2481b.f10107d;
                    View view3 = fs4Var.f5381q;
                    int i18 = i17 - left;
                    WeakHashMap weakHashMap = cs4.f3237a;
                    view3.offsetLeftAndRight(i18);
                }
                if (i16 != 0) {
                    fs4Var.f5381q.getClass();
                    C2481b c2481b2 = lo0Var.f10103d;
                    c2481b2.getClass();
                    if (c2481b2.f10110g) {
                        C2481b c2481b3 = lo0Var.f10103d;
                        c2481b3.getClass();
                        top = c2481b3.f10105b;
                    } else {
                        no0Var.f11285m = top;
                        C2481b c2481b4 = lo0Var.f10103d;
                        c2481b4.getClass();
                        int i19 = c2481b4.f10109f;
                        C2481b c2481b5 = lo0Var.f10103d;
                        if (i19 == 1) {
                            c2481b5.getClass();
                            if (top >= c2481b5.f10106c && (mo0Var3 = lo0Var.f10100a) != null) {
                                ((cu1) mo0Var3).f3264a.f17182p = true;
                            }
                            C2481b c2481b6 = lo0Var.f10103d;
                            c2481b6.getClass();
                            if (top < c2481b6.f10105b) {
                                C2481b c2481b7 = lo0Var.f10103d;
                                c2481b7.getClass();
                                top = c2481b7.f10105b;
                            }
                        } else {
                            c2481b5.getClass();
                            if (top <= c2481b5.f10106c && (mo0Var2 = lo0Var.f10100a) != null) {
                                ((cu1) mo0Var2).f3264a.f17182p = true;
                            }
                            C2481b c2481b8 = lo0Var.f10103d;
                            c2481b8.getClass();
                            if (top > c2481b8.f10105b) {
                                C2481b c2481b9 = lo0Var.f10103d;
                                c2481b9.getClass();
                                top = c2481b9.f10105b;
                            }
                        }
                    }
                    WeakHashMap weakHashMap2 = cs4.f3237a;
                    fs4Var.f5381q.offsetTopAndBottom(top - top2);
                }
                fs4Var.m3880i(motionEvent);
                return false;
            }
        }
        return false;
    }

    public final void setListener(mo0 mo0Var) {
        this.f10100a = mo0Var;
    }

    public final void setParams(C2481b c2481b) {
        c2481b.getClass();
        this.f10103d = c2481b;
        c2481b.f10112i = ((Resources.getSystem().getDisplayMetrics().heightPixels - c2481b.f10108e) - c2481b.f10104a) + c2481b.f10108e + c2481b.f10104a + f10099f;
        ct4.f3260a.getClass();
        int iM2790a = ct4.m2790a(3000);
        c2481b.f10111h = iM2790a;
        int i = c2481b.f10109f;
        int i2 = c2481b.f10108e;
        if (i != 0) {
            c2481b.f10113j = (c2481b.f10105b * 2) + (i2 / 3);
        } else {
            int i3 = (-i2) - f10098e;
            c2481b.f10112i = i3;
            c2481b.f10111h = -iM2790a;
            c2481b.f10113j = i3 / 3;
        }
    }

    /* JADX INFO: renamed from: lo0$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2481b {
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: a */
        public int f10104a;

        /* JADX INFO: renamed from: b */
        public int f10105b;

        /* JADX INFO: renamed from: c */
        public int f10106c;

        /* JADX INFO: renamed from: d */
        public int f10107d;

        /* JADX INFO: renamed from: e */
        public int f10108e;

        /* JADX INFO: renamed from: f */
        public int f10109f;

        /* JADX INFO: renamed from: g */
        public boolean f10110g;

        /* JADX INFO: renamed from: h */
        public int f10111h;

        /* JADX INFO: renamed from: i */
        public int f10112i;

        /* JADX INFO: renamed from: j */
        public int f10113j;

        /* JADX INFO: renamed from: lo0$b$a */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class a {
            public /* synthetic */ a(si0 si0Var) {
                this();
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: lo0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2480a {
        public /* synthetic */ C2480a(si0 si0Var) {
            this();
        }

        private C2480a() {
        }
    }
}
