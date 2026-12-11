package p000;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y40 implements x40, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: a */
    public final long f19370a = SystemClock.uptimeMillis() + 10000;

    /* JADX INFO: renamed from: b */
    public Runnable f19371b;

    /* JADX INFO: renamed from: c */
    public boolean f19372c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ d50 f19373d;

    public y40(d50 d50Var) {
        this.f19373d = d50Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m11486a(View view) {
        if (this.f19372c) {
            return;
        }
        this.f19372c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.f19371b = runnable;
        View decorView = this.f19373d.getWindow().getDecorView();
        decorView.getClass();
        if (!this.f19372c) {
            decorView.postOnAnimation(new k61(this, 13));
        } else if (nz1.m7903b(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.f19371b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f19370a) {
                this.f19372c = false;
                this.f19373d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f19371b = null;
        k91 fullyDrawnReporter = this.f19373d.getFullyDrawnReporter();
        synchronized (fullyDrawnReporter.f9026a) {
            z = fullyDrawnReporter.f9027b;
        }
        if (z) {
            this.f19372c = false;
            this.f19373d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19373d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
