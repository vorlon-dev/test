package p000;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f06 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4721a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zq5 f4722b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ r06 f4723c;

    public /* synthetic */ f06(r06 r06Var, zq5 zq5Var, int i) {
        this.f4721a = i;
        this.f4722b = zq5Var;
        this.f4723c = r06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4721a) {
            case 0:
                r06 r06Var = this.f4723c;
                synchronized (r06Var) {
                    try {
                        r06Var.f14506a = false;
                        a16 a16Var = r06Var.f14508c;
                        if (!a16Var.m107f0()) {
                            cs5 cs5Var = ((gu5) a16Var.f19021a).f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3244C.m12035a("Connected to service");
                            zq5 zq5Var = this.f4722b;
                            a16Var.mo1242N();
                            a16Var.f29d = zq5Var;
                            a16Var.m103b0();
                            a16Var.m105d0();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                r06 r06Var2 = this.f4723c;
                synchronized (r06Var2) {
                    try {
                        r06Var2.f14506a = false;
                        a16 a16Var2 = r06Var2.f14508c;
                        if (!a16Var2.m107f0()) {
                            cs5 cs5Var2 = ((gu5) a16Var2.f19021a).f6170f;
                            gu5.m4323m(cs5Var2);
                            cs5Var2.f3243B.m12035a("Connected to remote service");
                            zq5 zq5Var2 = this.f4722b;
                            a16Var2.mo1242N();
                            a16Var2.f29d = zq5Var2;
                            a16Var2.m103b0();
                            a16Var2.m105d0();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                a16 a16Var3 = this.f4723c.f14508c;
                ScheduledExecutorService scheduledExecutorService = a16Var3.f32v;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    a16Var3.f32v = null;
                    return;
                }
                return;
        }
    }
}
