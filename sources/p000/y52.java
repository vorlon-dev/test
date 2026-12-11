package p000;

import android.os.Looper;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y52 implements gn0 {
    private static final C3029a Companion = new C3029a(null);

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f19407l = 0;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f19408a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final C3030b f19409b;

    /* JADX INFO: renamed from: c */
    public final C3030b f19410c;

    /* JADX INFO: renamed from: d */
    public final C3030b f19411d;

    /* JADX INFO: renamed from: e */
    public final C3030b f19412e;

    /* JADX INFO: renamed from: f */
    public final C3030b f19413f;

    /* JADX INFO: renamed from: g */
    public final bb4 f19414g;

    /* JADX INFO: renamed from: h */
    public final bb4 f19415h;

    /* JADX INFO: renamed from: i */
    public final bb4 f19416i;

    /* JADX INFO: renamed from: j */
    public final bb4 f19417j;

    /* JADX INFO: renamed from: k */
    public final AtomicReference f19418k;

    /* JADX INFO: renamed from: y52$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class C3030b implements fn0 {

        /* JADX INFO: renamed from: a */
        public final q52 f19419a;

        /* JADX INFO: renamed from: b */
        public final bb4 f19420b;

        /* JADX INFO: renamed from: c */
        public final bb4 f19421c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ y52 f19422d;

        /* JADX INFO: renamed from: y52$b$a */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class a extends o52 implements l91 {
            public a() {
                super(0);
            }

            @Override // p000.l91
            public final Object invoke() {
                ha0 ha0VarM9039a;
                C3030b c3030b = C3030b.this;
                bb4 bb4Var = c3030b.f19420b;
                q52 q52Var = c3030b.f19419a;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) bb4Var.getValue();
                if (threadPoolExecutor == null) {
                    ha0VarM9039a = q52Var.m9039a();
                } else {
                    try {
                        ha0VarM9039a = new cu0(threadPoolExecutor);
                    } catch (Throwable th) {
                        b43.f1297a.getClass();
                        b43.m1327d("lazy " + q52Var + " fell back", th);
                        ha0VarM9039a = q52Var.m9039a();
                    }
                }
                a64.f110a.getClass();
                a64.m179c(q52Var);
                return ha0VarM9039a;
            }
        }

        /* JADX INFO: renamed from: y52$b$b */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class b extends o52 implements l91 {
            public b() {
                super(0);
            }

            @Override // p000.l91
            public final Object invoke() {
                C3030b c3030b = C3030b.this;
                q52 q52Var = c3030b.f19419a;
                AtomicBoolean atomicBoolean = c3030b.f19422d.f19408a;
                if (!atomicBoolean.get()) {
                    try {
                        hn0.f6722a.getClass();
                        if (!atomicBoolean.get()) {
                            ThreadPoolExecutor threadPoolExecutorM11708w = ym4.m11708w(q52Var);
                            if (atomicBoolean.get()) {
                                threadPoolExecutorM11708w.shutdownNow();
                            }
                            if (!threadPoolExecutorM11708w.isShutdown()) {
                                return threadPoolExecutorM11708w;
                            }
                        }
                    } catch (Throwable th) {
                        b43.f1297a.getClass();
                        b43.m1327d("lazy " + q52Var + " fell back", th);
                        hn0.f6722a.getClass();
                        return null;
                    }
                }
                return null;
            }
        }

        public C3030b(y52 y52Var, q52 q52Var) {
            q52Var.getClass();
            this.f19422d = y52Var;
            this.f19419a = q52Var;
            this.f19420b = new bb4(new b());
            this.f19421c = new bb4(new a());
        }

        @Override // p000.fn0
        public final ha0 getDispatcher() {
            int i = y52.f19407l;
            this.f19422d.getClass();
            return (ha0) y52.m11488g(this.f19421c);
        }
    }

    /* JADX INFO: renamed from: y52$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3031c extends o52 implements l91 {
        public C3031c() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return u30.m10266a(rl5.m9600t(lh0.m7221a(), y52.this.f19410c.getDispatcher()));
        }
    }

    /* JADX INFO: renamed from: y52$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3032d extends o52 implements l91 {
        public C3032d() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return u30.m10266a(rl5.m9600t(lh0.m7221a(), y52.this.f19412e.getDispatcher()));
        }
    }

    /* JADX INFO: renamed from: y52$e */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3033e extends o52 implements l91 {
        public C3033e() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return u30.m10266a(rl5.m9600t(lh0.m7221a(), y52.this.f19409b.getDispatcher()));
        }
    }

    /* JADX INFO: renamed from: y52$f */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3034f extends o52 implements l91 {
        public C3034f() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return u30.m10266a(rl5.m9600t(lh0.m7221a(), y52.this.f19411d.getDispatcher()));
        }
    }

    public y52() {
        C3030b c3030b = new C3030b(this, q52.IO);
        this.f19409b = c3030b;
        this.f19410c = new C3030b(this, q52.DEFAULT);
        this.f19411d = new C3030b(this, q52.SERIAL_IO);
        this.f19412e = new C3030b(this, q52.INGRESS);
        this.f19413f = c3030b;
        this.f19414g = new bb4(new C3033e());
        this.f19415h = new bb4(new C3031c());
        this.f19416i = new bb4(new C3034f());
        this.f19417j = new bb4(new C3032d());
        this.f19418k = new AtomicReference(null);
    }

    /* JADX INFO: renamed from: g */
    public static Object m11488g(bb4 bb4Var) {
        boolean zM7903b;
        if (bb4Var.isInitialized()) {
            return bb4Var.getValue();
        }
        a64 a64Var = a64.f110a;
        z52 z52Var = new z52(bb4Var);
        a64Var.getClass();
        try {
            zM7903b = nz1.m7903b(Looper.myLooper(), Looper.getMainLooper());
        } catch (RuntimeException unused) {
            zM7903b = false;
        }
        if (!zM7903b || a64.f126q) {
            return z52Var.f20321a.getValue();
        }
        a64.f126q = true;
        try {
            return a64.f125p.m184b(z52Var);
        } finally {
            a64.f126q = false;
        }
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: a */
    public final qa0 mo3145a() {
        return (qa0) m11488g(this.f19415h);
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: b */
    public final qa0 mo3146b() {
        return (qa0) m11488g(this.f19414g);
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: c */
    public final fn0 mo3147c() {
        return this.f19413f;
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: d */
    public final qa0 mo3148d() {
        return (qa0) m11488g(this.f19417j);
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: e */
    public final qa0 mo3149e() {
        return (qa0) m11488g(this.f19416i);
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: f */
    public final void mo3150f() {
        AtomicReference atomicReference;
        AtomicBoolean atomicBoolean = this.f19408a;
        if (atomicBoolean.get()) {
            return;
        }
        Thread thread = new Thread(new k61(this, 27), "OneSignal-prewarm");
        thread.setDaemon(true);
        thread.setPriority(5);
        do {
            atomicReference = this.f19418k;
            if (atomicReference.compareAndSet(null, thread)) {
                if (atomicBoolean.get()) {
                    while (!atomicReference.compareAndSet(thread, null) && atomicReference.get() == thread) {
                    }
                    return;
                }
                try {
                    hn0.f6722a.getClass();
                    thread.start();
                    return;
                } catch (Throwable th) {
                    while (!atomicReference.compareAndSet(thread, null) && atomicReference.get() == thread) {
                    }
                    throw th;
                }
            }
        } while (atomicReference.get() == null);
    }

    /* JADX INFO: renamed from: h */
    public final void m11489h(l91 l91Var) {
        qa0 qa0Var;
        Object objM1370i;
        hn0.f6722a.getClass();
        AtomicBoolean atomicBoolean = this.f19408a;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            qa0Var = (qa0) l91Var.invoke();
        } catch (Throwable th) {
            if (!atomicBoolean.get()) {
                b43.f1297a.getClass();
                b43.m1327d("lazy prewarm failed", th);
            }
            qa0Var = null;
        }
        if (qa0Var == null) {
            return;
        }
        if (atomicBoolean.get()) {
            try {
                u30.m10284j(qa0Var, null);
                Result.m12273constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th2) {
                Result.m12273constructorimpl(new Result.Failure(th2));
                return;
            }
        }
        try {
            objM1370i = Result.m12273constructorimpl(ym4.m11704s(qa0Var, null, new e62(null), 3));
        } catch (Throwable th3) {
            objM1370i = ba0.m1370i(th3);
        }
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(objM1370i);
        if (thM12276exceptionOrNullimpl == null || atomicBoolean.get()) {
            return;
        }
        b43.f1297a.getClass();
        b43.m1327d("lazy prewarm failed", thM12276exceptionOrNullimpl);
    }

    @Override // p000.gn0
    public final void shutdown() {
        Object objM1370i;
        this.f19408a.set(true);
        Thread thread = (Thread) this.f19418k.getAndSet(null);
        if (thread != null) {
            thread.interrupt();
            try {
                thread.join(250L);
                objM1370i = Result.m12273constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM1370i = ba0.m1370i(th);
            }
            Result.m12272boximpl(objM1370i);
        }
        for (w52 w52Var : i10.m4763p0(this.f19414g, this.f19415h, this.f19416i, this.f19417j)) {
            if (w52Var.isInitialized()) {
                try {
                    u30.m10284j((qa0) w52Var.getValue(), null);
                    Result.m12273constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.m12273constructorimpl(new Result.Failure(th2));
                }
            }
        }
        Iterator it = i10.m4763p0(this.f19409b, this.f19410c, this.f19411d, this.f19412e).iterator();
        while (it.hasNext()) {
            bb4 bb4Var = ((C3030b) it.next()).f19420b;
            if (bb4Var.isInitialized()) {
                try {
                    ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) bb4Var.getValue();
                    Result.m12273constructorimpl(threadPoolExecutor != null ? threadPoolExecutor.shutdownNow() : null);
                } catch (Throwable th3) {
                    Result.m12273constructorimpl(new Result.Failure(th3));
                }
            }
        }
    }

    /* JADX INFO: renamed from: y52$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3029a {
        public /* synthetic */ C3029a(si0 si0Var) {
            this();
        }

        private C3029a() {
        }
    }
}
