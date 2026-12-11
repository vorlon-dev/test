package p000;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b56 implements f56 {

    /* JADX INFO: renamed from: d */
    public static boolean f1337d;

    /* JADX INFO: renamed from: a */
    public final x94 f1338a;

    /* JADX INFO: renamed from: b */
    public final int f1339b;

    /* JADX INFO: renamed from: c */
    public final if1 f1340c;

    public b56(x94 x94Var) {
        if1 if1Var = if1.f7171c;
        this.f1338a = x94Var;
        this.f1339b = Math.max(5, 10);
        this.f1340c = if1Var;
    }

    @Override // p000.f56
    public final void zza() {
        synchronized (b56.class) {
            try {
                if (!f1337d) {
                    k35 k35Var = new k35(this, 12);
                    long j = this.f1339b;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    um2 um2Var = (um2) this.f1338a.get();
                    vy5 vy5Var = new vy5(this, k35Var, um2Var, j);
                    um2Var.getClass();
                    ql4 ql4Var = new ql4(Executors.callable(vy5Var, null));
                    sm2 sm2Var = new sm2(ql4Var, um2Var.f17078b.schedule(ql4Var, j, timeUnit));
                    sm2Var.mo2193a(new k35(sm2Var, 10), vm0.f17763a);
                    f1337d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
