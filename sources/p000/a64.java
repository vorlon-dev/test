package p000;

import android.os.Process;
import android.os.SystemClock;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a64 {

    /* JADX INFO: renamed from: a */
    public static final a64 f110a = new a64();

    /* JADX INFO: renamed from: b */
    public static final AtomicLong f111b;

    /* JADX INFO: renamed from: c */
    public static final AtomicLong f112c;

    /* JADX INFO: renamed from: d */
    public static volatile String f113d;

    /* JADX INFO: renamed from: e */
    public static volatile String f114e;

    /* JADX INFO: renamed from: f */
    public static final AtomicLong f115f;

    /* JADX INFO: renamed from: g */
    public static final AtomicLong f116g;

    /* JADX INFO: renamed from: h */
    public static final AtomicInteger f117h;

    /* JADX INFO: renamed from: i */
    public static final AtomicInteger f118i;

    /* JADX INFO: renamed from: j */
    public static final AtomicLong f119j;

    /* JADX INFO: renamed from: k */
    public static final AtomicLong f120k;

    /* JADX INFO: renamed from: l */
    public static final AtomicLong f121l;

    /* JADX INFO: renamed from: m */
    public static volatile String f122m;

    /* JADX INFO: renamed from: n */
    public static final AtomicBoolean f123n;

    /* JADX INFO: renamed from: o */
    public static final C0011a f124o;

    /* JADX INFO: renamed from: p */
    public static final C0011a f125p;

    /* JADX INFO: renamed from: q */
    public static boolean f126q;

    /* JADX INFO: renamed from: a64$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0011a {

        /* JADX INFO: renamed from: a */
        public long f127a;

        /* JADX INFO: renamed from: b */
        public int f128b;

        /* JADX INFO: renamed from: c */
        public long f129c = -1;

        /* JADX INFO: renamed from: a */
        public final synchronized C0012b m183a() {
            long j;
            long jM180d;
            try {
                j = this.f127a;
                if (this.f129c != -1) {
                    a64.f110a.getClass();
                    jM180d = a64.m180d() - this.f129c;
                } else {
                    jM180d = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
            return new C0012b(j + jM180d, this.f128b, this.f129c != -1);
        }

        /* JADX INFO: renamed from: b */
        public final Object m184b(l91 l91Var) {
            a64.f110a.getClass();
            long jM180d = a64.m180d();
            synchronized (this) {
                this.f129c = jM180d;
                this.f128b++;
            }
            try {
                Object objInvoke = l91Var.invoke();
                long jM180d2 = a64.m180d();
                synchronized (this) {
                    this.f129c = -1L;
                    this.f127a = (jM180d2 - jM180d) + this.f127a;
                    Unit unit = Unit.INSTANCE;
                }
                return objInvoke;
            } catch (Throwable th) {
                a64.f110a.getClass();
                long jM180d3 = a64.m180d();
                synchronized (this) {
                    this.f129c = -1L;
                    this.f127a = (jM180d3 - jM180d) + this.f127a;
                    Unit unit2 = Unit.INSTANCE;
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a64$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0012b {

        /* JADX INFO: renamed from: a */
        public final long f130a;

        /* JADX INFO: renamed from: b */
        public final int f131b;

        /* JADX INFO: renamed from: c */
        public final boolean f132c;

        public C0012b(long j, int i, boolean z) {
            this.f130a = j;
            this.f131b = i;
            this.f132c = z;
        }

        /* JADX INFO: renamed from: a */
        public final String m185a(String str) {
            return this.f132c ? n32.m7633i(ServerSentEventKt.SPACE, str, "_ongoing=true") : "";
        }
    }

    static {
        long startUptimeMillis;
        AtomicLong atomicLong = new AtomicLong(-1L);
        f111b = atomicLong;
        f112c = new AtomicLong(-1L);
        f113d = "unknown";
        f114e = "unknown";
        f115f = new AtomicLong(-1L);
        f116g = new AtomicLong(-1L);
        f117h = new AtomicInteger(0);
        f118i = new AtomicInteger(0);
        f119j = new AtomicLong(-1L);
        f120k = new AtomicLong(-1L);
        f121l = new AtomicLong(-1L);
        f122m = "pending";
        f123n = new AtomicBoolean(false);
        f124o = new C0011a();
        f125p = new C0011a();
        try {
            startUptimeMillis = Process.getStartUptimeMillis();
        } catch (RuntimeException unused) {
            startUptimeMillis = -1;
        }
        atomicLong.set(startUptimeMillis);
        Iterator it = i10.m4763p0(f112c, f115f, f116g, f119j, f120k, f121l).iterator();
        while (it.hasNext()) {
            ((AtomicLong) it.next()).set(-1L);
        }
        C0011a c0011a = f124o;
        synchronized (c0011a) {
            c0011a.f127a = 0L;
            c0011a.f128b = 0;
            c0011a.f129c = -1L;
        }
        C0011a c0011a2 = f125p;
        synchronized (c0011a2) {
            c0011a2.f127a = 0L;
            c0011a2.f128b = 0;
            c0011a2.f129c = -1L;
        }
        f117h.set(0);
        f118i.set(0);
        f113d = "unknown";
        f114e = "unknown";
        f122m = "pending";
        f123n.set(false);
    }

    private a64() {
    }

    /* JADX INFO: renamed from: a */
    public static String m177a() {
        long j = f121l.get();
        if (j == -1 || m180d() - j < 30000) {
            return m181e();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m178b() {
        if (f118i.incrementAndGet() == 1) {
            return;
        }
        Iterator it = i10.m4763p0(f119j, f120k, f121l).iterator();
        while (it.hasNext()) {
            ((AtomicLong) it.next()).set(-1L);
        }
        f122m = "pending";
        f123n.set(false);
    }

    /* JADX INFO: renamed from: c */
    public static void m179c(q52 q52Var) {
        AtomicInteger atomicInteger;
        int i;
        int iOrdinal;
        q52Var.getClass();
        long jM180d = m180d();
        if (q52Var == q52.IO) {
            f115f.compareAndSet(-1L, jM180d);
        }
        int length = (1 << q52.values().length) - 1;
        do {
            atomicInteger = f117h;
            i = atomicInteger.get();
            iOrdinal = (1 << q52Var.ordinal()) | i;
            if (i == iOrdinal) {
                break;
            }
        } while (!atomicInteger.compareAndSet(i, iOrdinal));
        if (iOrdinal == length) {
            f116g.compareAndSet(-1L, jM180d);
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m180d() {
        try {
            return SystemClock.uptimeMillis();
        } catch (RuntimeException unused) {
            return System.nanoTime() / 1000000;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m181e() {
        AtomicLong atomicLong = f111b;
        long j = atomicLong.get();
        Long lValueOf = Long.valueOf(j);
        if (j == -1) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : f112c.get();
        C0012b c0012bM183a = f124o.m183a();
        C0012b c0012bM183a2 = f125p.m183a();
        StringBuilder sb = new StringBuilder("startup_timeline pools=");
        sb.append(f113d);
        sb.append(" choice=\"");
        sb.append(f114e);
        sb.append("\" pools_chosen_ms=");
        sb.append(m182f(jLongValue, f112c.get()));
        sb.append(" io_ready_ms=");
        sb.append(m182f(jLongValue, f115f.get()));
        sb.append(" lanes_ready_ms=");
        sb.append(m182f(jLongValue, f116g.get()));
        sb.append(" init_attempts=");
        sb.append(f118i.get());
        sb.append(" init_queued_ms=");
        sb.append(m182f(jLongValue, f119j.get()));
        sb.append(" init_started_ms=");
        sb.append(m182f(jLongValue, f120k.get()));
        sb.append(" init_ended_ms=");
        sb.append(m182f(jLongValue, f121l.get()));
        sb.append(" init_result=");
        sb.append(f122m);
        sb.append(" main_wait_ms=");
        sb.append(c0012bM183a.f130a);
        sb.append(" main_waits=");
        sb.append(c0012bM183a.f131b);
        sb.append(c0012bM183a.m185a("main_wait"));
        sb.append(" main_lane_build_ms=");
        sb.append(c0012bM183a2.f130a);
        sb.append(c0012bM183a2.m185a("main_lane_build"));
        sb.append(" origin=");
        sb.append(atomicLong.get() != -1 ? "process" : "pools");
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static final String m182f(long j, long j2) {
        return (j2 == -1 || j == -1) ? "-" : String.valueOf(j2 - j);
    }
}
