package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class na0 extends Thread {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11059x = AtomicIntegerFieldUpdater.newUpdater(na0.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: a */
    public final nx4 f11060a;

    /* JADX INFO: renamed from: b */
    public final bm3 f11061b;

    /* JADX INFO: renamed from: c */
    public oa0 f11062c;

    /* JADX INFO: renamed from: d */
    public long f11063d;

    /* JADX INFO: renamed from: e */
    public long f11064e;

    /* JADX INFO: renamed from: f */
    public int f11065f;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: v */
    public boolean f11066v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ pa0 f11067w;
    private volatile /* synthetic */ int workerCtl$volatile;

    public na0(pa0 pa0Var, int i) {
        this.f11067w = pa0Var;
        setDaemon(true);
        setContextClassLoader(pa0.class.getClassLoader());
        this.f11060a = new nx4();
        this.f11061b = new bm3();
        this.f11062c = oa0.f11683d;
        this.nextParkedWorker = pa0.f13273z;
        int iNanoTime = (int) System.nanoTime();
        this.f11065f = iNanoTime == 0 ? 42 : iNanoTime;
        m7704f(i);
    }

    /* JADX INFO: renamed from: a */
    public final mc4 m7699a(boolean z) {
        mc4 mc4VarM7703e;
        mc4 mc4VarM7703e2;
        long j;
        oa0 oa0Var = this.f11062c;
        pa0 pa0Var = this.f11067w;
        mc4 mc4Var = null;
        nx4 nx4Var = this.f11060a;
        oa0 oa0Var2 = oa0.f11680a;
        if (oa0Var != oa0Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = pa0.f13271x;
            do {
                j = atomicLongFieldUpdater.get(pa0Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    nx4Var.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = nx4.f11442b;
                        mc4 mc4Var2 = (mc4) atomicReferenceFieldUpdater.get(nx4Var);
                        if (mc4Var2 == null || !mc4Var2.f10491b) {
                            int i = nx4.f11444d.get(nx4Var);
                            int i2 = nx4.f11443c.get(nx4Var);
                            while (i != i2 && nx4.f11445e.get(nx4Var) != 0) {
                                i2--;
                                mc4 mc4VarM7890c = nx4Var.m7890c(i2, true);
                                if (mc4VarM7890c != null) {
                                    mc4Var = mc4VarM7890c;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(nx4Var, mc4Var2, null)) {
                                mc4Var = mc4Var2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(nx4Var) == mc4Var2);
                    }
                    if (mc4Var != null) {
                        return mc4Var;
                    }
                    mc4 mc4Var3 = (mc4) pa0Var.f13279f.m2959d();
                    return mc4Var3 == null ? m7707i(1) : mc4Var3;
                }
            } while (!pa0.f13271x.compareAndSet(pa0Var, j, j - 4398046511104L));
            this.f11062c = oa0Var2;
        }
        if (z) {
            boolean z2 = m7702d(pa0Var.f13274a * 2) == 0;
            if (z2 && (mc4VarM7703e2 = m7703e()) != null) {
                return mc4VarM7703e2;
            }
            nx4Var.getClass();
            mc4 mc4VarM7889b = (mc4) nx4.f11442b.getAndSet(nx4Var, null);
            if (mc4VarM7889b == null) {
                mc4VarM7889b = nx4Var.m7889b();
            }
            if (mc4VarM7889b != null) {
                return mc4VarM7889b;
            }
            if (!z2 && (mc4VarM7703e = m7703e()) != null) {
                return mc4VarM7703e;
            }
        } else {
            mc4 mc4VarM7703e3 = m7703e();
            if (mc4VarM7703e3 != null) {
                return mc4VarM7703e3;
            }
        }
        return m7707i(3);
    }

    /* JADX INFO: renamed from: b */
    public final int m7700b() {
        return this.indexInArray;
    }

    /* JADX INFO: renamed from: c */
    public final Object m7701c() {
        return this.nextParkedWorker;
    }

    /* JADX INFO: renamed from: d */
    public final int m7702d(int i) {
        int i2 = this.f11065f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f11065f = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    /* JADX INFO: renamed from: e */
    public final mc4 m7703e() {
        int iM7702d = m7702d(2);
        pa0 pa0Var = this.f11067w;
        md1 md1Var = pa0Var.f13279f;
        md1 md1Var2 = pa0Var.f13278e;
        if (iM7702d == 0) {
            mc4 mc4Var = (mc4) md1Var2.m2959d();
            return mc4Var != null ? mc4Var : (mc4) md1Var.m2959d();
        }
        mc4 mc4Var2 = (mc4) md1Var.m2959d();
        return mc4Var2 != null ? mc4Var2 : (mc4) md1Var2.m2959d();
    }

    /* JADX INFO: renamed from: f */
    public final void m7704f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11067w.f13277d);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    /* JADX INFO: renamed from: g */
    public final void m7705g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7706h(oa0 oa0Var) {
        oa0 oa0Var2 = this.f11062c;
        boolean z = oa0Var2 == oa0.f11680a;
        if (z) {
            pa0.f13271x.addAndGet(this.f11067w, 4398046511104L);
        }
        if (oa0Var2 != oa0Var) {
            this.f11062c = oa0Var;
        }
        return z;
    }

    /* JADX INFO: renamed from: i */
    public final mc4 m7707i(int i) {
        long j;
        mc4 mc4VarM7889b;
        long j2;
        long j3;
        mc4 mc4Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = pa0.f13271x;
        pa0 pa0Var = this.f11067w;
        int i2 = (int) (atomicLongFieldUpdater.get(pa0Var) & 2097151);
        mc4 mc4Var2 = null;
        if (i2 < 2) {
            return null;
        }
        int iM7702d = m7702d(i2);
        int i3 = 0;
        long jMin = Long.MAX_VALUE;
        while (i3 < i2) {
            iM7702d++;
            if (iM7702d > i2) {
                iM7702d = 1;
            }
            na0 na0Var = (na0) pa0Var.f13280v.m9895b(iM7702d);
            if (na0Var != null && na0Var != this) {
                nx4 nx4Var = na0Var.f11060a;
                nx4Var.getClass();
                if (i != 3) {
                    boolean z = i == 1;
                    int i4 = nx4.f11444d.get(nx4Var);
                    int i5 = nx4.f11443c.get(nx4Var);
                    while (true) {
                        if (i4 != i5) {
                            j = 0;
                            if (!z || nx4.f11445e.get(nx4Var) != 0) {
                                int i6 = i4 + 1;
                                mc4 mc4VarM7890c = nx4Var.m7890c(i4, z);
                                if (mc4VarM7890c != null) {
                                    mc4VarM7889b = mc4VarM7890c;
                                    break;
                                }
                                i4 = i6;
                            }
                        } else {
                            j = 0;
                        }
                        mc4VarM7889b = mc4Var2;
                        break;
                    }
                } else {
                    mc4VarM7889b = nx4Var.m7889b();
                    j = 0;
                }
                bm3 bm3Var = this.f11061b;
                if (mc4VarM7889b == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = nx4.f11442b;
                        mc4 mc4Var3 = (mc4) atomicReferenceFieldUpdater.get(nx4Var);
                        if (mc4Var3 == null) {
                            j2 = -1;
                        } else {
                            j2 = -1;
                            if (((mc4Var3.f10491b ? 1 : 2) & i) != 0) {
                                qc4.f14079f.getClass();
                                nx4 nx4Var2 = nx4Var;
                                long jNanoTime = System.nanoTime() - mc4Var3.f10490a;
                                long j4 = qc4.f14075b;
                                if (jNanoTime < j4) {
                                    j3 = j4 - jNanoTime;
                                    mc4Var = null;
                                    break;
                                }
                                do {
                                    mc4Var = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(nx4Var2, mc4Var3, null)) {
                                        bm3Var.f1638a = mc4Var3;
                                        j3 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(nx4Var2) == mc4Var3);
                                nx4Var = nx4Var2;
                                mc4Var2 = null;
                            }
                        }
                        j3 = -2;
                        mc4Var = mc4Var2;
                        break;
                    }
                } else {
                    bm3Var.f1638a = mc4VarM7889b;
                    mc4Var = mc4Var2;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    mc4 mc4Var4 = (mc4) bm3Var.f1638a;
                    bm3Var.f1638a = mc4Var;
                    return mc4Var4;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i3++;
            mc4Var2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f11064e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (pa0.f13272y.get(this.f11067w) != 1) {
                    oa0 oa0Var = this.f11062c;
                    oa0 oa0Var2 = oa0.f11684e;
                    if (oa0Var == oa0Var2) {
                        break loop0;
                    }
                    mc4 mc4VarM7699a = m7699a(this.f11066v);
                    if (mc4VarM7699a != null) {
                        this.f11064e = 0L;
                        pa0 pa0Var = this.f11067w;
                        this.f11063d = 0L;
                        if (this.f11062c == oa0.f11682c) {
                            this.f11062c = oa0.f11681b;
                        }
                        if (!mc4VarM7699a.f10491b) {
                            try {
                                mc4VarM7699a.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (m7706h(oa0.f11681b) && !pa0Var.m8810L() && !pa0Var.m8814z(pa0.f13271x.get(pa0Var))) {
                            pa0Var.m8810L();
                        }
                        try {
                            mc4VarM7699a.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        pa0.f13271x.addAndGet(pa0Var, -2097152L);
                        if (this.f11062c == oa0Var2) {
                            break;
                        }
                        this.f11062c = oa0.f11683d;
                        break;
                    }
                    this.f11066v = false;
                    if (this.f11064e == 0) {
                        Object obj = this.nextParkedWorker;
                        po5 po5Var = pa0.f13273z;
                        if (obj != po5Var) {
                            f11059x.set(this, -1);
                            while (this.nextParkedWorker != pa0.f13273z) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11059x;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                pa0 pa0Var2 = this.f11067w;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = pa0.f13272y;
                                if (atomicIntegerFieldUpdater2.get(pa0Var2) == 1) {
                                    break;
                                }
                                oa0 oa0Var3 = this.f11062c;
                                oa0 oa0Var4 = oa0.f11684e;
                                if (oa0Var3 == oa0Var4) {
                                    break;
                                }
                                m7706h(oa0.f11682c);
                                Thread.interrupted();
                                if (this.f11063d == 0) {
                                    j = 2097151;
                                    this.f11063d = System.nanoTime() + this.f11067w.f13276c;
                                } else {
                                    j = 2097151;
                                }
                                LockSupport.parkNanos(this.f11067w.f13276c);
                                if (System.nanoTime() - this.f11063d >= 0) {
                                    this.f11063d = 0L;
                                    pa0 pa0Var3 = this.f11067w;
                                    synchronized (pa0Var3.f13280v) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(pa0Var3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = pa0.f13271x;
                                                if (((int) (atomicLongFieldUpdater.get(pa0Var3) & j)) > pa0Var3.f13274a && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i = this.indexInArray;
                                                    m7704f(0);
                                                    pa0Var3.m8813p(this, i, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(pa0Var3) & j);
                                                    if (andDecrement != i) {
                                                        Object objM9895b = pa0Var3.f13280v.m9895b(andDecrement);
                                                        objM9895b.getClass();
                                                        na0 na0Var = (na0) objM9895b;
                                                        pa0Var3.f13280v.m9896c(i, na0Var);
                                                        na0Var.m7704f(i);
                                                        pa0Var3.m8813p(na0Var, andDecrement, i);
                                                    }
                                                    pa0Var3.f13280v.m9896c(andDecrement, null);
                                                    Unit unit = Unit.INSTANCE;
                                                    this.f11062c = oa0Var4;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } else {
                            pa0 pa0Var4 = this.f11067w;
                            if (this.nextParkedWorker == po5Var) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = pa0.f13270w;
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(pa0Var4);
                                    long j3 = (j2 + PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) & (-2097152);
                                    int i2 = this.indexInArray;
                                    this.nextParkedWorker = pa0Var4.f13280v.m9895b((int) (j2 & 2097151));
                                    pa0 pa0Var5 = pa0Var4;
                                    if (pa0.f13270w.compareAndSet(pa0Var5, j2, j3 | ((long) i2))) {
                                        break;
                                    } else {
                                        pa0Var4 = pa0Var5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z) {
                            m7706h(oa0.f11682c);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f11064e);
                            this.f11064e = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        m7706h(oa0.f11684e);
    }
}
