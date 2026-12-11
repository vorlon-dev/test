package p000;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l36 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9663a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z36 f9664b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2547n2 f9665c;

    public /* synthetic */ l36(z36 z36Var, C2547n2 c2547n2, int i) {
        this.f9663a = i;
        this.f9664b = z36Var;
        this.f9665c = c2547n2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045 A[Catch: CancellationException -> 0x0025, ExecutionException -> 0x0028, TryCatch #4 {CancellationException -> 0x0025, ExecutionException -> 0x0028, blocks: (B:5:0x0009, B:7:0x0020, B:20:0x0034, B:22:0x0045, B:24:0x0051, B:30:0x0061, B:32:0x0065, B:14:0x002b, B:35:0x009e), top: B:49:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[Catch: CancellationException -> 0x0025, ExecutionException -> 0x0028, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0025, ExecutionException -> 0x0028, blocks: (B:5:0x0009, B:7:0x0020, B:20:0x0034, B:22:0x0045, B:24:0x0051, B:30:0x0061, B:32:0x0065, B:14:0x002b, B:35:0x009e), top: B:49:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        C2635p c2635p;
        zm3 zm3Var;
        zm3 zm3Var2;
        f56 f56Var;
        switch (this.f9663a) {
            case 0:
                z36 z36Var = this.f9664b;
                try {
                    va1.m10624b(this.f9665c);
                    return;
                } catch (Exception e) {
                    String str = z36Var.f20283c;
                    Log.w("FlagStore", n32.m7636l(new StringBuilder(String.valueOf(str).length() + 73), "Failed to store account on flag read for: ", str, " which may lead to stale flags."), e);
                    return;
                }
            default:
                z36 z36Var2 = this.f9664b;
                try {
                    n56 n56Var = (n56) va1.m10624b(this.f9665c);
                    C2635p c2635p2 = new C2635p(n56Var, new tj3(6, 2, 3));
                    boolean z = z36Var2.f20285e;
                    if (z || (c2635p = z36Var2.f20281a) == null) {
                        synchronized (z36Var2) {
                            if (!z) {
                                c2635p = z36Var2.f20281a;
                                if (c2635p != null) {
                                    zm3Var = (zm3) c2635p.f13041d;
                                    zm3Var2 = (zm3) c2635p2.f13041d;
                                    zm3Var.getClass();
                                    if (!nz1.m7917q(zm3Var, zm3Var2)) {
                                        f56Var = (f56) z36Var2.f20282b.f1220e.get();
                                        if (f56Var != null) {
                                            f56Var.zza();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            z36Var2.f20281a = c2635p2;
                            z36Var2.f20287g.f13396a.incrementAndGet();
                        }
                    } else {
                        zm3Var = (zm3) c2635p.f13041d;
                        zm3Var2 = (zm3) c2635p2.f13041d;
                        zm3Var.getClass();
                        if (!nz1.m7917q(zm3Var, zm3Var2)) {
                            f56Var = (f56) z36Var2.f20282b.f1220e.get();
                            if (f56Var != null) {
                                f56Var.zza();
                                return;
                            }
                            return;
                        }
                    }
                    if (z36Var2.f20285e) {
                        ay5 ay5Var = z36Var2.f20282b;
                        uz5 uz5Var = (uz5) ay5Var.f1219d.get();
                        String strM7664t = n56Var.m7664t();
                        uz5Var.getClass();
                        strM7664t.getClass();
                        C2502m c2502mM10542b = uz5.m10542b(uz5Var.f17378a.m10163c(strM7664t));
                        eh2 eh2Var = new eh2(z36Var2, 2);
                        um2 um2VarM1297a = ay5Var.m1297a();
                        int i = AbstractRunnableC2584o.f11495A;
                        C2544n c2544n = new C2544n(c2502mM10542b, Throwable.class, eh2Var);
                        c2502mM10542b.mo2193a(c2544n, gk5.m4220x(um2VarM1297a, c2544n));
                        return;
                    }
                    return;
                } catch (CancellationException e2) {
                    e = e2;
                    if (e.getCause() instanceof SecurityException) {
                        return;
                    }
                    String str2 = z36Var2.f20283c;
                    Log.w("FlagStore", n32.m7636l(new StringBuilder(String.valueOf(str2).length() + 64), "Unable to update local snapshot for ", str2, ", may result in stale flags."), e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    if (e.getCause() instanceof SecurityException) {
                        String str3 = z36Var2.f20283c;
                        Log.w("FlagStore", n32.m7636l(new StringBuilder(String.valueOf(str3).length() + 64), "Unable to update local snapshot for ", str3, ", may result in stale flags."), e);
                        return;
                    }
                    return;
                }
        }
    }
}
