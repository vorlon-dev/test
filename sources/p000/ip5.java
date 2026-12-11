package p000;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ip5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f7461a;

    /* JADX INFO: renamed from: b */
    public final long f7462b;

    /* JADX INFO: renamed from: c */
    public final boolean f7463c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ qp5 f7464d;

    public ip5(qp5 qp5Var, boolean z) {
        Objects.requireNonNull(qp5Var);
        this.f7464d = qp5Var;
        this.f7461a = System.currentTimeMillis();
        this.f7462b = SystemClock.elapsedRealtime();
        this.f7463c = z;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1197a();

    @Override // java.lang.Runnable
    public final void run() {
        qp5 qp5Var = this.f7464d;
        if (qp5Var.f14315e) {
            mo5729b();
            return;
        }
        try {
            mo1197a();
        } catch (Exception e) {
            qp5Var.m9314b(e, false, this.f7463c);
            mo5729b();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo5729b() {
    }
}
