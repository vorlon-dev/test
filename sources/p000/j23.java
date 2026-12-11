package p000;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j23 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8124a;

    /* JADX INFO: renamed from: b */
    public boolean f8125b;

    /* JADX INFO: renamed from: c */
    public final Object f8126c;

    /* JADX INFO: renamed from: d */
    public final Object f8127d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f8128e;

    public j23(k23 k23Var, mi1 mi1Var) {
        this.f8124a = 0;
        this.f8128e = k23Var;
        Level level = Level.FINE;
        this.f8126c = new kx4();
        this.f8125b = true;
        this.f8127d = mi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        j64 j64VarM6334h;
        switch (this.f8124a) {
            case 0:
                String name = Thread.currentThread().getName();
                Thread.currentThread().setName("OkHttpClientTransport");
                while (true) {
                    try {
                        boolean zM7500b = ((mi1) this.f8127d).m7500b(this);
                        k23 k23Var = (k23) this.f8128e;
                        if (!zM7500b) {
                            synchronized (k23Var.f8900k) {
                                j64VarM6334h = ((k23) this.f8128e).f8911v;
                                break;
                            }
                            if (j64VarM6334h == null) {
                                j64VarM6334h = j64.f8227o.m6334h("End of stream or IOException");
                            }
                            ((k23) this.f8128e).m6671r(0, ms0.INTERNAL_ERROR, j64VarM6334h);
                            try {
                                ((mi1) this.f8127d).close();
                            } catch (IOException e) {
                                e = e;
                                k23.f8874Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                            } catch (RuntimeException e2) {
                                if (!"bio == null".equals(e2.getMessage())) {
                                    throw e2;
                                }
                            }
                            break;
                        } else {
                            b52 b52Var = k23Var.f8880F;
                            if (b52Var != null) {
                                b52Var.m1330a();
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            k23 k23Var2 = (k23) this.f8128e;
                            ms0 ms0Var = ms0.PROTOCOL_ERROR;
                            j64 j64VarM6333g = j64.f8226n.m6334h("error in frame handler").m6333g(th);
                            Map map = k23.f8873P;
                            k23Var2.m6671r(0, ms0Var, j64VarM6333g);
                            try {
                                ((mi1) this.f8127d).close();
                            } catch (IOException e3) {
                                e = e3;
                                k23.f8874Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                            } catch (RuntimeException e4) {
                                if (!"bio == null".equals(e4.getMessage())) {
                                    throw e4;
                                }
                            }
                        } catch (Throwable th2) {
                            try {
                                ((mi1) this.f8127d).close();
                                break;
                            } catch (IOException e5) {
                                k23.f8874Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e5);
                            } catch (RuntimeException e6) {
                                if (!"bio == null".equals(e6.getMessage())) {
                                    throw e6;
                                }
                            }
                            ((k23) this.f8128e).f8897h.m8893d();
                            Thread.currentThread().setName(name);
                            throw th2;
                        }
                        break;
                    }
                    ((k23) this.f8128e).f8897h.m8893d();
                    Thread.currentThread().setName(name);
                    return;
                }
            case 1:
                a16 a16Var = (a16) this.f8128e;
                zq5 zq5Var = a16Var.f29d;
                if (zq5Var != null) {
                    a16Var.m108g0(zq5Var, this.f8125b ? null : (f46) this.f8127d, (t56) this.f8126c);
                    a16Var.m103b0();
                    return;
                } else {
                    cs5 cs5Var = ((gu5) a16Var.f19021a).f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12035a("Discarding data. Failed to set user property");
                    return;
                }
            case 2:
                a16 a16Var2 = (a16) this.f8128e;
                zq5 zq5Var2 = a16Var2.f29d;
                if (zq5Var2 != null) {
                    a16Var2.m108g0(zq5Var2, this.f8125b ? null : (rk5) this.f8127d, (t56) this.f8126c);
                    a16Var2.m103b0();
                    return;
                } else {
                    cs5 cs5Var2 = ((gu5) a16Var2.f19021a).f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12035a("Discarding data. Failed to send event to service");
                    return;
                }
            default:
                a16 a16Var3 = (a16) this.f8128e;
                zq5 zq5Var3 = a16Var3.f29d;
                if (zq5Var3 != null) {
                    a16Var3.m108g0(zq5Var3, this.f8125b ? null : (kd5) this.f8127d, (t56) this.f8126c);
                    a16Var3.m103b0();
                    return;
                } else {
                    cs5 cs5Var3 = ((gu5) a16Var3.f19021a).f6170f;
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3248f.m12035a("Discarding data. Failed to send conditional user property to service");
                    return;
                }
        }
    }

    public j23(a16 a16Var, t56 t56Var, boolean z, kd5 kd5Var) {
        this.f8124a = 3;
        this.f8126c = t56Var;
        this.f8125b = z;
        this.f8127d = kd5Var;
        Objects.requireNonNull(a16Var);
        this.f8128e = a16Var;
    }

    public /* synthetic */ j23(a16 a16Var, t56 t56Var, boolean z, AbstractC1554i2 abstractC1554i2, int i) {
        this.f8124a = i;
        this.f8126c = t56Var;
        this.f8125b = z;
        this.f8127d = abstractC1554i2;
        this.f8128e = a16Var;
    }
}
