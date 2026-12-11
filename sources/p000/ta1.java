package p000;

import android.os.Binder;
import android.os.Process;
import com.google.android.gms.measurement.internal.C0538b;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ta1 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15990a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15991b;

    public ta1(iv5 iv5Var, rk5 rk5Var, String str) {
        this.f15990a = 3;
        this.f15991b = iv5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        switch (this.f15990a) {
            case 0:
                ((k61) this.f15991b).run();
                return null;
            case 1:
                RunnableC1386ef runnableC1386ef = (RunnableC1386ef) this.f15991b;
                runnableC1386ef.f4291e.set(true);
                try {
                    Process.setThreadPriority(10);
                    runnableC1386ef.m3375a();
                    Binder.flushPendingCommands();
                    runnableC1386ef.m3376b(null);
                    return null;
                } catch (Throwable th) {
                    try {
                        runnableC1386ef.f4290d.set(true);
                        throw th;
                    } catch (Throwable th2) {
                        runnableC1386ef.m3376b(null);
                        throw th2;
                    }
                }
            case 2:
                return new mw5(((pt5) this.f15991b).f13670A);
            case 3:
                iv5 iv5Var = (iv5) this.f15991b;
                iv5Var.f7556a.m2076W();
                ls5 ls5Var = iv5Var.f7556a.f2490w;
                C0538b.m2059U(ls5Var);
                ls5Var.mo1242N();
                throw new IllegalStateException("Unexpected call on client side");
            default:
                kx4 kx4Var = (kx4) this.f15991b;
                synchronized (((d86) kx4Var.f9528b).f3521g) {
                    kx4Var.f9527a = null;
                    break;
                }
                return null;
        }
    }

    public /* synthetic */ ta1(Object obj, int i) {
        this.f15990a = i;
        this.f15991b = obj;
    }
}
