package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.MessageLite;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uf2 implements j00 {

    /* JADX INFO: renamed from: E */
    public static final al2 f16954E;

    /* JADX INFO: renamed from: F */
    public static final al2 f16955F;

    /* JADX INFO: renamed from: G */
    public static final j64 f16956G;

    /* JADX INFO: renamed from: H */
    public static final Random f16957H;

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ sl2 f16958A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ C0447av f16959B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ l80 f16960C;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ a70 f16961D;

    /* JADX INFO: renamed from: a */
    public final sl2 f16962a;

    /* JADX INFO: renamed from: b */
    public final Executor f16963b;

    /* JADX INFO: renamed from: c */
    public final dd0 f16964c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f16965d;

    /* JADX INFO: renamed from: e */
    public final fl2 f16966e;

    /* JADX INFO: renamed from: f */
    public final lq3 f16967f;

    /* JADX INFO: renamed from: g */
    public final pg1 f16968g;

    /* JADX INFO: renamed from: h */
    public final boolean f16969h;

    /* JADX INFO: renamed from: i */
    public final Object f16970i;

    /* JADX INFO: renamed from: j */
    public final kd1 f16971j;

    /* JADX INFO: renamed from: k */
    public final long f16972k;

    /* JADX INFO: renamed from: l */
    public final long f16973l;

    /* JADX INFO: renamed from: m */
    public final kq3 f16974m;

    /* JADX INFO: renamed from: n */
    public final eg1 f16975n;

    /* JADX INFO: renamed from: o */
    public volatile gq3 f16976o;

    /* JADX INFO: renamed from: p */
    public final AtomicBoolean f16977p;

    /* JADX INFO: renamed from: q */
    public final AtomicInteger f16978q;

    /* JADX INFO: renamed from: r */
    public final AtomicInteger f16979r;

    /* JADX INFO: renamed from: s */
    public lx4 f16980s;

    /* JADX INFO: renamed from: t */
    public long f16981t;

    /* JADX INFO: renamed from: u */
    public l00 f16982u;

    /* JADX INFO: renamed from: v */
    public pe6 f16983v;

    /* JADX INFO: renamed from: w */
    public pe6 f16984w;

    /* JADX INFO: renamed from: x */
    public long f16985x;

    /* JADX INFO: renamed from: y */
    public j64 f16986y;

    /* JADX INFO: renamed from: z */
    public boolean f16987z;

    static {
        jg1 jg1Var = fl2.f5120d;
        BitSet bitSet = cl2.f2350d;
        f16954E = new al2("grpc-previous-rpc-attempts", jg1Var);
        f16955F = new al2("grpc-retry-pushback-ms", jg1Var);
        f16956G = j64.f8218f.m6334h("Stream thrown away because RetriableStream committed");
        f16957H = new Random();
    }

    public uf2(a70 a70Var, sl2 sl2Var, fl2 fl2Var, C0447av c0447av, lq3 lq3Var, pg1 pg1Var, l80 l80Var) {
        this.f16961D = a70Var;
        this.f16958A = sl2Var;
        this.f16959B = c0447av;
        this.f16960C = l80Var;
        eg2 eg2Var = (eg2) a70Var.f138b;
        kd1 kd1Var = eg2Var.f4338U;
        long j = eg2Var.f4339V;
        long j2 = eg2Var.f4340W;
        Executor executor = c0447av.f1113b;
        executor = executor == null ? eg2Var.f4354h : executor;
        ScheduledExecutorService scheduledExecutorService = eg2Var.f4352f.f20011a.f3399d;
        kq3 kq3Var = (kq3) a70Var.f137a;
        this.f16964c = new dd0(new up3());
        this.f16970i = new Object();
        this.f16975n = new eg1(1);
        this.f16976o = new gq3(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
        this.f16977p = new AtomicBoolean();
        this.f16978q = new AtomicInteger();
        this.f16979r = new AtomicInteger();
        this.f16962a = sl2Var;
        this.f16971j = kd1Var;
        this.f16972k = j;
        this.f16973l = j2;
        this.f16963b = executor;
        this.f16965d = scheduledExecutorService;
        this.f16966e = fl2Var;
        this.f16967f = lq3Var;
        if (lq3Var != null) {
            this.f16985x = lq3Var.f10138b;
        }
        this.f16968g = pg1Var;
        jd1.m6443o(lq3Var == null || pg1Var == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.f16969h = pg1Var != null;
        this.f16974m = kq3Var;
    }

    /* JADX INFO: renamed from: n */
    public static void m10382n(uf2 uf2Var, Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            uf2Var.m10387s();
            return;
        }
        synchronized (uf2Var.f16970i) {
            try {
                pe6 pe6Var = uf2Var.f16984w;
                if (pe6Var == null) {
                    return;
                }
                pe6Var.f13393a = true;
                Future future = (Future) pe6Var.f13395c;
                pe6 pe6Var2 = new pe6(uf2Var.f16970i);
                uf2Var.f16984w = pe6Var2;
                boolean z = false;
                if (future != null) {
                    future.cancel(false);
                }
                pe6Var2.m8890a(uf2Var.f16965d.schedule(new eo3(uf2Var, pe6Var2, 3, z), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: a */
    public final void mo3241a(int i) {
        m10385q(new yp3(i, 1));
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: b */
    public final void mo3242b(boolean z) {
        m10385q(new zp3(z));
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: c */
    public final void mo3243c(v00 v00Var) {
        m10385q(new wp3(v00Var, 0));
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: d */
    public final void mo1516d(eg1 eg1Var) {
        gq3 gq3Var;
        synchronized (this.f16970i) {
            eg1Var.m3382a(this.f16975n, "closed");
            gq3Var = this.f16976o;
        }
        if (gq3Var.f6085f != null) {
            eg1 eg1Var2 = new eg1(1);
            gq3Var.f6085f.f8622a.mo1516d(eg1Var2);
            eg1Var.m3382a(eg1Var2, "committed");
            return;
        }
        eg1 eg1Var3 = new eg1(1);
        for (jq3 jq3Var : gq3Var.f6082c) {
            eg1 eg1Var4 = new eg1(1);
            jq3Var.f8622a.mo1516d(eg1Var4);
            eg1Var3.f4309b.add(String.valueOf(eg1Var4));
        }
        eg1Var.m3382a(eg1Var3, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: e */
    public final void mo3244e(hh3 hh3Var) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: f */
    public final void mo1517f(j64 j64Var) {
        jq3 jq3Var;
        jq3 jq3Var2 = new jq3(0);
        jq3Var2.f8622a = new iu2();
        vp3 vp3VarM10383o = m10383o(jq3Var2);
        Object obj = this.f16970i;
        if (vp3VarM10383o != null) {
            synchronized (obj) {
                this.f16976o = this.f16976o.m4268e(jq3Var2);
            }
            vp3VarM10383o.run();
            m10389u(j64Var, k00.f8817a, new fl2());
            return;
        }
        synchronized (obj) {
            try {
                if (this.f16976o.f6082c.contains(this.f16976o.f6085f)) {
                    jq3Var = this.f16976o.f6085f;
                } else {
                    this.f16986y = j64Var;
                    jq3Var = null;
                }
                gq3 gq3Var = this.f16976o;
                this.f16976o = new gq3(gq3Var.f6081b, gq3Var.f6082c, gq3Var.f6083d, gq3Var.f6085f, true, gq3Var.f6080a, gq3Var.f6087h, gq3Var.f6084e);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jq3Var != null) {
            jq3Var.f8622a.mo1517f(j64Var);
        }
    }

    @Override // p000.v64
    public final void flush() {
        gq3 gq3Var = this.f16976o;
        if (gq3Var.f6080a) {
            gq3Var.f6085f.f8622a.flush();
        } else {
            m10385q(new xp3(0));
        }
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: g */
    public final void mo3245g(int i) {
        gq3 gq3Var = this.f16976o;
        if (gq3Var.f6080a) {
            gq3Var.f6085f.f8622a.mo3245g(i);
        } else {
            m10385q(new yp3(i, 2));
        }
    }

    @Override // p000.j00
    public final C3045yf getAttributes() {
        return this.f16976o.f6085f != null ? this.f16976o.f6085f.f8622a.getAttributes() : C3045yf.f19635b;
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: h */
    public final void mo3246h(int i) {
        m10385q(new yp3(i, 0));
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: i */
    public final void mo3247i() {
        m10385q(new xp3(2));
    }

    @Override // p000.v64
    public final boolean isReady() {
        Iterator it = this.f16976o.f6082c.iterator();
        while (it.hasNext()) {
            if (((jq3) it.next()).f8622a.isReady()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: j */
    public final void mo3248j(ph0 ph0Var) {
        m10385q(new wp3(ph0Var, 2));
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: k */
    public final void mo3249k(ih0 ih0Var) {
        m10385q(new wp3(ih0Var, 1));
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: l */
    public final void mo3250l() {
        m10385q(new xp3(1));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006a A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:27:0x0047, B:29:0x0057, B:31:0x005b, B:36:0x006a, B:39:0x0076), top: B:51:0x0047 }] */
    @Override // p000.j00
    /* JADX INFO: renamed from: m */
    public final void mo3251m(l00 l00Var) {
        j64 j64Var;
        pe6 pe6Var;
        this.f16982u = l00Var;
        by3 by3Var = ((eg2) this.f16961D.f138b).f4323F;
        synchronized (by3Var.f1863a) {
            try {
                j64Var = (j64) by3Var.f1865c;
                pe6Var = null;
                if (j64Var == null) {
                    ((HashSet) by3Var.f1864b).add(this);
                    j64Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (j64Var != null) {
            mo1517f(j64Var);
            return;
        }
        synchronized (this.f16970i) {
            this.f16976o.f6081b.add(new fq3(this));
        }
        boolean z = false;
        jq3 jq3VarM10384p = m10384p(0, false);
        if (jq3VarM10384p == null) {
            return;
        }
        if (this.f16969h) {
            synchronized (this.f16970i) {
                try {
                    this.f16976o = this.f16976o.m4264a(jq3VarM10384p);
                    if (m10388t(this.f16976o)) {
                        kq3 kq3Var = this.f16974m;
                        if (kq3Var == null) {
                            pe6Var = new pe6(this.f16970i);
                            this.f16984w = pe6Var;
                        } else {
                            if (kq3Var.f9411d.get() > kq3Var.f9409b) {
                                pe6Var = new pe6(this.f16970i);
                                this.f16984w = pe6Var;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (pe6Var != null) {
                pe6Var.m8890a(this.f16965d.schedule(new eo3(this, pe6Var, 3, z), this.f16968g.f13425b, TimeUnit.NANOSECONDS));
            }
        }
        m10386r(jq3VarM10384p);
    }

    /* JADX INFO: renamed from: o */
    public final vp3 m10383o(jq3 jq3Var) {
        List list;
        boolean z;
        Collection collectionSingleton;
        Future future;
        Future future2;
        synchronized (this.f16970i) {
            try {
                if (this.f16976o.f6085f != null) {
                    return null;
                }
                Collection collection = this.f16976o.f6082c;
                gq3 gq3Var = this.f16976o;
                jd1.m6401A(gq3Var.f6085f == null, "Already committed");
                List list2 = gq3Var.f6081b;
                if (gq3Var.f6082c.contains(jq3Var)) {
                    list = null;
                    collectionSingleton = Collections.singleton(jq3Var);
                    z = true;
                } else {
                    list = list2;
                    z = false;
                    collectionSingleton = Collections.EMPTY_LIST;
                }
                this.f16976o = new gq3(list, collectionSingleton, gq3Var.f6083d, jq3Var, gq3Var.f6086g, z, gq3Var.f6087h, gq3Var.f6084e);
                ((AtomicLong) this.f16971j.f9110b).addAndGet(-this.f16981t);
                pe6 pe6Var = this.f16983v;
                if (pe6Var != null) {
                    pe6Var.f13393a = true;
                    Future future3 = (Future) pe6Var.f13395c;
                    this.f16983v = null;
                    future = future3;
                } else {
                    future = null;
                }
                pe6 pe6Var2 = this.f16984w;
                if (pe6Var2 != null) {
                    pe6Var2.f13393a = true;
                    Future future4 = (Future) pe6Var2.f13395c;
                    this.f16984w = null;
                    future2 = future4;
                } else {
                    future2 = null;
                }
                return new vp3(this, collection, jq3Var, future, future2, 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final jq3 m10384p(int i, boolean z) {
        AtomicInteger atomicInteger;
        int i2;
        do {
            atomicInteger = this.f16979r;
            i2 = atomicInteger.get();
            if (i2 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i2, i2 + 1));
        jq3 jq3Var = new jq3(i);
        bq3 bq3Var = new bq3(new dq3(this, jq3Var));
        fl2 fl2Var = new fl2();
        fl2Var.m3666d(this.f16966e);
        if (i > 0) {
            fl2Var.m3668f(f16954E, String.valueOf(i));
        }
        C0447av c0447av = this.f16959B;
        c0447av.getClass();
        List list = c0447av.f1117f;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(bq3Var);
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av);
        c2527mlM1254b.f10677w = Collections.unmodifiableList(arrayList);
        C0447av c0447av2 = new C0447av(c2527mlM1254b);
        nz1[] nz1VarArrM6755c = kf1.m6755c(c0447av2, fl2Var, i, z);
        sl2 sl2Var = this.f16958A;
        n00 n00VarM186a = this.f16961D.m186a(new mb3(sl2Var, fl2Var, c0447av2));
        l80 l80Var = this.f16960C;
        l80 l80VarM7110a = l80Var.m7110a();
        try {
            j00 j00VarMo1994a = n00VarM186a.mo1994a(sl2Var, fl2Var, c0447av2, nz1VarArrM6755c);
            l80Var.m7111c(l80VarM7110a);
            jq3Var.f8622a = j00VarMo1994a;
            return jq3Var;
        } catch (Throwable th) {
            l80Var.m7111c(l80VarM7110a);
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m10385q(cq3 cq3Var) {
        Collection collection;
        synchronized (this.f16970i) {
            try {
                if (!this.f16976o.f6080a) {
                    this.f16976o.f6081b.add(cq3Var);
                }
                collection = this.f16976o.f6082c;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            cq3Var.mo1206a((jq3) it.next());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x008d, code lost:
    
        r2 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0095, code lost:
    
        if (r2.hasNext() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0097, code lost:
    
        r5 = (p000.cq3) r2.next();
        r5.mo1206a(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a2, code lost:
    
        if ((r5 instanceof p000.fq3) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a5, code lost:
    
        r5 = r9.f16976o;
        r6 = r5.f6085f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a9, code lost:
    
        if (r6 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ab, code lost:
    
        if (r6 == r10) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b0, code lost:
    
        if (r5.f6086g == false) goto L67;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m10386r(p000.jq3 r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r4 = r2
            r3 = r1
        L5:
            java.lang.Object r5 = r9.f16970i
            monitor-enter(r5)
            gq3 r6 = r9.f16976o     // Catch: java.lang.Throwable -> L12
            jq3 r7 = r6.f6085f     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L15
            if (r7 == r10) goto L15
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L39
        L12:
            r9 = move-exception
            goto Lb5
        L15:
            boolean r7 = r6.f6086g     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L1b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L39
        L1b:
            java.util.List r7 = r6.f6081b     // Catch: java.lang.Throwable -> L12
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L12
            if (r2 != r7) goto L60
            gq3 r1 = r6.m4268e(r10)     // Catch: java.lang.Throwable -> L12
            r9.f16976o = r1     // Catch: java.lang.Throwable -> L12
            boolean r1 = r9.isReady()     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L31
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L31:
            af r1 = new af     // Catch: java.lang.Throwable -> L12
            r2 = 19
            r1.<init>(r9, r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
        L39:
            if (r1 == 0) goto L41
            dd0 r9 = r9.f16964c
            r9.execute(r1)
            return
        L41:
            if (r4 != 0) goto L4f
            j00 r1 = r10.f8622a
            wx4 r2 = new wx4
            r3 = 14
            r2.<init>(r9, r10, r3, r0)
            r1.mo3251m(r2)
        L4f:
            j00 r0 = r10.f8622a
            gq3 r1 = r9.f16976o
            jq3 r1 = r1.f6085f
            if (r1 != r10) goto L5a
            j64 r9 = r9.f16986y
            goto L5c
        L5a:
            j64 r9 = p000.uf2.f16956G
        L5c:
            r0.mo1517f(r9)
            return
        L60:
            boolean r7 = r10.f8623b     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L66
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L66:
            int r7 = r2 + 128
            java.util.List r8 = r6.f6081b     // Catch: java.lang.Throwable -> L12
            int r8 = r8.size()     // Catch: java.lang.Throwable -> L12
            int r7 = java.lang.Math.min(r7, r8)     // Catch: java.lang.Throwable -> L12
            if (r3 != 0) goto L80
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L12
            java.util.List r6 = r6.f6081b     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r6.subList(r2, r7)     // Catch: java.lang.Throwable -> L12
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L12
            goto L8c
        L80:
            r3.clear()     // Catch: java.lang.Throwable -> L12
            java.util.List r6 = r6.f6081b     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r6.subList(r2, r7)     // Catch: java.lang.Throwable -> L12
            r3.addAll(r2)     // Catch: java.lang.Throwable -> L12
        L8c:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            java.util.Iterator r2 = r3.iterator()
        L91:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto Lb2
            java.lang.Object r5 = r2.next()
            cq3 r5 = (p000.cq3) r5
            r5.mo1206a(r10)
            boolean r5 = r5 instanceof p000.fq3
            if (r5 == 0) goto La5
            r4 = 1
        La5:
            gq3 r5 = r9.f16976o
            jq3 r6 = r5.f6085f
            if (r6 == 0) goto Lae
            if (r6 == r10) goto Lae
            goto Lb2
        Lae:
            boolean r5 = r5.f6086g
            if (r5 == 0) goto L91
        Lb2:
            r2 = r7
            goto L5
        Lb5:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uf2.m10386r(jq3):void");
    }

    /* JADX INFO: renamed from: s */
    public final void m10387s() {
        Future future;
        synchronized (this.f16970i) {
            try {
                pe6 pe6Var = this.f16984w;
                future = null;
                if (pe6Var != null) {
                    pe6Var.f13393a = true;
                    Future future2 = (Future) pe6Var.f13395c;
                    this.f16984w = null;
                    future = future2;
                }
                gq3 gq3Var = this.f16976o;
                if (!gq3Var.f6087h) {
                    gq3Var = new gq3(gq3Var.f6081b, gq3Var.f6082c, gq3Var.f6083d, gq3Var.f6085f, gq3Var.f6086g, gq3Var.f6080a, true, gq3Var.f6084e);
                }
                this.f16976o = gq3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m10388t(gq3 gq3Var) {
        return gq3Var.f6085f == null && gq3Var.f6084e < this.f16968g.f13424a && !gq3Var.f6087h;
    }

    /* JADX INFO: renamed from: u */
    public final void m10389u(j64 j64Var, k00 k00Var, fl2 fl2Var) {
        this.f16980s = new lx4(j64Var, k00Var, fl2Var, 25);
        if (this.f16979r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.f16964c.execute(new RunnableC2679q(this, j64Var, k00Var, fl2Var, 3));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m10390v(Object obj) {
        gq3 gq3Var = this.f16976o;
        if (!gq3Var.f6080a) {
            m10385q(new aq3(this, obj));
            return;
        }
        j00 j00Var = gq3Var.f6085f.f8622a;
        ih3 ih3Var = this.f16962a.f15525d;
        ih3Var.getClass();
        j00Var.mo3244e(new hh3((MessageLite) obj, ih3Var.f7219a));
    }
}
