package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: v8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2909v8 implements em1 {
    private static final b Companion = new b(null);

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f17515k = 0;

    /* JADX INFO: renamed from: a */
    public final fm1 f17516a;

    /* JADX INFO: renamed from: b */
    public final lm1 f17517b;

    /* JADX INFO: renamed from: c */
    public final long f17518c;

    /* JADX INFO: renamed from: d */
    public final l91 f17519d;

    /* JADX INFO: renamed from: e */
    public final Handler f17520e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f17521f;

    /* JADX INFO: renamed from: g */
    public final C1431f9 f17522g;

    /* JADX INFO: renamed from: h */
    public Thread f17523h;

    /* JADX INFO: renamed from: i */
    public RunnableC2864u8 f17524i;

    /* JADX INFO: renamed from: j */
    public RunnableC2864u8 f17525j;

    /* JADX INFO: renamed from: v8$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class a extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final a f17526a = new a();

        public a() {
            super(0);
        }

        @Override // p000.l91
        public final /* bridge */ /* synthetic */ Object invoke() {
            return Boolean.TRUE;
        }
    }

    public C2909v8(fm1 fm1Var, lm1 lm1Var, long j, long j2, long j3, l91 l91Var) {
        fm1Var.getClass();
        lm1Var.getClass();
        l91Var.getClass();
        this.f17516a = fm1Var;
        this.f17517b = lm1Var;
        this.f17518c = j2;
        this.f17519d = l91Var;
        this.f17520e = new Handler(Looper.getMainLooper());
        this.f17521f = new AtomicBoolean(false);
        this.f17522g = new C1431f9(j, j2, j3, 2000L, 30000L, new C2727r2());
    }

    /* JADX INFO: renamed from: a */
    public final void m10614a() throws InterruptedException {
        boolean zBooleanValue;
        InterfaceC2513m9 c2405k9;
        EnumC2842tp enumC2842tp;
        RunnableC2864u8 runnableC2864u8 = this.f17525j;
        if (runnableC2864u8 == null) {
            return;
        }
        this.f17520e.post(runnableC2864u8);
        long jUptimeMillis = SystemClock.uptimeMillis();
        Thread.sleep(this.f17518c);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        lm1 lm1Var = this.f17517b;
        try {
            zBooleanValue = ((Boolean) this.f17519d.invoke()).booleanValue();
        } catch (Throwable th) {
            String str = "AndroidLogAnrDetector: could not resolve app state (" + th.getMessage() + "), assuming foreground";
            ((C2991x8) lm1Var).getClass();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, str, null);
            zBooleanValue = true;
        }
        C1431f9 c1431f9 = this.f17522g;
        long j = c1431f9.f4888b;
        AtomicLong atomicLong = c1431f9.f4893g;
        AtomicLong atomicLong2 = c1431f9.f4894h;
        AtomicLong atomicLong3 = c1431f9.f4892f;
        if (c1431f9.f4895i.getAndSet(false)) {
            try {
                atomicLong3.set(SystemClock.uptimeMillis());
            } catch (Throwable unused) {
            }
            atomicLong.set(0L);
            atomicLong2.set(0L);
            c2405k9 = C2452l9.f9738a;
        } else {
            long jUptimeMillis3 = SystemClock.uptimeMillis() - atomicLong3.get();
            long j2 = c1431f9.f4890d;
            long j3 = c1431f9.f4887a;
            long j4 = c1431f9.f4889c;
            if (!zBooleanValue) {
                j3 = j4;
            }
            if (jUptimeMillis2 - j > j2) {
                enumC2842tp = EnumC2842tp.FROZEN_PROCESS;
            } else if (jUptimeMillis3 <= j3) {
                enumC2842tp = EnumC2842tp.RESPONSIVE;
            } else {
                enumC2842tp = zBooleanValue ? EnumC2842tp.FOREGROUND_ANR : EnumC2842tp.BACKGROUND_WARNING;
            }
            int i = AbstractC1471g9.f5698a[enumC2842tp.ordinal()];
            if (i == 1) {
                atomicLong3.set(SystemClock.uptimeMillis());
                c2405k9 = new C2405k9(jUptimeMillis2, j);
            } else if (i == 2) {
                atomicLong.set(0L);
                atomicLong2.set(0L);
                c2405k9 = C2452l9.f9738a;
            } else if (i == 3) {
                c2405k9 = c1431f9.m3573a(jUptimeMillis3, atomicLong, true);
            } else {
                if (i != 4) {
                    C0522cg.m1945e();
                    return;
                }
                c2405k9 = c1431f9.m3573a(jUptimeMillis3, atomicLong2, false);
            }
        }
        if (c2405k9 instanceof C2452l9) {
            return;
        }
        if (c2405k9 instanceof C2405k9) {
            StringBuilder sb = new StringBuilder("AndroidLogAnrDetector: watchdog overslept ");
            C2405k9 c2405k10 = (C2405k9) c2405k9;
            sb.append(c2405k10.f9021a);
            sb.append("ms (expected ");
            String strM7635k = n32.m7635k(sb, c2405k10.f9022b, "ms); process was frozen, not blocked");
            ((C2991x8) lm1Var).getClass();
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, strM7635k, null);
            return;
        }
        if (c2405k9 instanceof C1561i9) {
            StringBuilder sb2 = new StringBuilder("AndroidLogAnrDetector: block still ongoing (");
            C1561i9 c1561i9 = (C1561i9) c2405k9;
            sb2.append(c1561i9.f7053a);
            sb2.append("ms), already reported ");
            String strM7635k2 = n32.m7635k(sb2, c1561i9.f7054b, "ms ago");
            ((C2991x8) lm1Var).getClass();
            qd2 qd2Var3 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, strM7635k2, null);
            return;
        }
        boolean z = c2405k9 instanceof C2357j9;
        fm1 fm1Var = this.f17516a;
        if (z) {
            StringBuilder sb3 = new StringBuilder("AndroidLogAnrDetector: ANR detected! Main thread unresponsive for ");
            long j5 = ((C2357j9) c2405k9).f8277a;
            String strM7635k3 = n32.m7635k(sb3, j5, "ms (foreground)");
            ((C2991x8) lm1Var).getClass();
            qd2 qd2Var4 = qd2.f14085a;
            gc2 gc2Var = gc2.INFO;
            qd2.m9188c(gc2Var, strM7635k3, null);
            try {
                Thread thread = Looper.getMainLooper().getThread();
                thread.getClass();
                StackTraceElement[] stackTrace = thread.getStackTrace();
                stackTrace.getClass();
                if (i15.m4783o(stackTrace)) {
                    String name = thread.getName();
                    name.getClass();
                    a64.f110a.getClass();
                    xa0 xa0VarM10932a = w95.m10932a(name, stackTrace, j5, a64.m177a());
                    lb2 lb2Var = (lb2) fm1Var;
                    lb2Var.getClass();
                    lb2Var.m7119a(xa0VarM10932a, kc2.FATAL, true);
                    ((C2991x8) lm1Var).getClass();
                    qd2.m9188c(gc2Var, "AndroidLogAnrDetector: ANR report saved", null);
                } else {
                    ((C2991x8) lm1Var).getClass();
                    qd2.m9188c(gc2.DEBUG, "AndroidLogAnrDetector: ANR not OneSignal-related, skipping report", null);
                }
                return;
            } catch (Throwable th2) {
                qd2.m9188c(gc2.ERROR, n32.m7638n(th2, new StringBuilder("AndroidLogAnrDetector: failed to report ANR: ")), null);
                return;
            }
        }
        if (c2405k9 instanceof C1513h9) {
            StringBuilder sb4 = new StringBuilder("AndroidLogAnrDetector: main thread blocked ");
            long j6 = ((C1513h9) c2405k9).f6430a;
            String strM7635k4 = n32.m7635k(sb4, j6, "ms while backgrounded — warning, not ANR");
            ((C2991x8) lm1Var).getClass();
            qd2 qd2Var5 = qd2.f14085a;
            gc2 gc2Var2 = gc2.INFO;
            qd2.m9188c(gc2Var2, strM7635k4, null);
            try {
                Thread thread2 = Looper.getMainLooper().getThread();
                thread2.getClass();
                StackTraceElement[] stackTrace2 = thread2.getStackTrace();
                stackTrace2.getClass();
                if (i15.m4783o(stackTrace2)) {
                    String name2 = thread2.getName();
                    name2.getClass();
                    a64.f110a.getClass();
                    xa0 xa0VarM10934b = w95.m10934b(name2, stackTrace2, j6, a64.m177a());
                    lb2 lb2Var2 = (lb2) fm1Var;
                    lb2Var2.getClass();
                    lb2Var2.m7119a(xa0VarM10934b, kc2.WARN, false);
                    ((C2991x8) lm1Var).getClass();
                    qd2.m9188c(gc2Var2, "AndroidLogAnrDetector: background block warning recorded", null);
                } else {
                    ((C2991x8) lm1Var).getClass();
                    qd2.m9188c(gc2.DEBUG, "AndroidLogAnrDetector: background block not OneSignal-related, skipping", null);
                }
            } catch (Throwable th3) {
                qd2.m9188c(gc2.ERROR, n32.m7638n(th3, new StringBuilder("AndroidLogAnrDetector: failed to record background block: ")), null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [u8] */
    /* JADX WARN: Type inference failed for: r0v5, types: [u8] */
    /* JADX INFO: renamed from: b */
    public final void m10615b() {
        final int i = 1;
        boolean andSet = this.f17521f.getAndSet(true);
        lm1 lm1Var = this.f17517b;
        if (andSet) {
            ((C2991x8) lm1Var).getClass();
            qd2.m9189d("AndroidLogAnrDetector: already monitoring, skipping start");
            return;
        }
        C1431f9 c1431f9 = this.f17522g;
        final int i2 = 0;
        c1431f9.f4895i.set(false);
        c1431f9.f4892f.set(SystemClock.uptimeMillis());
        this.f17525j = new Runnable(this) { // from class: u8

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2909v8 f16828b;

            {
                this.f16828b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                C2909v8 c2909v8 = this.f16828b;
                switch (i3) {
                    case 0:
                        int i4 = C2909v8.f17515k;
                        C1431f9 c1431f10 = c2909v8.f17522g;
                        c1431f10.f4895i.set(true);
                        try {
                            c1431f10.f4892f.set(SystemClock.uptimeMillis());
                        } catch (Throwable unused) {
                            return;
                        }
                        break;
                    default:
                        int i5 = C2909v8.f17515k;
                        while (c2909v8.f17521f.get()) {
                            try {
                                c2909v8.m10614a();
                            } catch (InterruptedException unused2) {
                            } catch (Throwable unused3) {
                                ((C2991x8) c2909v8.f17517b).getClass();
                                qd2 qd2Var = qd2.f14085a;
                                qd2.m9188c(gc2.ERROR, "AndroidLogAnrDetector: error in watchdog", null);
                            }
                        }
                        break;
                }
            }
        };
        this.f17524i = new Runnable(this) { // from class: u8

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2909v8 f16828b;

            {
                this.f16828b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i;
                C2909v8 c2909v8 = this.f16828b;
                switch (i3) {
                    case 0:
                        int i4 = C2909v8.f17515k;
                        C1431f9 c1431f10 = c2909v8.f17522g;
                        c1431f10.f4895i.set(true);
                        try {
                            c1431f10.f4892f.set(SystemClock.uptimeMillis());
                        } catch (Throwable unused) {
                            return;
                        }
                        break;
                    default:
                        int i5 = C2909v8.f17515k;
                        while (c2909v8.f17521f.get()) {
                            try {
                                c2909v8.m10614a();
                            } catch (InterruptedException unused2) {
                            } catch (Throwable unused3) {
                                ((C2991x8) c2909v8.f17517b).getClass();
                                qd2 qd2Var = qd2.f14085a;
                                qd2.m9188c(gc2.ERROR, "AndroidLogAnrDetector: error in watchdog", null);
                            }
                        }
                        break;
                }
            }
        };
        Thread thread = new Thread(this.f17524i, "OneSignal-Log-ANR-Watchdog");
        thread.setDaemon(true);
        thread.start();
        this.f17523h = thread;
        ((C2991x8) lm1Var).getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, "AndroidLogAnrDetector: ANR detection started", null);
    }

    /* JADX INFO: renamed from: c */
    public final void m10616c() {
        boolean andSet = this.f17521f.getAndSet(false);
        lm1 lm1Var = this.f17517b;
        if (!andSet) {
            ((C2991x8) lm1Var).getClass();
            qd2.m9189d("AndroidLogAnrDetector: not monitoring, skipping stop");
            return;
        }
        Thread thread = this.f17523h;
        if (thread != null) {
            thread.interrupt();
        }
        this.f17523h = null;
        this.f17524i = null;
        RunnableC2864u8 runnableC2864u8 = this.f17525j;
        if (runnableC2864u8 != null) {
            this.f17520e.removeCallbacks(runnableC2864u8);
        }
        this.f17525j = null;
        ((C2991x8) lm1Var).getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, "AndroidLogAnrDetector: ANR detection stopped", null);
    }

    /* JADX INFO: renamed from: v8$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class b {
        public /* synthetic */ b(si0 si0Var) {
            this();
        }

        private b() {
        }
    }

    public /* synthetic */ C2909v8(fm1 fm1Var, lm1 lm1Var, long j, long j2, long j3, l91 l91Var, int i, si0 si0Var) {
        this(fm1Var, lm1Var, (i & 4) != 0 ? 5000L : j, (i & 8) != 0 ? 2000L : j2, (i & 16) != 0 ? 10000L : j3, (i & 32) != 0 ? a.f17526a : l91Var);
    }
}
