package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n64 implements Runnable {

    /* JADX INFO: renamed from: d */
    public static final String f10997d = xc2.m11247j("StopWorkRunnable");

    /* JADX INFO: renamed from: a */
    public final ix4 f10998a;

    /* JADX INFO: renamed from: b */
    public final p54 f10999b;

    /* JADX INFO: renamed from: c */
    public final boolean f11000c;

    public n64(ix4 ix4Var, p54 p54Var, boolean z) {
        this.f10998a = ix4Var;
        this.f10999b = p54Var;
        this.f11000c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zM7193b;
        by4 by4Var;
        boolean z = this.f11000c;
        ix4 ix4Var = this.f10998a;
        if (z) {
            lg3 lg3Var = ix4Var.f7594f;
            p54 p54Var = this.f10999b;
            lg3Var.getClass();
            String str = p54Var.f13170a.f6232a;
            synchronized (lg3Var.f9897A) {
                try {
                    xc2.m11246h().m11249c(lg3.f9896B, "Processor stopping foreground work " + str);
                    by4Var = (by4) lg3Var.f9903f.remove(str);
                    if (by4Var != null) {
                        lg3Var.f9905w.remove(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zM7193b = lg3.m7193b(str, by4Var);
        } else {
            lg3 lg3Var2 = ix4Var.f7594f;
            p54 p54Var2 = this.f10999b;
            lg3Var2.getClass();
            String str2 = p54Var2.f13170a.f6232a;
            synchronized (lg3Var2.f9897A) {
                try {
                    by4 by4Var2 = (by4) lg3Var2.f9904v.remove(str2);
                    if (by4Var2 == null) {
                        xc2.m11246h().m11249c(lg3.f9896B, "WorkerWrapper could not be found for " + str2);
                    } else {
                        Set set = (Set) lg3Var2.f9905w.get(str2);
                        if (set != null && set.contains(p54Var2)) {
                            xc2.m11246h().m11249c(lg3.f9896B, "Processor stopping background work " + str2);
                            lg3Var2.f9905w.remove(str2);
                            zM7193b = lg3.m7193b(str2, by4Var2);
                        }
                    }
                    zM7193b = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        xc2.m11246h().m11249c(f10997d, "StopWorkRunnable for " + this.f10999b.f13170a.f6232a + "; Processor.stopWork = " + zM7193b);
    }
}
