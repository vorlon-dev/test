package p000;

import androidx.media3.common.C0104C;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ag2 extends AbstractC2634oz {

    /* JADX INFO: renamed from: o */
    public static final xk0 f282o;

    /* JADX INFO: renamed from: a */
    public final ScheduledFuture f283a;

    /* JADX INFO: renamed from: b */
    public final Executor f284b;

    /* JADX INFO: renamed from: c */
    public final l80 f285c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f286d;

    /* JADX INFO: renamed from: e */
    public AbstractC2583nz f287e;

    /* JADX INFO: renamed from: f */
    public AbstractC2634oz f288f;

    /* JADX INFO: renamed from: g */
    public j64 f289g;

    /* JADX INFO: renamed from: h */
    public List f290h;

    /* JADX INFO: renamed from: i */
    public zk0 f291i;

    /* JADX INFO: renamed from: j */
    public final l80 f292j;

    /* JADX INFO: renamed from: k */
    public final sl2 f293k;

    /* JADX INFO: renamed from: l */
    public final C0447av f294l;

    /* JADX INFO: renamed from: m */
    public final long f295m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ bg2 f296n;

    static {
        Logger.getLogger(ag2.class.getName());
        f282o = new xk0(0);
    }

    public ag2(bg2 bg2Var, l80 l80Var, sl2 sl2Var, C0447av c0447av) {
        ScheduledFuture<?> scheduledFutureSchedule;
        this.f296n = bg2Var;
        eg2 eg2Var = bg2Var.f1519d;
        Logger logger = eg2.f4310d0;
        Executor executor = c0447av.f1113b;
        executor = executor == null ? eg2Var.f4354h : executor;
        cg2 cg2Var = eg2Var.f4353g;
        ih0 ih0Var = c0447av.f1112a;
        this.f290h = new ArrayList();
        jd1.m6448t(executor, "callExecutor");
        this.f284b = executor;
        jd1.m6448t(cg2Var, "scheduler");
        l80 l80VarM7109b = l80.m7109b();
        this.f285c = l80VarM7109b;
        l80VarM7109b.getClass();
        if (ih0Var == null) {
            scheduledFutureSchedule = null;
        } else {
            long jM4937b = ih0Var.m4937b();
            long jAbs = Math.abs(jM4937b) / C0104C.NANOS_PER_SECOND;
            long jAbs2 = Math.abs(jM4937b) % C0104C.NANOS_PER_SECOND;
            StringBuilder sb = new StringBuilder();
            if (jM4937b < 0) {
                sb.append("ClientCall started after CallOptions deadline was exceeded. Deadline has been exceeded for ");
            } else {
                sb.append("Deadline CallOptions will be exceeded in ");
            }
            sb.append(jAbs);
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
            sb.append("s. ");
            scheduledFutureSchedule = cg2Var.f2239a.schedule(new t45(7, this, sb), jM4937b, TimeUnit.NANOSECONDS);
        }
        this.f283a = scheduledFutureSchedule;
        this.f292j = l80Var;
        this.f293k = sl2Var;
        this.f294l = c0447av;
        eg2Var.f4342Y.getClass();
        this.f295m = System.nanoTime();
    }

    /* JADX INFO: renamed from: a */
    public final void m358a(j64 j64Var, boolean z) {
        AbstractC2583nz abstractC2583nz;
        boolean z2;
        synchronized (this) {
            try {
                AbstractC2634oz abstractC2634oz = this.f288f;
                int i = 1;
                if (abstractC2634oz == null) {
                    xk0 xk0Var = f282o;
                    z2 = false;
                    jd1.m6453y(abstractC2634oz, "realCall already set to %s", abstractC2634oz == null);
                    ScheduledFuture scheduledFuture = this.f283a;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f288f = xk0Var;
                    abstractC2583nz = this.f287e;
                    this.f289g = j64Var;
                } else {
                    if (z) {
                        return;
                    }
                    abstractC2583nz = null;
                    z2 = true;
                }
                if (z2) {
                    m359b(new t45(8, this, j64Var));
                } else {
                    if (abstractC2583nz != null) {
                        this.f284b.execute(new yk0(this, abstractC2583nz, j64Var));
                    }
                    m360c();
                }
                this.f296n.f1519d.f4359m.execute(new wk0(this, i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m359b(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f286d) {
                    runnable.run();
                } else {
                    this.f290h.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m360c() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List r1 = r3.f290h     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            r0 = 0
            r3.f290h = r0     // Catch: java.lang.Throwable -> L24
            r0 = 1
            r3.f286d = r0     // Catch: java.lang.Throwable -> L24
            zk0 r0 = r3.f291i     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.f284b
            rz r2 = new rz
            r2.<init>(r3, r0)
            r1.execute(r2)
        L23:
            return
        L24:
            r0 = move-exception
            goto L44
        L26:
            java.util.List r1 = r3.f290h     // Catch: java.lang.Throwable -> L24
            r3.f290h = r0     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            java.util.Iterator r0 = r1.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2f
        L3f:
            r1.clear()
            r0 = r1
            goto L5
        L44:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ag2.m360c():void");
    }

    @Override // p000.AbstractC2634oz
    public final void cancel(String str, Throwable th) {
        j64 j64Var = j64.f8218f;
        j64 j64VarM6334h = str != null ? j64Var.m6334h(str) : j64Var.m6334h("Call cancelled without message");
        if (th != null) {
            j64VarM6334h = j64VarM6334h.m6333g(th);
        }
        m358a(j64VarM6334h, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m361d() {
        int i;
        C2770rz c2770rz;
        l80 l80VarM7110a = this.f292j.m7110a();
        try {
            C0447av c0447av = this.f294l;
            C3108zu c3108zu = nz1.f11478a;
            this.f296n.f1519d.f4342Y.getClass();
            AbstractC2634oz abstractC2634ozM1455h = this.f296n.m1455h(this.f293k, c0447av.m1258e(c3108zu, Long.valueOf(System.nanoTime() - this.f295m)));
            this.f292j.m7111c(l80VarM7110a);
            synchronized (this) {
                try {
                    AbstractC2634oz abstractC2634oz = this.f288f;
                    i = 1;
                    if (abstractC2634oz != null) {
                        c2770rz = null;
                    } else {
                        jd1.m6453y(abstractC2634oz, "realCall already set to %s", abstractC2634oz == null);
                        ScheduledFuture scheduledFuture = this.f283a;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.f288f = abstractC2634ozM1455h;
                        c2770rz = new C2770rz(this, this.f285c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            eg2 eg2Var = this.f296n.f1519d;
            if (c2770rz == null) {
                eg2Var.f4359m.execute(new wk0(this, i));
                return;
            }
            Executor executor = this.f294l.f1113b;
            if (executor == null) {
                executor = eg2Var.f4354h;
            }
            executor.execute(new t45(29, this, c2770rz));
        } catch (Throwable th2) {
            this.f292j.m7111c(l80VarM7110a);
            throw th2;
        }
    }

    @Override // p000.AbstractC2634oz
    public final C3045yf getAttributes() {
        AbstractC2634oz abstractC2634oz;
        synchronized (this) {
            abstractC2634oz = this.f288f;
        }
        return abstractC2634oz != null ? abstractC2634oz.getAttributes() : C3045yf.f19635b;
    }

    @Override // p000.AbstractC2634oz
    public final void halfClose() {
        m359b(new wk0(this, 0));
    }

    @Override // p000.AbstractC2634oz
    public final boolean isReady() {
        if (this.f286d) {
            return this.f288f.isReady();
        }
        return false;
    }

    @Override // p000.AbstractC2634oz
    public final void request(int i) {
        if (this.f286d) {
            this.f288f.request(i);
        } else {
            m359b(new RunnableC2350j2(this, i, 1));
        }
    }

    @Override // p000.AbstractC2634oz
    public final void sendMessage(Object obj) {
        if (this.f286d) {
            this.f288f.sendMessage(obj);
        } else {
            m359b(new t45(9, this, obj));
        }
    }

    @Override // p000.AbstractC2634oz
    public final void setMessageCompression(boolean z) {
        if (this.f286d) {
            this.f288f.setMessageCompression(z);
        } else {
            m359b(new vk0(0, this, z));
        }
    }

    @Override // p000.AbstractC2634oz
    public final void start(AbstractC2583nz abstractC2583nz, fl2 fl2Var) {
        j64 j64Var;
        boolean z;
        int i = 0;
        jd1.m6401A(this.f287e == null, "already started");
        synchronized (this) {
            try {
                jd1.m6448t(abstractC2583nz, "listener");
                this.f287e = abstractC2583nz;
                j64Var = this.f289g;
                z = this.f286d;
                if (!z) {
                    zk0 zk0Var = new zk0(abstractC2583nz);
                    this.f291i = zk0Var;
                    abstractC2583nz = zk0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (j64Var != null) {
            this.f284b.execute(new yk0(this, abstractC2583nz, j64Var));
        } else if (z) {
            this.f288f.start(abstractC2583nz, fl2Var);
        } else {
            m359b(new uk0(this, abstractC2583nz, fl2Var, i));
        }
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f288f, "realCall");
        return u11VarM9565A.toString();
    }
}
