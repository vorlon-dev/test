package p000;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xj5 {

    /* JADX INFO: renamed from: d */
    public static volatile pm2 f19027d;

    /* JADX INFO: renamed from: a */
    public final nv5 f19028a;

    /* JADX INFO: renamed from: b */
    public final eo3 f19029b;

    /* JADX INFO: renamed from: c */
    public volatile long f19030c;

    public xj5(nv5 nv5Var) {
        lh0.m7228k(nv5Var);
        this.f19028a = nv5Var;
        this.f19029b = new eo3(this, nv5Var, 19, false);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo3971a();

    /* JADX INFO: renamed from: b */
    public final void m11325b(long j) {
        m11326c();
        if (j >= 0) {
            nv5 nv5Var = this.f19028a;
            nv5Var.mo2088e().getClass();
            this.f19030c = System.currentTimeMillis();
            if (m11327d().postDelayed(this.f19029b, j)) {
                return;
            }
            nv5Var.mo2082b().f3248f.m12036b(Long.valueOf(j), "Failed to schedule delayed post. time");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11326c() {
        this.f19030c = 0L;
        m11327d().removeCallbacks(this.f19029b);
    }

    /* JADX INFO: renamed from: d */
    public final Handler m11327d() {
        pm2 pm2Var;
        if (f19027d != null) {
            return f19027d;
        }
        synchronized (xj5.class) {
            try {
                if (f19027d == null) {
                    f19027d = new pm2(this.f19028a.mo2086d().getMainLooper(), 2);
                }
                pm2Var = f19027d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pm2Var;
    }
}
