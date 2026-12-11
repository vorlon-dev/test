package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b61 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final float f1342a;

    /* JADX INFO: renamed from: b */
    public final int f1343b;

    /* JADX INFO: renamed from: c */
    public final int f1344c;

    /* JADX INFO: renamed from: d */
    public final View f1345d;

    /* JADX INFO: renamed from: e */
    public a61 f1346e;

    /* JADX INFO: renamed from: f */
    public a61 f1347f;

    /* JADX INFO: renamed from: v */
    public boolean f1348v;

    /* JADX INFO: renamed from: w */
    public int f1349w;

    /* JADX INFO: renamed from: x */
    public final int[] f1350x = new int[2];

    public b61(View view) {
        this.f1345d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1342a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1343b = tapTimeout;
        this.f1344c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m1333a() {
        a61 a61Var = this.f1347f;
        View view = this.f1345d;
        if (a61Var != null) {
            view.removeCallbacks(a61Var);
        }
        a61 a61Var2 = this.f1346e;
        if (a61Var2 != null) {
            view.removeCallbacks(a61Var2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract h24 mo1334b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1335c();

    /* JADX INFO: renamed from: d */
    public boolean mo1336d() {
        h24 h24VarMo1334b = mo1334b();
        if (h24VarMo1334b == null || !h24VarMo1334b.mo1265a()) {
            return true;
        }
        h24VarMo1334b.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        vo0 vo0VarMo1274n;
        boolean z2 = this.f1348v;
        View view2 = this.f1345d;
        if (z2) {
            h24 h24VarMo1334b = mo1334b();
            if (h24VarMo1334b != null && h24VarMo1334b.mo1265a() && (vo0VarMo1274n = h24VarMo1334b.mo1274n()) != null && vo0VarMo1274n.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f1350x;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                vo0VarMo1274n.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zM10698b = vo0VarMo1274n.m10698b(motionEventObtainNoHistory, this.f1349w);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zM10698b && z3) {
                    z = true;
                } else if (mo1336d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (mo1336d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f1349w = motionEvent.getPointerId(0);
                    if (this.f1346e == null) {
                        this.f1346e = new a61(this, 0);
                    }
                    view2.postDelayed(this.f1346e, this.f1343b);
                    if (this.f1347f == null) {
                        this.f1347f = new a61(this, 1);
                    }
                    view2.postDelayed(this.f1347f, this.f1344c);
                } else if (actionMasked2 == 1) {
                    m1333a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f1349w);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.f1342a;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            m1333a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (mo1335c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    m1333a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f1348v = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f1348v = false;
        this.f1349w = -1;
        a61 a61Var = this.f1346e;
        if (a61Var != null) {
            this.f1345d.removeCallbacks(a61Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
