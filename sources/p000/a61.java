package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a61 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f106a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ b61 f107b;

    public /* synthetic */ a61(b61 b61Var, int i) {
        this.f106a = i;
        this.f107b = b61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f106a;
        b61 b61Var = this.f107b;
        switch (i) {
            case 0:
                ViewParent parent = b61Var.f1345d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                b61Var.m1333a();
                View view = b61Var.f1345d;
                if (view.isEnabled() && !view.isLongClickable() && b61Var.mo1335c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    b61Var.f1348v = true;
                    break;
                }
                break;
        }
    }
}
