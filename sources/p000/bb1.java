package p000;

import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bb1 extends ha0 implements fn0 {

    /* JADX INFO: renamed from: b */
    public final q52 f1421b;

    /* JADX INFO: renamed from: c */
    public final n91 f1422c;

    /* JADX INFO: renamed from: d */
    public final Object f1423d;

    /* JADX INFO: renamed from: e */
    public final C2869ud f1424e;

    /* JADX INFO: renamed from: f */
    public r52 f1425f;

    /* JADX INFO: renamed from: v */
    public s52 f1426v;

    /* JADX INFO: renamed from: w */
    public ya1 f1427w;

    public bb1(q52 q52Var, n91 n91Var) {
        q52Var.getClass();
        n91Var.getClass();
        this.f1421b = q52Var;
        this.f1422c = n91Var;
        this.f1423d = new Object();
        this.f1424e = new C2869ud();
        this.f1425f = r52.COLD;
    }

    /* JADX INFO: renamed from: Q */
    public static void m1392Q(fa0 fa0Var, Runnable runnable, String str) {
        f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
        if (f12Var != null) {
            f12Var.cancel(new CancellationException(str));
        }
        kj0 kj0Var = in0.f7320a;
        cj0.f2297b.mo1396o(fa0Var, runnable);
    }

    /* JADX INFO: renamed from: S */
    public final void m1393S(ha0 ha0Var, fa0 fa0Var, Runnable runnable) {
        try {
            ha0Var.mo1396o(fa0Var, runnable);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder("OneSignalDispatchers: ");
            q52 q52Var = this.f1421b;
            sb.append(q52Var);
            sb.append(" dispatch rejected: ");
            sb.append(e.getMessage());
            String string = sb.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, string, e);
            m1392Q(fa0Var, runnable, "OneSignal " + q52Var + " dispatch rejected");
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m1394T(String str) {
        List<c93> listM4386b1;
        synchronized (this.f1423d) {
            listM4386b1 = h10.m4386b1(this.f1424e);
            this.f1424e.clear();
            if (this.f1425f != r52.CLOSED) {
                this.f1425f = r52.COLD;
            }
        }
        for (c93 c93Var : listM4386b1) {
            m1392Q((fa0) c93Var.f2126a, (Runnable) c93Var.f2127b, str);
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m1395U() {
        s52 s52Var;
        r52 r52Var;
        c93 c93Var;
        boolean z;
        q52 q52Var = this.f1421b;
        try {
            hn0.f6722a.getClass();
            ThreadPoolExecutor threadPoolExecutorM11708w = ym4.m11708w(q52Var);
            try {
                threadPoolExecutorM11708w.prestartAllCoreThreads();
                s52Var = new s52(new cu0(threadPoolExecutorM11708w), threadPoolExecutorM11708w);
                if (s52Var != null) {
                    while (true) {
                        synchronized (this.f1423d) {
                            try {
                                r52 r52Var2 = this.f1425f;
                                r52Var = r52.CLOSED;
                                if (r52Var2 == r52Var) {
                                    c93Var = null;
                                } else {
                                    this.f1425f = r52.DRAINING;
                                    C2869ud c2869ud = this.f1424e;
                                    Object objRemoveFirst = c2869ud.isEmpty() ? null : c2869ud.removeFirst();
                                    if (((c93) objRemoveFirst) == null) {
                                        this.f1426v = s52Var;
                                        this.f1427w = new ya1(s52Var.f15201a);
                                        this.f1425f = r52.READY;
                                    }
                                    c93Var = (c93) objRemoveFirst;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (c93Var == null) {
                            break;
                        } else {
                            m1393S(s52Var.f15201a, (fa0) c93Var.f2126a, (Runnable) c93Var.f2127b);
                        }
                    }
                    synchronized (this.f1423d) {
                        z = this.f1425f == r52Var;
                    }
                    if (z) {
                        ThreadPoolExecutor threadPoolExecutor = s52Var.f15202b;
                        if (threadPoolExecutor != null) {
                            threadPoolExecutor.shutdownNow();
                            return;
                        }
                        return;
                    }
                    a64 a64Var = a64.f110a;
                    q52 q52Var2 = this.f1421b;
                    a64Var.getClass();
                    a64.m179c(q52Var2);
                }
            } catch (Throwable th2) {
                threadPoolExecutorM11708w.shutdownNow();
                throw th2;
            }
        } catch (Throwable th3) {
            b43.f1297a.getClass();
            b43.m1327d(q52Var + " fell back", th3);
            try {
                hn0.f6722a.getClass();
                ha0 ha0VarM9039a = q52Var.m9039a();
                ha0VarM9039a.mo1396o(jr0.f8629a, new RunnableC2554n7(1));
                s52Var = new s52(ha0VarM9039a, null);
            } catch (Throwable th4) {
                b43.f1297a.getClass();
                b43.m1327d(q52Var + " fallback failed", th4);
                m1394T("OneSignal " + q52Var + " dispatcher fallback failed");
                s52Var = null;
            }
        }
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        Object obj;
        fa0Var.getClass();
        runnable.getClass();
        synchronized (this.f1423d) {
            try {
                int i = ab1.f187a[this.f1425f.ordinal()];
                if (i == 1) {
                    this.f1424e.addLast(new c93(fa0Var, runnable));
                    this.f1425f = r52.STARTING;
                    obj = za1.f20399a;
                } else if (i == 2 || i == 3) {
                    this.f1424e.addLast(new c93(fa0Var, runnable));
                    obj = wa1.f18179a;
                } else if (i == 4) {
                    obj = this.f1427w;
                    obj.getClass();
                } else {
                    if (i != 5) {
                        throw new j40(5);
                    }
                    obj = xa1.f18833a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nz1.m7903b(obj, wa1.f18179a)) {
            return;
        }
        if (nz1.m7903b(obj, za1.f20399a)) {
            this.f1422c.invoke(this);
        } else if (obj instanceof ya1) {
            m1393S(((ya1) obj).f19550a, fa0Var, runnable);
        } else if (nz1.m7903b(obj, xa1.f18833a)) {
            m1392Q(fa0Var, runnable, "OneSignal dispatcher generation is closed");
        }
    }

    @Override // p000.fn0
    public final ha0 getDispatcher() {
        return this;
    }
}
