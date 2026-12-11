package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import io.ktor.util.date.GMTDateParser;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pa0 implements Executor, Closeable {
    public static final ma0 Companion = new ma0();

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ AtomicLongFieldUpdater f13270w = AtomicLongFieldUpdater.newUpdater(pa0.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ AtomicLongFieldUpdater f13271x = AtomicLongFieldUpdater.newUpdater(pa0.class, "controlState$volatile");

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13272y = AtomicIntegerFieldUpdater.newUpdater(pa0.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: z */
    public static final po5 f13273z = new po5("NOT_IN_STACK", 5);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a */
    public final int f13274a;

    /* JADX INFO: renamed from: b */
    public final int f13275b;

    /* JADX INFO: renamed from: c */
    public final long f13276c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d */
    public final String f13277d;

    /* JADX INFO: renamed from: e */
    public final md1 f13278e;

    /* JADX INFO: renamed from: f */
    public final md1 f13279f;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: v */
    public final so3 f13280v;

    public pa0(int i, int i2, long j, String str) {
        this.f13274a = i;
        this.f13275b = i2;
        this.f13276c = j;
        this.f13277d = str;
        if (i < 1) {
            C0522cg.m1951k(vc4.m10662o(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            C0522cg.m1951k(n32.m7628d(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            C0522cg.m1951k(vc4.m10662o(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            C0522cg.m1951k(n32.m7631g(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.f13278e = new md1();
        this.f13279f = new md1();
        this.f13280v = new so3((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m8809o(pa0 pa0Var, Runnable runnable, int i) {
        pa0Var.m8812i(runnable, false, (i & 4) == 0);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m8810L() {
        pa0 pa0Var;
        po5 po5Var;
        int iM7700b;
        while (true) {
            long j = f13270w.get(this);
            na0 na0Var = (na0) this.f13280v.m9895b((int) (2097151 & j));
            if (na0Var == null) {
                na0Var = null;
                pa0Var = this;
            } else {
                long j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
                Object objM7701c = na0Var.m7701c();
                while (true) {
                    po5Var = f13273z;
                    if (objM7701c == po5Var) {
                        iM7700b = -1;
                        break;
                    }
                    if (objM7701c == null) {
                        iM7700b = 0;
                        break;
                    }
                    na0 na0Var2 = (na0) objM7701c;
                    iM7700b = na0Var2.m7700b();
                    if (iM7700b != 0) {
                        break;
                    }
                    objM7701c = na0Var2.m7701c();
                    j = j;
                }
                if (iM7700b >= 0) {
                    pa0 pa0Var2 = this;
                    boolean zCompareAndSet = f13270w.compareAndSet(pa0Var2, j, ((long) iM7700b) | j2);
                    pa0Var = pa0Var2;
                    if (zCompareAndSet) {
                        na0Var.m7705g(po5Var);
                    }
                    this = pa0Var;
                } else {
                    continue;
                }
            }
            if (na0Var == null) {
                return false;
            }
            if (na0.f11059x.compareAndSet(na0Var, -1, 0)) {
                LockSupport.unpark(na0Var);
                return true;
            }
            this = pa0Var;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m8811b() {
        synchronized (this.f13280v) {
            try {
                if (f13272y.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f13271x;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.f13274a) {
                    return 0;
                }
                if (i >= this.f13275b) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.f13280v.m9895b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                na0 na0Var = new na0(this, i3);
                this.f13280v.m9896c(i3, na0Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                na0Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        mc4 mc4VarM7699a;
        if (f13272y.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            na0 na0Var = threadCurrentThread instanceof na0 ? (na0) threadCurrentThread : null;
            if (na0Var == null || na0Var.f11067w != this) {
                na0Var = null;
            }
            synchronized (this.f13280v) {
                i = (int) (f13271x.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objM9895b = this.f13280v.m9895b(i2);
                    objM9895b.getClass();
                    na0 na0Var2 = (na0) objM9895b;
                    if (na0Var2 != na0Var) {
                        while (na0Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(na0Var2);
                            na0Var2.join(10000L);
                        }
                        nx4 nx4Var = na0Var2.f11060a;
                        md1 md1Var = this.f13279f;
                        nx4Var.getClass();
                        mc4 mc4Var = (mc4) nx4.f11442b.getAndSet(nx4Var, null);
                        if (mc4Var != null) {
                            md1Var.m2956a(mc4Var);
                        }
                        while (true) {
                            mc4 mc4VarM7889b = nx4Var.m7889b();
                            if (mc4VarM7889b == null) {
                                break;
                            } else {
                                md1Var.m2956a(mc4VarM7889b);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.f13279f.m2957b();
            this.f13278e.m2957b();
            while (true) {
                if (na0Var != null) {
                    mc4VarM7699a = na0Var.m7699a(true);
                    if (mc4VarM7699a == null) {
                        mc4VarM7699a = (mc4) this.f13278e.m2959d();
                        if (mc4VarM7699a == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    mc4VarM7699a = (mc4) this.f13278e.m2959d();
                    if (mc4VarM7699a == null && (mc4VarM7699a = (mc4) this.f13279f.m2959d()) == null) {
                        break;
                    }
                }
                try {
                    mc4VarM7699a.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (na0Var != null) {
                na0Var.m7706h(oa0.f11684e);
            }
            f13270w.set(this, 0L);
            f13271x.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m8809o(this, runnable, 6);
    }

    /* JADX INFO: renamed from: i */
    public final void m8812i(Runnable runnable, boolean z, boolean z2) {
        mc4 oc4Var;
        oa0 oa0Var;
        qc4.f14079f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof mc4) {
            oc4Var = (mc4) runnable;
            oc4Var.f10490a = jNanoTime;
            oc4Var.f10491b = z;
        } else {
            oc4Var = new oc4(runnable, jNanoTime, z);
        }
        boolean z3 = oc4Var.f10491b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f13271x;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        na0 na0Var = threadCurrentThread instanceof na0 ? (na0) threadCurrentThread : null;
        if (na0Var == null || na0Var.f11067w != this) {
            na0Var = null;
        }
        if (na0Var != null && (oa0Var = na0Var.f11062c) != oa0.f11684e && (oc4Var.f10491b || oa0Var != oa0.f11681b)) {
            na0Var.f11066v = true;
            nx4 nx4Var = na0Var.f11060a;
            if (z2) {
                oc4Var = nx4Var.m7888a(oc4Var);
            } else {
                nx4Var.getClass();
                mc4 mc4Var = (mc4) nx4.f11442b.getAndSet(nx4Var, oc4Var);
                oc4Var = mc4Var == null ? null : nx4Var.m7888a(mc4Var);
            }
        }
        if (oc4Var != null) {
            if (!(oc4Var.f10491b ? this.f13279f.m2956a(oc4Var) : this.f13278e.m2956a(oc4Var))) {
                throw new RejectedExecutionException(vc4.m10665r(new StringBuilder(), this.f13277d, " was terminated"));
            }
        }
        if (z3) {
            if (m8810L() || m8814z(jAddAndGet)) {
                return;
            }
            m8810L();
            return;
        }
        if (m8810L() || m8814z(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m8810L();
    }

    /* JADX INFO: renamed from: p */
    public final void m8813p(na0 na0Var, int i, int i2) {
        while (true) {
            long j = f13270w.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objM7701c = na0Var.m7701c();
                    while (true) {
                        if (objM7701c == f13273z) {
                            i3 = -1;
                            break;
                        }
                        if (objM7701c == null) {
                            i3 = 0;
                            break;
                        }
                        na0 na0Var2 = (na0) objM7701c;
                        int iM7700b = na0Var2.m7700b();
                        if (iM7700b != 0) {
                            i3 = iM7700b;
                            break;
                        }
                        objM7701c = na0Var2.m7701c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                pa0 pa0Var = this;
                if (f13270w.compareAndSet(pa0Var, j, ((long) i3) | j2)) {
                    return;
                } else {
                    this = pa0Var;
                }
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        so3 so3Var = this.f13280v;
        int iM9894a = so3Var.m9894a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iM9894a; i6++) {
            na0 na0Var = (na0) so3Var.m9895b(i6);
            if (na0Var != null) {
                nx4 nx4Var = na0Var.f11060a;
                nx4Var.getClass();
                int i7 = nx4.f11442b.get(nx4Var) != null ? (nx4.f11443c.get(nx4Var) - nx4.f11444d.get(nx4Var)) + 1 : nx4.f11443c.get(nx4Var) - nx4.f11444d.get(nx4Var);
                int iOrdinal = na0Var.f11062c.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append(GMTDateParser.DAY_OF_MONTH);
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        C0522cg.m1945e();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = f13271x.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f13277d);
        sb4.append('@');
        sb4.append(lh0.m7241z(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.f13274a;
        sb4.append(i8);
        sb4.append(", max = ");
        sb4.append(this.f13275b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f13278e.m2958c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f13279f.m2958c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    /* JADX INFO: renamed from: z */
    public final boolean m8814z(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.f13274a;
        if (i < i2) {
            int iM8811b = m8811b();
            if (iM8811b == 1 && i2 > 1) {
                m8811b();
            }
            if (iM8811b > 0) {
                return true;
            }
        }
        return false;
    }
}
