package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: ws */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class C2972ws implements InterfaceC2437kw {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicLongFieldUpdater f18517b = AtomicLongFieldUpdater.newUpdater(C2972ws.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f18518c = AtomicLongFieldUpdater.newUpdater(C2972ws.class, "receivers$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f18519d = AtomicLongFieldUpdater.newUpdater(C2972ws.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f18520e = AtomicLongFieldUpdater.newUpdater(C2972ws.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f18521f = AtomicReferenceFieldUpdater.newUpdater(C2972ws.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f18522v = AtomicReferenceFieldUpdater.newUpdater(C2972ws.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f18523w = AtomicReferenceFieldUpdater.newUpdater(C2972ws.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f18524x = AtomicReferenceFieldUpdater.newUpdater(C2972ws.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f18525y = AtomicReferenceFieldUpdater.newUpdater(C2972ws.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a */
    public final int f18526a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public C2972ws(int i) {
        this.f18526a = i;
        if (i < 0) {
            C0522cg.m1951k(vc4.m10662o(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        C1405ex c1405ex = AbstractC3058ys.f19963a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f18519d.get(this);
        C1405ex c1405ex2 = new C1405ex(0L, null, this, 3);
        this.sendSegment$volatile = c1405ex2;
        this.receiveSegment$volatile = c1405ex2;
        if (m11077r()) {
            c1405ex2 = AbstractC3058ys.f19963a;
            c1405ex2.getClass();
        }
        this.bufferEndSegment$volatile = c1405ex2;
        this._closeCause$volatile = AbstractC3058ys.f19981s;
    }

    /* JADX INFO: renamed from: a */
    public static final C1405ex m11061a(C2972ws c2972ws, long j, C1405ex c1405ex) {
        Object objM11648k;
        C2972ws c2972ws2;
        C1405ex c1405ex2 = AbstractC3058ys.f19963a;
        C3014xs c3014xs = C3014xs.f19146a;
        loop0: while (true) {
            objM11648k = yk3.m11648k(c1405ex, j, c3014xs);
            if (!jd1.m6412R(objM11648k)) {
                zv3 zv3VarM6408L = jd1.m6408L(objM11648k);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18521f;
                    zv3 zv3Var = (zv3) atomicReferenceFieldUpdater.get(c2972ws);
                    if (zv3Var.f20778c >= zv3VarM6408L.f20778c) {
                        break loop0;
                    }
                    if (!zv3VarM6408L.m12090j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c2972ws, zv3Var, zv3VarM6408L)) {
                            if (!zv3Var.m12088f()) {
                                break loop0;
                            }
                            zv3Var.m1843e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(c2972ws) == zv3Var);
                    if (zv3VarM6408L.m12088f()) {
                        zv3VarM6408L.m1843e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zM6412R = jd1.m6412R(objM11648k);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18518c;
        if (zM6412R) {
            c2972ws.isClosedForSend();
            if (c1405ex.f20778c * ((long) AbstractC3058ys.f19964b) < atomicLongFieldUpdater.get(c2972ws)) {
                c1405ex.m1840b();
                return null;
            }
        } else {
            C1405ex c1405ex3 = (C1405ex) jd1.m6408L(objM11648k);
            long j2 = c1405ex3.f20778c;
            if (j2 <= j) {
                return c1405ex3;
            }
            long j3 = ((long) AbstractC3058ys.f19964b) * j2;
            while (true) {
                long j4 = f18517b.get(c2972ws);
                long j5 = 1152921504606846975L & j4;
                if (j5 >= j3) {
                    c2972ws2 = c2972ws;
                    break;
                }
                c2972ws2 = c2972ws;
                if (f18517b.compareAndSet(c2972ws2, j4, (((long) ((int) (j4 >> 60))) << 60) + j5)) {
                    break;
                }
                c2972ws = c2972ws2;
            }
            if (j2 * ((long) AbstractC3058ys.f19964b) < atomicLongFieldUpdater.get(c2972ws2)) {
                c1405ex3.m1840b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m11062c(C2972ws c2972ws, Object obj, C2891uv c2891uv) {
        c2891uv.resumeWith(Result.m12273constructorimpl(new Result.Failure(c2972ws.m11074m())));
    }

    /* JADX INFO: renamed from: d */
    public static final int m11063d(C2972ws c2972ws, C1405ex c1405ex, int i, Object obj, long j, Object obj2, boolean z) {
        c1405ex.m3474n(i, obj);
        if (z) {
            return c2972ws.m11083y(c1405ex, i, obj, j, obj2, z);
        }
        Object objM3472l = c1405ex.m3472l(i);
        if (objM3472l == null) {
            if (c2972ws.m11066e(j)) {
                if (c1405ex.m3471k(i, null, AbstractC3058ys.f19966d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c1405ex.m3471k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM3472l instanceof mt4) {
            c1405ex.m3474n(i, null);
            if (c2972ws.m11081v(objM3472l, obj)) {
                c1405ex.m3475o(i, AbstractC3058ys.f19971i);
                return 0;
            }
            po5 po5Var = AbstractC3058ys.f19973k;
            if (c1405ex.f4636f.getAndSet((i * 2) + 1, po5Var) == po5Var) {
                return 5;
            }
            c1405ex.m3473m(i, true);
            return 5;
        }
        return c2972ws.m11083y(c1405ex, i, obj, j, obj2, z);
    }

    /* JADX INFO: renamed from: o */
    public static void m11064o(C2972ws c2972ws) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18520e;
        if ((atomicLongFieldUpdater.addAndGet(c2972ws, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c2972ws) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static boolean m11065w(Object obj) {
        if (!(obj instanceof InterfaceC2810sv)) {
            ff0.m3611f(obj, "Unexpected waiter: ");
            return false;
        }
        InterfaceC2810sv interfaceC2810sv = (InterfaceC2810sv) obj;
        Unit unit = Unit.INSTANCE;
        C1405ex c1405ex = AbstractC3058ys.f19963a;
        po5 po5VarMo3439a = interfaceC2810sv.mo3439a(unit, null);
        if (po5VarMo3439a == null) {
            return false;
        }
        interfaceC2810sv.mo3442d(po5VarMo3439a);
        return true;
    }

    @Override // p000.pl3
    /* JADX INFO: renamed from: b */
    public final Object mo7874b() {
        C1405ex c1405ex;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18518c;
        long j = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f18517b;
        long j2 = atomicLongFieldUpdater2.get(this);
        if (m11076p(j2, true)) {
            C0497bx c0497bx = C1334dx.Companion;
            Throwable thM11072k = m11072k();
            c0497bx.getClass();
            return new C0449ax(thM11072k);
        }
        long j3 = j2 & 1152921504606846975L;
        C1289cx c1289cx = C1334dx.f3939b;
        if (j >= j3) {
            C1334dx.Companion.getClass();
            return c1289cx;
        }
        Object obj = AbstractC3058ys.f19973k;
        C1405ex c1405ex2 = (C1405ex) f18522v.get(this);
        while (!this.m11076p(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = AbstractC3058ys.f19964b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (c1405ex2.f20778c != j5) {
                C1405ex c1405exM11071j = this.m11071j(j5, c1405ex2);
                if (c1405exM11071j == null) {
                    continue;
                } else {
                    c1405ex = c1405exM11071j;
                }
            } else {
                c1405ex = c1405ex2;
            }
            C2972ws c2972ws = this;
            Object objM11082x = c2972ws.m11082x(c1405ex, i, andIncrement, obj);
            c1405ex2 = c1405ex;
            if (objM11082x == AbstractC3058ys.f19975m) {
                mt4 mt4Var = obj instanceof mt4 ? (mt4) obj : null;
                if (mt4Var != null) {
                    mt4Var.mo3440b(c1405ex2, i);
                }
                c2972ws.m11084z(andIncrement);
                c1405ex2.m12089i();
                C1334dx.Companion.getClass();
                return c1289cx;
            }
            if (objM11082x != AbstractC3058ys.f19977o) {
                if (objM11082x == AbstractC3058ys.f19976n) {
                    C0522cg.m1953m("unexpected");
                    return null;
                }
                c1405ex2.m1840b();
                C1334dx.Companion.getClass();
                return objM11082x;
            }
            if (andIncrement < c2972ws.m11075n()) {
                c1405ex2.m1840b();
            }
            this = c2972ws;
        }
        C0497bx c0497bx2 = C1334dx.Companion;
        Throwable thM11072k2 = this.m11072k();
        c0497bx2.getClass();
        return new C0449ax(thM11072k2);
    }

    @Override // p000.pl3
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m11067f(cancellationException, true);
    }

    @Override // p000.nw3
    public final boolean close(Throwable th) {
        return m11067f(th, false);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m11066e(long j) {
        return j < f18519d.get(this) || j < f18518c.get(this) + ((long) this.f18526a);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11067f(Throwable th, boolean z) {
        C2972ws c2972ws;
        boolean z2;
        long j;
        long j2;
        Object obj;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18517b;
        if (!z) {
            c2972ws = this;
            break;
        }
        while (true) {
            long j4 = atomicLongFieldUpdater.get(this);
            if (((int) (j4 >> 60)) != 0) {
                c2972ws = this;
                break;
            }
            C1405ex c1405ex = AbstractC3058ys.f19963a;
            c2972ws = this;
            if (atomicLongFieldUpdater.compareAndSet(c2972ws, j4, (j4 & 1152921504606846975L) + 1152921504606846976L)) {
                break;
            }
            this = c2972ws;
        }
        po5 po5Var = AbstractC3058ys.f19981s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18524x;
            if (atomicReferenceFieldUpdater.compareAndSet(c2972ws, po5Var, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(c2972ws) != po5Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j3 = atomicLongFieldUpdater.get(c2972ws);
            } while (!atomicLongFieldUpdater.compareAndSet(c2972ws, j3, 3458764513820540928L + (j3 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(c2972ws);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = (j & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (j & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(c2972ws, j, j2));
        }
        c2972ws.isClosedForSend();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f18525y;
                obj = atomicReferenceFieldUpdater2.get(c2972ws);
                po5 po5Var2 = obj == null ? AbstractC3058ys.f19979q : AbstractC3058ys.f19980r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(c2972ws, obj, po5Var2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(c2972ws) == obj);
            }
            if (obj != null) {
                im4.m4988g(1, obj);
                ((n91) obj).invoke(c2972ws.m11072k());
                return z2;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: g */
    public final C1405ex m11068g(long j) {
        Object objM10193u;
        long j2;
        Object obj = f18523w.get(this);
        C1405ex c1405ex = (C1405ex) f18521f.get(this);
        if (c1405ex.f20778c > ((C1405ex) obj).f20778c) {
            obj = c1405ex;
        }
        C1405ex c1405ex2 = (C1405ex) f18522v.get(this);
        if (c1405ex2.f20778c > ((C1405ex) obj).f20778c) {
            obj = c1405ex2;
        }
        c60 c60Var = (c60) obj;
        loop0: while (true) {
            c60Var.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c60.f2062a;
            Object obj2 = atomicReferenceFieldUpdater.get(c60Var);
            po5 po5Var = yk3.f19808b;
            objM10193u = null;
            if (obj2 == po5Var) {
                break;
            }
            c60 c60Var2 = (c60) obj2;
            if (c60Var2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c60Var, null, po5Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c60Var) == null);
            } else {
                c60Var = c60Var2;
            }
        }
        C1405ex c1405ex3 = (C1405ex) c60Var;
        if (mo6691q()) {
            C1405ex c1405ex4 = c1405ex3;
            loop2: while (true) {
                int i = AbstractC3058ys.f19964b - 1;
                while (true) {
                    if (-1 < i) {
                        j2 = (c1405ex4.f20778c * ((long) AbstractC3058ys.f19964b)) + ((long) i);
                        if (j2 >= f18518c.get(this)) {
                            while (true) {
                                Object objM3472l = c1405ex4.m3472l(i);
                                if (objM3472l != null && objM3472l != AbstractC3058ys.f19967e) {
                                    if (objM3472l != AbstractC3058ys.f19966d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (c1405ex4.m3471k(i, objM3472l, AbstractC3058ys.f19974l)) {
                                    c1405ex4.m12089i();
                                    break;
                                }
                            }
                            i--;
                        }
                    } else {
                        c1405ex4 = (C1405ex) ((c60) c60.f2063b.get(c1405ex4));
                        if (c1405ex4 == null) {
                        }
                    }
                    j2 = -1;
                    break;
                }
            }
            if (j2 != -1) {
                m11069h(j2);
            }
        }
        loop5: for (C1405ex c1405ex5 = c1405ex3; c1405ex5 != null; c1405ex5 = (C1405ex) ((c60) c60.f2063b.get(c1405ex5))) {
            for (int i2 = AbstractC3058ys.f19964b - 1; -1 < i2; i2--) {
                if ((c1405ex5.f20778c * ((long) AbstractC3058ys.f19964b)) + ((long) i2) < j) {
                    break loop5;
                }
                while (true) {
                    Object objM3472l2 = c1405ex5.m3472l(i2);
                    if (objM3472l2 != null && objM3472l2 != AbstractC3058ys.f19967e) {
                        if (!(objM3472l2 instanceof ot4)) {
                            if (!(objM3472l2 instanceof mt4)) {
                                break;
                            }
                            if (c1405ex5.m3471k(i2, objM3472l2, AbstractC3058ys.f19974l)) {
                                objM10193u = tx3.m10193u(objM10193u, objM3472l2);
                                c1405ex5.m3473m(i2, true);
                                break;
                            }
                        } else {
                            if (c1405ex5.m3471k(i2, objM3472l2, AbstractC3058ys.f19974l)) {
                                objM10193u = tx3.m10193u(objM10193u, ((ot4) objM3472l2).f12911a);
                                c1405ex5.m3473m(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (c1405ex5.m3471k(i2, objM3472l2, AbstractC3058ys.f19974l)) {
                            c1405ex5.m12089i();
                            break;
                        }
                    }
                }
            }
        }
        if (objM10193u != null) {
            if (!(objM10193u instanceof ArrayList)) {
                m11080u((mt4) objM10193u, true);
                return c1405ex3;
            }
            ArrayList arrayList = (ArrayList) objM10193u;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m11080u((mt4) arrayList.get(size), true);
            }
        }
        return c1405ex3;
    }

    /* JADX INFO: renamed from: h */
    public final void m11069h(long j) {
        C1405ex c1405ex = (C1405ex) f18522v.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f18518c;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(((long) this.f18526a) + j2, f18519d.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j2, 1 + j2)) {
                long j3 = AbstractC3058ys.f19964b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (c1405ex.f20778c != j4) {
                    C1405ex c1405exM11071j = this.m11071j(j4, c1405ex);
                    if (c1405exM11071j != null) {
                        c1405ex = c1405exM11071j;
                    }
                }
                C1405ex c1405ex2 = c1405ex;
                if (this.m11082x(c1405ex2, i, j2, null) != AbstractC3058ys.f19977o || j2 < this.m11075n()) {
                    c1405ex2.m1840b();
                }
                c1405ex = c1405ex2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11070i() {
        Object objM11648k;
        if (m11077r()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18523w;
        C1405ex c1405ex = (C1405ex) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f18519d.getAndIncrement(this);
            long j = andIncrement / ((long) AbstractC3058ys.f19964b);
            if (m11075n() <= andIncrement) {
                if (c1405ex.f20778c < j && c1405ex.m1841c() != null) {
                    m11078s(j, c1405ex);
                }
                m11064o(this);
                return;
            }
            if (c1405ex.f20778c != j) {
                C3014xs c3014xs = C3014xs.f19146a;
                while (true) {
                    objM11648k = yk3.m11648k(c1405ex, j, c3014xs);
                    if (!jd1.m6412R(objM11648k)) {
                        zv3 zv3VarM6408L = jd1.m6408L(objM11648k);
                        while (true) {
                            zv3 zv3Var = (zv3) atomicReferenceFieldUpdater.get(this);
                            if (zv3Var.f20778c >= zv3VarM6408L.f20778c) {
                                break;
                            }
                            if (!zv3VarM6408L.m12090j()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, zv3Var, zv3VarM6408L)) {
                                    if (!zv3Var.m12088f()) {
                                        break;
                                    }
                                    zv3Var.m1843e();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == zv3Var);
                            if (zv3VarM6408L.m12088f()) {
                                zv3VarM6408L.m1843e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                C1405ex c1405ex2 = null;
                if (jd1.m6412R(objM11648k)) {
                    isClosedForSend();
                    m11078s(j, c1405ex);
                    m11064o(this);
                } else {
                    C1405ex c1405ex3 = (C1405ex) jd1.m6408L(objM11648k);
                    long j2 = c1405ex3.f20778c;
                    if (j2 > j) {
                        long j3 = j2 * ((long) AbstractC3058ys.f19964b);
                        if (f18519d.compareAndSet(this, 1 + andIncrement, j3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f18520e;
                            if ((atomicLongFieldUpdater.addAndGet(this, j3 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            m11064o(this);
                        }
                    } else {
                        c1405ex2 = c1405ex3;
                    }
                }
                if (c1405ex2 == null) {
                    continue;
                } else {
                    c1405ex = c1405ex2;
                }
            }
            int i = (int) (andIncrement % ((long) AbstractC3058ys.f19964b));
            Object objM3472l = c1405ex.m3472l(i);
            boolean z = objM3472l instanceof mt4;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f18518c;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !c1405ex.m3471k(i, objM3472l, AbstractC3058ys.f19969g)) {
                while (true) {
                    Object objM3472l2 = c1405ex.m3472l(i);
                    if (objM3472l2 instanceof mt4) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (c1405ex.m3471k(i, objM3472l2, new ot4((mt4) objM3472l2))) {
                                m11064o(this);
                                return;
                            }
                        } else if (c1405ex.m3471k(i, objM3472l2, AbstractC3058ys.f19969g)) {
                            if (!m11065w(objM3472l2)) {
                                c1405ex.m3475o(i, AbstractC3058ys.f19972j);
                                c1405ex.m12089i();
                                break;
                            } else {
                                c1405ex.m3475o(i, AbstractC3058ys.f19966d);
                                m11064o(this);
                                return;
                            }
                        }
                    } else {
                        if (objM3472l2 == AbstractC3058ys.f19972j) {
                            break;
                        }
                        if (objM3472l2 == null) {
                            if (c1405ex.m3471k(i, objM3472l2, AbstractC3058ys.f19967e)) {
                                m11064o(this);
                                return;
                            }
                        } else if (objM3472l2 == AbstractC3058ys.f19966d || objM3472l2 == AbstractC3058ys.f19970h || objM3472l2 == AbstractC3058ys.f19971i || objM3472l2 == AbstractC3058ys.f19973k || objM3472l2 == AbstractC3058ys.f19974l) {
                            m11064o(this);
                            return;
                        } else if (objM3472l2 != AbstractC3058ys.f19968f) {
                            ff0.m3611f(objM3472l2, "Unexpected cell state: ");
                            return;
                        }
                    }
                }
                m11064o(this);
            } else if (m11065w(objM3472l)) {
                c1405ex.m3475o(i, AbstractC3058ys.f19966d);
                m11064o(this);
                return;
            } else {
                c1405ex.m3475o(i, AbstractC3058ys.f19972j);
                c1405ex.m12089i();
                m11064o(this);
            }
        }
    }

    @Override // p000.nw3
    public final void invokeOnClose(n91 n91Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f18525y;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, n91Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            po5 po5Var = AbstractC3058ys.f19979q;
            if (obj != po5Var) {
                if (obj == AbstractC3058ys.f19980r) {
                    C0522cg.m1953m("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    ff0.m3611f(obj, "Another handler is already registered: ");
                    return;
                }
            }
            po5 po5Var2 = AbstractC3058ys.f19980r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, po5Var, po5Var2)) {
                    n91Var.invoke(m11072k());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == po5Var);
        }
    }

    @Override // p000.nw3
    public final boolean isClosedForSend() {
        return m11076p(f18517b.get(this), false);
    }

    @Override // p000.pl3
    public final C2930vs iterator() {
        return new C2930vs(this);
    }

    /* JADX INFO: renamed from: j */
    public final C1405ex m11071j(long j, C1405ex c1405ex) {
        Object objM11648k;
        C2972ws c2972ws;
        C1405ex c1405ex2 = AbstractC3058ys.f19963a;
        C3014xs c3014xs = C3014xs.f19146a;
        loop0: while (true) {
            objM11648k = yk3.m11648k(c1405ex, j, c3014xs);
            if (!jd1.m6412R(objM11648k)) {
                zv3 zv3VarM6408L = jd1.m6408L(objM11648k);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18522v;
                    zv3 zv3Var = (zv3) atomicReferenceFieldUpdater.get(this);
                    if (zv3Var.f20778c >= zv3VarM6408L.f20778c) {
                        break loop0;
                    }
                    if (!zv3VarM6408L.m12090j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, zv3Var, zv3VarM6408L)) {
                            if (!zv3Var.m12088f()) {
                                break loop0;
                            }
                            zv3Var.m1843e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == zv3Var);
                    if (zv3VarM6408L.m12088f()) {
                        zv3VarM6408L.m1843e();
                    }
                }
            } else {
                break;
            }
        }
        if (jd1.m6412R(objM11648k)) {
            isClosedForSend();
            if (c1405ex.f20778c * ((long) AbstractC3058ys.f19964b) < m11075n()) {
                c1405ex.m1840b();
                return null;
            }
        } else {
            C1405ex c1405ex3 = (C1405ex) jd1.m6408L(objM11648k);
            long j2 = c1405ex3.f20778c;
            if (!m11077r() && j <= f18519d.get(this) / ((long) AbstractC3058ys.f19964b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f18523w;
                    zv3 zv3Var2 = (zv3) atomicReferenceFieldUpdater2.get(this);
                    if (zv3Var2.f20778c >= j2 || !c1405ex3.m12090j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, zv3Var2, c1405ex3)) {
                            if (!zv3Var2.m12088f()) {
                                break loop3;
                            }
                            zv3Var2.m1843e();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == zv3Var2);
                    if (c1405ex3.m12088f()) {
                        c1405ex3.m1843e();
                    }
                }
            }
            if (j2 <= j) {
                return c1405ex3;
            }
            long j3 = j2 * ((long) AbstractC3058ys.f19964b);
            while (true) {
                long j4 = f18518c.get(this);
                if (j4 >= j3) {
                    c2972ws = this;
                    break;
                }
                c2972ws = this;
                if (f18518c.compareAndSet(c2972ws, j4, j3)) {
                    break;
                }
                this = c2972ws;
            }
            if (j2 * ((long) AbstractC3058ys.f19964b) < c2972ws.m11075n()) {
                c1405ex3.m1840b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final Throwable m11072k() {
        return (Throwable) f18524x.get(this);
    }

    /* JADX INFO: renamed from: l */
    public final Throwable m11073l() {
        Throwable thM11072k = m11072k();
        return thM11072k == null ? new s00("Channel was closed") : thM11072k;
    }

    /* JADX INFO: renamed from: m */
    public final Throwable m11074m() {
        Throwable thM11072k = m11072k();
        return thM11072k == null ? new t00("Channel was closed") : thM11072k;
    }

    /* JADX INFO: renamed from: n */
    public final long m11075n() {
        return f18517b.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m11076p(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f18518c;
            if (i == 2) {
                m11068g(1152921504606846975L & j);
                if (z) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18522v;
                        C1405ex c1405exM11071j = (C1405ex) atomicReferenceFieldUpdater.get(this);
                        long j2 = atomicLongFieldUpdater.get(this);
                        if (m11075n() <= j2) {
                            break;
                        }
                        long j3 = AbstractC3058ys.f19964b;
                        long j4 = j2 / j3;
                        if (c1405exM11071j.f20778c != j4 && (c1405exM11071j = m11071j(j4, c1405exM11071j)) == null) {
                            if (((C1405ex) atomicReferenceFieldUpdater.get(this)).f20778c < j4) {
                                break;
                            }
                        } else {
                            c1405exM11071j.m1840b();
                            int i2 = (int) (j2 % j3);
                            while (true) {
                                Object objM3472l = c1405exM11071j.m3472l(i2);
                                if (objM3472l != null && objM3472l != AbstractC3058ys.f19967e) {
                                    if (objM3472l != AbstractC3058ys.f19966d && (objM3472l == AbstractC3058ys.f19972j || objM3472l == AbstractC3058ys.f19974l || objM3472l == AbstractC3058ys.f19971i || objM3472l == AbstractC3058ys.f19970h || (objM3472l != AbstractC3058ys.f19969g && (objM3472l == AbstractC3058ys.f19968f || j2 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (c1405exM11071j.m3471k(i2, objM3472l, AbstractC3058ys.f19970h)) {
                                    m11070i();
                                    break;
                                }
                            }
                            f18518c.compareAndSet(this, j2, j2 + 1);
                        }
                    }
                }
            } else {
                if (i != 3) {
                    xh2.m11305k(n32.m7629e(i, "unexpected close status: "));
                    return false;
                }
                C1405ex c1405exM11068g = m11068g(1152921504606846975L & j);
                Object objM10193u = null;
                loop0: do {
                    for (int i3 = AbstractC3058ys.f19964b - 1; -1 < i3; i3--) {
                        long j5 = (c1405exM11068g.f20778c * ((long) AbstractC3058ys.f19964b)) + ((long) i3);
                        while (true) {
                            Object objM3472l2 = c1405exM11068g.m3472l(i3);
                            if (objM3472l2 == AbstractC3058ys.f19971i) {
                                break loop0;
                            }
                            if (objM3472l2 != AbstractC3058ys.f19966d) {
                                if (objM3472l2 != AbstractC3058ys.f19967e && objM3472l2 != null) {
                                    if (!(objM3472l2 instanceof mt4) && !(objM3472l2 instanceof ot4)) {
                                        po5 po5Var = AbstractC3058ys.f19969g;
                                        if (objM3472l2 == po5Var || objM3472l2 == AbstractC3058ys.f19968f) {
                                            break loop0;
                                        }
                                        if (objM3472l2 != po5Var) {
                                            break;
                                        }
                                    } else {
                                        if (j5 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        mt4 mt4Var = objM3472l2 instanceof ot4 ? ((ot4) objM3472l2).f12911a : (mt4) objM3472l2;
                                        if (c1405exM11068g.m3471k(i3, objM3472l2, AbstractC3058ys.f19974l)) {
                                            objM10193u = tx3.m10193u(objM10193u, mt4Var);
                                            c1405exM11068g.m3474n(i3, null);
                                            c1405exM11068g.m12089i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (c1405exM11068g.m3471k(i3, objM3472l2, AbstractC3058ys.f19974l)) {
                                        c1405exM11068g.m12089i();
                                        break;
                                    }
                                }
                            } else {
                                if (j5 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (c1405exM11068g.m3471k(i3, objM3472l2, AbstractC3058ys.f19974l)) {
                                    c1405exM11068g.m3474n(i3, null);
                                    c1405exM11068g.m12089i();
                                    break;
                                }
                            }
                        }
                    }
                    c1405exM11068g = (C1405ex) ((c60) c60.f2063b.get(c1405exM11068g));
                } while (c1405exM11068g != null);
                if (objM10193u != null) {
                    if (objM10193u instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objM10193u;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            m11080u((mt4) arrayList.get(size), false);
                        }
                    } else {
                        m11080u((mt4) objM10193u, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo6691q() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m11077r() {
        long j = f18519d.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    @Override // p000.pl3
    public final Object receive(Continuation continuation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18522v;
        C1405ex c1405ex = (C1405ex) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f18517b;
            boolean z = true;
            if (m11076p(atomicLongFieldUpdater.get(this), true)) {
                Throwable thM11073l = m11073l();
                int i = j54.f8192a;
                throw thM11073l;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f18518c;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j = AbstractC3058ys.f19964b;
            long j2 = andIncrement / j;
            int i2 = (int) (andIncrement % j);
            if (c1405ex.f20778c != j2) {
                C1405ex c1405exM11071j = m11071j(j2, c1405ex);
                if (c1405exM11071j == null) {
                    continue;
                } else {
                    c1405ex = c1405exM11071j;
                }
            }
            Object objM11082x = m11082x(c1405ex, i2, andIncrement, null);
            Object obj = AbstractC3058ys.f19975m;
            if (objM11082x == obj) {
                C0522cg.m1953m("unexpected");
                return null;
            }
            Object obj2 = AbstractC3058ys.f19977o;
            if (objM11082x != obj2) {
                if (objM11082x != AbstractC3058ys.f19976n) {
                    c1405ex.m1840b();
                    return objM11082x;
                }
                C2891uv c2891uvM4213n = gk5.m4213n(uz1.intercepted(continuation));
                try {
                    Object objM11082x2 = m11082x(c1405ex, i2, andIncrement, c2891uvM4213n);
                    if (objM11082x2 == obj) {
                        c2891uvM4213n.mo3440b(c1405ex, i2);
                    } else if (objM11082x2 == obj2) {
                        if (andIncrement < m11075n()) {
                            c1405ex.m1840b();
                        }
                        C1405ex c1405ex2 = (C1405ex) atomicReferenceFieldUpdater.get(this);
                        while (true) {
                            if (m11076p(atomicLongFieldUpdater.get(this), z)) {
                                c2891uvM4213n.resumeWith(Result.m12273constructorimpl(new Result.Failure(m11073l())));
                                break;
                            }
                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                            long j3 = AbstractC3058ys.f19964b;
                            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                            long j4 = andIncrement2 / j3;
                            int i3 = (int) (andIncrement2 % j3);
                            if (c1405ex2.f20778c != j4) {
                                C1405ex c1405exM11071j2 = m11071j(j4, c1405ex2);
                                if (c1405exM11071j2 == null) {
                                    continue;
                                } else {
                                    c1405ex2 = c1405exM11071j2;
                                }
                                atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                z = true;
                            }
                            Object objM11082x3 = m11082x(c1405ex2, i3, andIncrement2, c2891uvM4213n);
                            if (objM11082x3 == AbstractC3058ys.f19975m) {
                                c2891uvM4213n.mo3440b(c1405ex2, i3);
                                break;
                            }
                            if (objM11082x3 != AbstractC3058ys.f19977o) {
                                if (objM11082x3 == AbstractC3058ys.f19976n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c1405ex2.m1840b();
                                c2891uvM4213n.mo3441c(objM11082x3, null);
                                break;
                            }
                            if (andIncrement2 < m11075n()) {
                                c1405ex2.m1840b();
                            }
                            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                            z = true;
                        }
                    } else {
                        c1405ex.m1840b();
                        c2891uvM4213n.mo3441c(objM11082x2, null);
                    }
                    Object objM10477q = c2891uvM4213n.m10477q();
                    if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
                        continuation.getClass();
                    }
                    return objM10477q;
                } catch (Throwable th) {
                    c2891uvM4213n.m10483y();
                    throw th;
                }
            }
            if (andIncrement < m11075n()) {
                c1405ex.m1840b();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m11078s(long j, C1405ex c1405ex) {
        C1405ex c1405ex2;
        C1405ex c1405ex3;
        while (c1405ex.f20778c < j && (c1405ex3 = (C1405ex) c1405ex.m1841c()) != null) {
            c1405ex = c1405ex3;
        }
        while (true) {
            if (!c1405ex.mo1842d() || (c1405ex2 = (C1405ex) c1405ex.m1841c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18523w;
                    zv3 zv3Var = (zv3) atomicReferenceFieldUpdater.get(this);
                    if (zv3Var.f20778c >= c1405ex.f20778c) {
                        return;
                    }
                    if (!c1405ex.m12090j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, zv3Var, c1405ex)) {
                            if (zv3Var.m12088f()) {
                                zv3Var.m1843e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == zv3Var);
                    if (c1405ex.m12088f()) {
                        c1405ex.m1843e();
                    }
                }
            } else {
                c1405ex = c1405ex2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0160  */
    /* JADX WARN: Code duplicated, block: B:89:0x016a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0172 A[RETURN] */
    @Override // p000.nw3
    public Object send(Object obj, Continuation continuation) {
        Unit unit;
        Object objM10477q;
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18521f;
        C1405ex c1405ex = (C1405ex) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f18517b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zM11076p = m11076p(andIncrement, false);
            int i = AbstractC3058ys.f19964b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (c1405ex.f20778c != j3) {
                C1405ex c1405exM11061a = m11061a(this, j3, c1405ex);
                if (c1405exM11061a != null) {
                    c1405ex = c1405exM11061a;
                } else if (zM11076p) {
                    Object objM11079t = m11079t(obj, continuation);
                    if (objM11079t != vz1.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objM11079t;
                }
            }
            int iM11063d = m11063d(this, c1405ex, i2, obj, j, null, zM11076p);
            if (iM11063d == 0) {
                c1405ex.m1840b();
                break;
            }
            if (iM11063d != 1) {
                if (iM11063d == 2) {
                    if (!zM11076p) {
                        break;
                    }
                    c1405ex.m12089i();
                    Object objM11079t2 = m11079t(obj, continuation);
                    if (objM11079t2 != vz1.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objM11079t2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f18518c;
                if (iM11063d == 3) {
                    C2891uv c2891uvM4213n = gk5.m4213n(uz1.intercepted(continuation));
                    try {
                        int iM11063d2 = m11063d(this, c1405ex, i2, obj, j, c2891uvM4213n, false);
                        if (iM11063d2 == 0) {
                            c1405ex.m1840b();
                            unit = Unit.INSTANCE;
                        } else {
                            if (iM11063d2 != 1) {
                                if (iM11063d2 != 2) {
                                    if (iM11063d2 != 4) {
                                        String str = "unexpected";
                                        if (iM11063d2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c1405ex.m1840b();
                                        C1405ex c1405ex2 = (C1405ex) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j4 = andIncrement2 & 1152921504606846975L;
                                            boolean zM11076p2 = m11076p(andIncrement2, false);
                                            int i3 = AbstractC3058ys.f19964b;
                                            str = str;
                                            long j5 = i3;
                                            long j6 = j4 / j5;
                                            int i4 = (int) (j4 % j5);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (c1405ex2.f20778c != j6) {
                                                C1405ex c1405exM11061a2 = m11061a(this, j6, c1405ex2);
                                                if (c1405exM11061a2 != null) {
                                                    c1405ex2 = c1405exM11061a2;
                                                } else if (zM11076p2) {
                                                    m11062c(this, obj, c2891uvM4213n);
                                                    break;
                                                }
                                            }
                                            obj2 = obj;
                                            int iM11063d3 = m11063d(this, c1405ex2, i4, obj2, j4, c2891uvM4213n, zM11076p2);
                                            if (iM11063d3 == 0) {
                                                c1405ex2.m1840b();
                                                unit = Unit.INSTANCE;
                                            } else if (iM11063d3 == 1) {
                                                unit = Unit.INSTANCE;
                                            } else if (iM11063d3 == 2) {
                                                if (!zM11076p2) {
                                                    c2891uvM4213n.mo3440b(c1405ex2, i4 + i3);
                                                    break;
                                                }
                                                c1405ex2.m12089i();
                                            } else {
                                                if (iM11063d3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iM11063d3 != 4) {
                                                    if (iM11063d3 == 5) {
                                                        c1405ex2.m1840b();
                                                    }
                                                } else if (j4 < atomicLongFieldUpdater2.get(this)) {
                                                    c1405ex2.m1840b();
                                                }
                                            }
                                        }
                                    } else {
                                        obj2 = obj;
                                        if (j < atomicLongFieldUpdater2.get(this)) {
                                            c1405ex.m1840b();
                                        }
                                    }
                                    m11062c(this, obj2, c2891uvM4213n);
                                    break;
                                } else {
                                    c2891uvM4213n.mo3440b(c1405ex, i2 + i);
                                }
                                objM10477q = c2891uvM4213n.m10477q();
                                if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
                                    continuation.getClass();
                                }
                                if (objM10477q != vz1.getCOROUTINE_SUSPENDED()) {
                                    objM10477q = Unit.INSTANCE;
                                }
                                if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
                                    break;
                                }
                                return objM10477q;
                            }
                            unit = Unit.INSTANCE;
                        }
                        c2891uvM4213n.resumeWith(Result.m12273constructorimpl(unit));
                        objM10477q = c2891uvM4213n.m10477q();
                        if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
                            continuation.getClass();
                        }
                        if (objM10477q != vz1.getCOROUTINE_SUSPENDED()) {
                            objM10477q = Unit.INSTANCE;
                        }
                        if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        return objM10477q;
                    } catch (Throwable th) {
                        c2891uvM4213n.m10483y();
                        throw th;
                    }
                }
                if (iM11063d == 4) {
                    if (j < atomicLongFieldUpdater2.get(this)) {
                        c1405ex.m1840b();
                    }
                    Object objM11079t3 = m11079t(obj, continuation);
                    if (objM11079t3 != vz1.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objM11079t3;
                }
                if (iM11063d == 5) {
                    c1405ex.m1840b();
                }
            } else {
                break;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: t */
    public final Object m11079t(Object obj, Continuation continuation) {
        C2891uv c2891uv = new C2891uv(1, uz1.intercepted(continuation));
        c2891uv.m10478r();
        c2891uv.resumeWith(Result.m12273constructorimpl(new Result.Failure(m11074m())));
        Object objM10477q = c2891uv.m10477q();
        if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
            continuation.getClass();
        }
        return objM10477q == vz1.getCOROUTINE_SUSPENDED() ? objM10477q : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i = (int) (f18517b.get(this) >> 60);
        if (i == 2) {
            sb.append("closed,");
        } else if (i == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f18526a + ',');
        sb.append("data=[");
        int i2 = 0;
        List listM4763p0 = i10.m4763p0(f18522v.get(this), f18521f.get(this), f18523w.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM4763p0) {
            if (((C1405ex) obj) != AbstractC3058ys.f19963a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            qg1.m9207o();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((C1405ex) next).f20778c;
            do {
                Object next2 = it.next();
                long j2 = ((C1405ex) next2).f20778c;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        C1405ex c1405ex = (C1405ex) next;
        long j3 = f18518c.get(this);
        long jM11075n = m11075n();
        loop2: while (true) {
            int i3 = AbstractC3058ys.f19964b;
            for (int i4 = i2; i4 < i3; i4++) {
                long j4 = (c1405ex.f20778c * ((long) AbstractC3058ys.f19964b)) + ((long) i4);
                if (j4 >= jM11075n && j4 >= j3) {
                    break loop2;
                }
                Object objM3472l = c1405ex.m3472l(i4);
                Object obj2 = c1405ex.f4636f.get(i4 * 2);
                if (objM3472l instanceof InterfaceC2810sv) {
                    string = (jM11075n > j4 || j4 >= j3) ? (j3 > j4 || j4 >= jM11075n) ? "cont" : "send" : "receive";
                } else if (objM3472l instanceof ot4) {
                    string = "EB(" + objM3472l + ')';
                } else if (nz1.m7903b(objM3472l, AbstractC3058ys.f19968f) || nz1.m7903b(objM3472l, AbstractC3058ys.f19969g)) {
                    string = "resuming_sender";
                } else {
                    if (objM3472l != null && !objM3472l.equals(AbstractC3058ys.f19967e) && !objM3472l.equals(AbstractC3058ys.f19971i) && !objM3472l.equals(AbstractC3058ys.f19970h) && !objM3472l.equals(AbstractC3058ys.f19973k) && !objM3472l.equals(AbstractC3058ys.f19972j) && !objM3472l.equals(AbstractC3058ys.f19974l)) {
                        string = objM3472l.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            c1405ex = (C1405ex) c1405ex.m1841c();
            if (c1405ex == null) {
                break;
            }
            i2 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0073, please report this as an issue */
    @Override // p000.nw3
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo12216trySendJP2dKIU(Object obj) {
        int iM11063d;
        mt4 mt4Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18517b;
        long j = atomicLongFieldUpdater.get(this);
        boolean z = false;
        long j2 = 1152921504606846975L;
        boolean z2 = m11076p(j, false) ? false : !m11066e(j & 1152921504606846975L);
        C1289cx c1289cx = C1334dx.f3939b;
        if (z2) {
            C1334dx.Companion.getClass();
            return c1289cx;
        }
        mb5 mb5Var = AbstractC3058ys.f19972j;
        C1405ex c1405ex = (C1405ex) f18521f.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & j2;
            boolean zM11076p = m11076p(andIncrement, z);
            int i = AbstractC3058ys.f19964b;
            long j4 = i;
            long j5 = j3 / j4;
            int i2 = (int) (j3 % j4);
            if (c1405ex.f20778c == j5) {
                iM11063d = m11063d(this, c1405ex, i2, obj, j3, mb5Var, zM11076p);
                if (iM11063d != 0) {
                    c1405ex.m1840b();
                    C0497bx c0497bx = C1334dx.Companion;
                    Unit unit = Unit.INSTANCE;
                    c0497bx.getClass();
                    return unit;
                }
                if (iM11063d != 1) {
                    C0497bx c0497bx2 = C1334dx.Companion;
                    Unit unit2 = Unit.INSTANCE;
                    c0497bx2.getClass();
                    return unit2;
                }
                if (iM11063d != 2) {
                    if (zM11076p) {
                        c1405ex.m12089i();
                        C0497bx c0497bx3 = C1334dx.Companion;
                        Throwable thM11074m = m11074m();
                        c0497bx3.getClass();
                        return new C0449ax(thM11074m);
                    }
                    mt4Var = mb5Var instanceof mt4 ? (mt4) mb5Var : null;
                    if (mt4Var != null) {
                        mt4Var.mo3440b(c1405ex, i2 + i);
                    }
                    c1405ex.m12089i();
                    C1334dx.Companion.getClass();
                    return c1289cx;
                }
                if (iM11063d != 3) {
                    C0522cg.m1953m("unexpected");
                    return null;
                }
                if (iM11063d != 4) {
                    if (j3 < f18518c.get(this)) {
                        c1405ex.m1840b();
                    }
                    C0497bx c0497bx4 = C1334dx.Companion;
                    Throwable thM11074m2 = m11074m();
                    c0497bx4.getClass();
                    return new C0449ax(thM11074m2);
                }
                if (iM11063d == 5) {
                    c1405ex.m1840b();
                }
                z = false;
            } else {
                C1405ex c1405exM11061a = m11061a(this, j5, c1405ex);
                if (c1405exM11061a != null) {
                    c1405ex = c1405exM11061a;
                    iM11063d = m11063d(this, c1405ex, i2, obj, j3, mb5Var, zM11076p);
                    if (iM11063d != 0) {
                        c1405ex.m1840b();
                        C0497bx c0497bx5 = C1334dx.Companion;
                        Unit unit3 = Unit.INSTANCE;
                        c0497bx5.getClass();
                        return unit3;
                    }
                    if (iM11063d != 1) {
                        C0497bx c0497bx6 = C1334dx.Companion;
                        Unit unit4 = Unit.INSTANCE;
                        c0497bx6.getClass();
                        return unit4;
                    }
                    if (iM11063d != 2) {
                        if (zM11076p) {
                            c1405ex.m12089i();
                            C0497bx c0497bx7 = C1334dx.Companion;
                            Throwable thM11074m3 = m11074m();
                            c0497bx7.getClass();
                            return new C0449ax(thM11074m3);
                        }
                        if (mb5Var instanceof mt4) {
                        }
                        if (mt4Var != null) {
                            mt4Var.mo3440b(c1405ex, i2 + i);
                        }
                        c1405ex.m12089i();
                        C1334dx.Companion.getClass();
                        return c1289cx;
                    }
                    if (iM11063d != 3) {
                        C0522cg.m1953m("unexpected");
                        return null;
                    }
                    if (iM11063d != 4) {
                        if (j3 < f18518c.get(this)) {
                            c1405ex.m1840b();
                        }
                        C0497bx c0497bx8 = C1334dx.Companion;
                        Throwable thM11074m4 = m11074m();
                        c0497bx8.getClass();
                        return new C0449ax(thM11074m4);
                    }
                    if (iM11063d == 5) {
                        c1405ex.m1840b();
                    }
                    z = false;
                } else {
                    if (zM11076p) {
                        C0497bx c0497bx9 = C1334dx.Companion;
                        Throwable thM11074m5 = m11074m();
                        c0497bx9.getClass();
                        return new C0449ax(thM11074m5);
                    }
                    z = false;
                }
            }
            j2 = 1152921504606846975L;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m11080u(mt4 mt4Var, boolean z) {
        if (mt4Var instanceof InterfaceC2810sv) {
            ((Continuation) mt4Var).resumeWith(Result.m12273constructorimpl(new Result.Failure(z ? m11073l() : m11074m())));
            return;
        }
        if (!(mt4Var instanceof C2930vs)) {
            ff0.m3611f(mt4Var, "Unexpected waiter: ");
            return;
        }
        C2930vs c2930vs = (C2930vs) mt4Var;
        C2891uv c2891uv = c2930vs.f17841b;
        c2891uv.getClass();
        c2930vs.f17841b = null;
        c2930vs.f17840a = AbstractC3058ys.f19974l;
        Throwable thM11072k = c2930vs.f17842c.m11072k();
        if (thM11072k == null) {
            c2891uv.resumeWith(Result.m12273constructorimpl(Boolean.FALSE));
        } else {
            c2891uv.resumeWith(Result.m12273constructorimpl(new Result.Failure(thM11072k)));
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11081v(Object obj, Object obj2) throws zm0 {
        if (!(obj instanceof C2930vs)) {
            if (!(obj instanceof InterfaceC2810sv)) {
                ff0.m3611f(obj, "Unexpected receiver type: ");
                return false;
            }
            InterfaceC2810sv interfaceC2810sv = (InterfaceC2810sv) obj;
            C1405ex c1405ex = AbstractC3058ys.f19963a;
            po5 po5VarMo3439a = interfaceC2810sv.mo3439a(obj2, null);
            if (po5VarMo3439a == null) {
                return false;
            }
            interfaceC2810sv.mo3442d(po5VarMo3439a);
            return true;
        }
        C2930vs c2930vs = (C2930vs) obj;
        C2891uv c2891uv = c2930vs.f17841b;
        c2891uv.getClass();
        c2930vs.f17841b = null;
        c2930vs.f17840a = obj2;
        Boolean bool = Boolean.TRUE;
        C1405ex c1405ex2 = AbstractC3058ys.f19963a;
        po5 po5VarMo3439a2 = c2891uv.mo3439a(bool, null);
        if (po5VarMo3439a2 == null) {
            return false;
        }
        c2891uv.mo3442d(po5VarMo3439a2);
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final Object m11082x(C1405ex c1405ex, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = c1405ex.f4636f;
        Object objM3472l = c1405ex.m3472l(i);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f18517b;
        if (objM3472l == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC3058ys.f19976n;
                }
                if (c1405ex.m3471k(i, objM3472l, obj)) {
                    m11070i();
                    return AbstractC3058ys.f19975m;
                }
            }
        } else if (objM3472l == AbstractC3058ys.f19966d && c1405ex.m3471k(i, objM3472l, AbstractC3058ys.f19971i)) {
            m11070i();
            Object obj2 = atomicReferenceArray.get(i * 2);
            c1405ex.m3474n(i, null);
            return obj2;
        }
        while (true) {
            Object objM3472l2 = c1405ex.m3472l(i);
            if (objM3472l2 == null || objM3472l2 == AbstractC3058ys.f19967e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c1405ex.m3471k(i, objM3472l2, AbstractC3058ys.f19970h)) {
                        m11070i();
                        return AbstractC3058ys.f19977o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC3058ys.f19976n;
                    }
                    if (c1405ex.m3471k(i, objM3472l2, obj)) {
                        m11070i();
                        return AbstractC3058ys.f19975m;
                    }
                }
            } else if (objM3472l2 != AbstractC3058ys.f19966d) {
                po5 po5Var = AbstractC3058ys.f19972j;
                if (objM3472l2 == po5Var) {
                    return AbstractC3058ys.f19977o;
                }
                if (objM3472l2 == AbstractC3058ys.f19970h) {
                    return AbstractC3058ys.f19977o;
                }
                if (objM3472l2 == AbstractC3058ys.f19974l) {
                    m11070i();
                    return AbstractC3058ys.f19977o;
                }
                if (objM3472l2 != AbstractC3058ys.f19969g && c1405ex.m3471k(i, objM3472l2, AbstractC3058ys.f19968f)) {
                    boolean z = objM3472l2 instanceof ot4;
                    if (z) {
                        objM3472l2 = ((ot4) objM3472l2).f12911a;
                    }
                    if (m11065w(objM3472l2)) {
                        c1405ex.m3475o(i, AbstractC3058ys.f19971i);
                        m11070i();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        c1405ex.m3474n(i, null);
                        return obj3;
                    }
                    c1405ex.m3475o(i, po5Var);
                    c1405ex.m12089i();
                    if (z) {
                        m11070i();
                    }
                    return AbstractC3058ys.f19977o;
                }
            } else if (c1405ex.m3471k(i, objM3472l2, AbstractC3058ys.f19971i)) {
                m11070i();
                Object obj4 = atomicReferenceArray.get(i * 2);
                c1405ex.m3474n(i, null);
                return obj4;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final int m11083y(C1405ex c1405ex, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objM3472l = c1405ex.m3472l(i);
            if (objM3472l == null) {
                if (!m11066e(j) || z) {
                    if (z) {
                        if (c1405ex.m3471k(i, null, AbstractC3058ys.f19972j)) {
                            c1405ex.m12089i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c1405ex.m3471k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c1405ex.m3471k(i, null, AbstractC3058ys.f19966d)) {
                    break;
                }
            } else {
                if (objM3472l != AbstractC3058ys.f19967e) {
                    po5 po5Var = AbstractC3058ys.f19973k;
                    if (objM3472l == po5Var) {
                        c1405ex.m3474n(i, null);
                        return 5;
                    }
                    if (objM3472l == AbstractC3058ys.f19970h) {
                        c1405ex.m3474n(i, null);
                        return 5;
                    }
                    if (objM3472l == AbstractC3058ys.f19974l) {
                        c1405ex.m3474n(i, null);
                        isClosedForSend();
                        return 4;
                    }
                    c1405ex.m3474n(i, null);
                    if (objM3472l instanceof ot4) {
                        objM3472l = ((ot4) objM3472l).f12911a;
                    }
                    if (m11081v(objM3472l, obj)) {
                        c1405ex.m3475o(i, AbstractC3058ys.f19971i);
                        return 0;
                    }
                    if (c1405ex.f4636f.getAndSet((i * 2) + 1, po5Var) != po5Var) {
                        c1405ex.m3473m(i, true);
                    }
                    return 5;
                }
                if (c1405ex.m3471k(i, objM3472l, AbstractC3058ys.f19966d)) {
                    break;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: z */
    public final void m11084z(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        C2972ws c2972ws = this;
        if (c2972ws.m11077r()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f18519d;
            if (atomicLongFieldUpdater.get(c2972ws) > j) {
                break;
            } else {
                c2972ws = this;
            }
        }
        int i = AbstractC3058ys.f19965c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f18520e;
            if (i2 < i) {
                long j2 = atomicLongFieldUpdater.get(c2972ws);
                if (j2 == (4611686018427387903L & atomicLongFieldUpdater2.get(c2972ws)) && j2 == atomicLongFieldUpdater.get(c2972ws)) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(c2972ws);
                    if (atomicLongFieldUpdater2.compareAndSet(c2972ws, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        c2972ws = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(c2972ws);
                    long j5 = atomicLongFieldUpdater2.get(c2972ws);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(c2972ws)) {
                        break;
                    }
                    if (z) {
                        c2972ws = this;
                    } else {
                        c2972ws = this;
                        atomicLongFieldUpdater2.compareAndSet(c2972ws, j5, 4611686018427387904L + j6);
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(c2972ws);
                    if (atomicLongFieldUpdater2.compareAndSet(c2972ws, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        c2972ws = this;
                    }
                }
            }
        }
    }
}
