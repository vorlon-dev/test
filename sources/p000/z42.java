package p000;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class z42 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20295a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ b52 f20296b;

    public /* synthetic */ z42(b52 b52Var, int i) {
        this.f20295a = i;
        this.f20296b = b52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b52 b52Var;
        boolean z;
        long jNextLong;
        boolean z2 = true;
        switch (this.f20295a) {
            case 0:
                synchronized (this.f20296b) {
                    try {
                        b52Var = this.f20296b;
                        if (b52Var.f1325d != 6) {
                            b52Var.f1325d = 6;
                        } else {
                            z2 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (z2) {
                    ((k23) b52Var.f1324c.f9110b).mo1997d(j64.f8227o.m6334h("Keepalive failed. The connection is likely gone"));
                    return;
                }
                return;
            default:
                synchronized (this.f20296b) {
                    try {
                        b52 b52Var2 = this.f20296b;
                        b52Var2.f1327f = null;
                        int i = b52Var2.f1325d;
                        if (i == 2) {
                            b52Var2.f1325d = 4;
                            b52Var2.f1326e = b52Var2.f1322a.schedule(b52Var2.f1328g, b52Var2.f1331j, TimeUnit.NANOSECONDS);
                            z = true;
                        } else {
                            if (i == 3) {
                                b52Var2.f1327f = b52Var2.f1322a.schedule(b52Var2.f1329h, b52Var2.f1330i - b52Var2.f1323b.m8756a(), TimeUnit.NANOSECONDS);
                                this.f20296b.f1325d = 2;
                            }
                            z = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z) {
                    kd1 kd1Var = this.f20296b.f1324c;
                    k23 k23Var = (k23) kd1Var.f9110b;
                    a52 a52Var = new a52(kd1Var);
                    vm0 vm0Var = vm0.f17763a;
                    synchronized (k23Var.f8900k) {
                        try {
                            jd1.m6454z(k23Var.f8898i != null);
                            if (k23Var.f8914y) {
                                k64 k64VarM6666l = k23Var.m6666l();
                                Logger logger = ti1.f16121g;
                                try {
                                    vm0Var.execute(new si1(a52Var, k64VarM6666l));
                                    break;
                                } catch (Throwable th3) {
                                    ti1.f16121g.log(Level.SEVERE, "Failed to execute PingCallback", th3);
                                }
                                return;
                            }
                            ti1 ti1Var = k23Var.f8913x;
                            if (ti1Var != null) {
                                jNextLong = 0;
                                z2 = false;
                            } else {
                                jNextLong = k23Var.f8893d.nextLong();
                                p64 p64Var = (p64) k23Var.f8894e.get();
                                p64Var.m8757b();
                                ti1 ti1Var2 = new ti1(jNextLong, p64Var);
                                k23Var.f8913x = ti1Var2;
                                k23Var.f8886L.getClass();
                                ti1Var = ti1Var2;
                            }
                            if (z2) {
                                k23Var.f8898i.m10127o((int) (jNextLong >>> 32), (int) jNextLong, false);
                            }
                            synchronized (ti1Var) {
                                try {
                                    if (!ti1Var.f16125d) {
                                        ti1Var.f16124c.put(a52Var, vm0Var);
                                        return;
                                    }
                                    k64 k64Var = ti1Var.f16126e;
                                    si1 si1Var = k64Var != null ? new si1(a52Var, k64Var) : new si1(a52Var, ti1Var.f16127f);
                                    try {
                                        vm0Var.execute(si1Var);
                                        return;
                                    } catch (Throwable th4) {
                                        ti1.f16121g.log(Level.SEVERE, "Failed to execute PingCallback", th4);
                                        return;
                                    }
                                } catch (Throwable th5) {
                                    throw th5;
                                }
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
                return;
        }
    }
}
