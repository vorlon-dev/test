package p000;

import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class eg2 extends of2 implements ry1 {

    /* JADX INFO: renamed from: d0 */
    public static final Logger f4310d0 = Logger.getLogger(eg2.class.getName());

    /* JADX INFO: renamed from: e0 */
    public static final Pattern f4311e0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    /* JADX INFO: renamed from: f0 */
    public static final j64 f4312f0;

    /* JADX INFO: renamed from: g0 */
    public static final j64 f4313g0;

    /* JADX INFO: renamed from: h0 */
    public static final j64 f4314h0;

    /* JADX INFO: renamed from: i0 */
    public static final lg2 f4315i0;

    /* JADX INFO: renamed from: j0 */
    public static final qf2 f4316j0;

    /* JADX INFO: renamed from: k0 */
    public static final xk0 f4317k0;

    /* JADX INFO: renamed from: A */
    public final HashSet f4318A;

    /* JADX INFO: renamed from: B */
    public LinkedHashSet f4319B;

    /* JADX INFO: renamed from: C */
    public final Object f4320C;

    /* JADX INFO: renamed from: D */
    public final HashSet f4321D;

    /* JADX INFO: renamed from: E */
    public final cl0 f4322E;

    /* JADX INFO: renamed from: F */
    public final by3 f4323F;

    /* JADX INFO: renamed from: G */
    public final AtomicBoolean f4324G;

    /* JADX INFO: renamed from: H */
    public boolean f4325H;

    /* JADX INFO: renamed from: I */
    public boolean f4326I;

    /* JADX INFO: renamed from: J */
    public volatile boolean f4327J;

    /* JADX INFO: renamed from: K */
    public final CountDownLatch f4328K;

    /* JADX INFO: renamed from: L */
    public final xp0 f4329L;

    /* JADX INFO: renamed from: M */
    public final by3 f4330M;

    /* JADX INFO: renamed from: N */
    public final C1499gx f4331N;

    /* JADX INFO: renamed from: O */
    public final C3112zw f4332O;

    /* JADX INFO: renamed from: P */
    public final py1 f4333P;

    /* JADX INFO: renamed from: Q */
    public final bg2 f4334Q;

    /* JADX INFO: renamed from: R */
    public lg2 f4335R;

    /* JADX INFO: renamed from: S */
    public boolean f4336S;

    /* JADX INFO: renamed from: T */
    public final boolean f4337T;

    /* JADX INFO: renamed from: U */
    public final kd1 f4338U;

    /* JADX INFO: renamed from: V */
    public final long f4339V;

    /* JADX INFO: renamed from: W */
    public final long f4340W;

    /* JADX INFO: renamed from: X */
    public final boolean f4341X;

    /* JADX INFO: renamed from: Y */
    public final jg1 f4342Y;

    /* JADX INFO: renamed from: Z */
    public final zy1 f4343Z;

    /* JADX INFO: renamed from: a */
    public final vy1 f4344a;

    /* JADX INFO: renamed from: a0 */
    public final a70 f4345a0;

    /* JADX INFO: renamed from: b */
    public final String f4346b;

    /* JADX INFO: renamed from: b0 */
    public final po3 f4347b0;

    /* JADX INFO: renamed from: c */
    public final mr2 f4348c;

    /* JADX INFO: renamed from: c0 */
    public int f4349c0;

    /* JADX INFO: renamed from: d */
    public final ir2 f4350d;

    /* JADX INFO: renamed from: e */
    public final wx4 f4351e;

    /* JADX INFO: renamed from: f */
    public final C3060yu f4352f;

    /* JADX INFO: renamed from: g */
    public final cg2 f4353g;

    /* JADX INFO: renamed from: h */
    public final Executor f4354h;

    /* JADX INFO: renamed from: i */
    public final kd1 f4355i;

    /* JADX INFO: renamed from: j */
    public final wf2 f4356j;

    /* JADX INFO: renamed from: k */
    public final wf2 f4357k;

    /* JADX INFO: renamed from: l */
    public final xp0 f4358l;

    /* JADX INFO: renamed from: m */
    public final dd0 f4359m;

    /* JADX INFO: renamed from: n */
    public final ph0 f4360n;

    /* JADX INFO: renamed from: o */
    public final x50 f4361o;

    /* JADX INFO: renamed from: p */
    public final x94 f4362p;

    /* JADX INFO: renamed from: q */
    public final long f4363q;

    /* JADX INFO: renamed from: r */
    public final a70 f4364r;

    /* JADX INFO: renamed from: s */
    public final jc4 f4365s;

    /* JADX INFO: renamed from: t */
    public final AbstractC2489lw f4366t;

    /* JADX INFO: renamed from: u */
    public final ArrayList f4367u;

    /* JADX INFO: renamed from: v */
    public pq3 f4368v;

    /* JADX INFO: renamed from: w */
    public boolean f4369w;

    /* JADX INFO: renamed from: x */
    public xf2 f4370x;

    /* JADX INFO: renamed from: y */
    public volatile m92 f4371y;

    /* JADX INFO: renamed from: z */
    public boolean f4372z;

    static {
        j64 j64Var = j64.f8227o;
        f4312f0 = j64Var.m6334h("Channel shutdownNow invoked");
        f4313g0 = j64Var.m6334h("Channel shutdown invoked");
        f4314h0 = j64Var.m6334h("Subchannel shutdown invoked");
        f4315i0 = new lg2(null, new HashMap(), new HashMap(), null, null, null);
        f4316j0 = new qf2();
        f4317k0 = new xk0(1);
    }

    public eg2(fg2 fg2Var, d23 d23Var, jc4 jc4Var, kd1 kd1Var, x94 x94Var, ArrayList arrayList) {
        int i;
        xp0 xp0Var = xp0.f19107f;
        dd0 dd0Var = new dd0(new tf2(this));
        this.f4359m = dd0Var;
        a70 a70Var = new a70();
        a70Var.f138b = new ArrayList();
        a70Var.f137a = x60.f18736d;
        this.f4364r = a70Var;
        this.f4318A = new HashSet(16, 0.75f);
        this.f4320C = new Object();
        this.f4321D = new HashSet(1, 0.75f);
        by3 by3Var = new by3();
        by3Var.f1866d = this;
        by3Var.f1863a = new Object();
        by3Var.f1864b = new HashSet();
        this.f4323F = by3Var;
        this.f4324G = new AtomicBoolean(false);
        this.f4328K = new CountDownLatch(1);
        this.f4349c0 = 1;
        this.f4335R = f4315i0;
        this.f4336S = false;
        this.f4338U = new kd1(18);
        this.f4342Y = ih0.f7205d;
        r55 r55Var = new r55(this, 18);
        this.f4343Z = new zy1(this, 1);
        a70 a70Var2 = new a70();
        a70Var2.f138b = this;
        this.f4345a0 = a70Var2;
        String str = fg2Var.f5011f;
        jd1.m6448t(str, "target");
        this.f4346b = str;
        vy1 vy1Var = new vy1(vy1.f17958d.incrementAndGet(), "Channel", str);
        this.f4344a = vy1Var;
        this.f4358l = xp0Var;
        kd1 kd1Var2 = fg2Var.f5006a;
        jd1.m6448t(kd1Var2, "executorPool");
        this.f4355i = kd1Var2;
        Executor executor = (Executor) r14.m9439a((q14) kd1Var2.f9110b);
        jd1.m6448t(executor, "executor");
        this.f4354h = executor;
        kd1 kd1Var3 = fg2Var.f5007b;
        jd1.m6448t(kd1Var3, "offloadExecutorPool");
        wf2 wf2Var = new wf2(kd1Var3);
        this.f4357k = wf2Var;
        C3060yu c3060yu = new C3060yu(d23Var, wf2Var);
        this.f4352f = c3060yu;
        cg2 cg2Var = new cg2(d23Var.f3399d);
        this.f4353g = cg2Var;
        C1499gx c1499gx = new C1499gx(vy1Var, xp0Var.m11360h(), n32.m7633i("Channel for '", str, "'"));
        this.f4331N = c1499gx;
        C3112zw c3112zw = new C3112zw(c1499gx, xp0Var);
        this.f4332O = c3112zw;
        xh3 xh3Var = kf1.f9170m;
        boolean z = fg2Var.f5020o;
        this.f4341X = z;
        wx4 wx4Var = new wx4(fg2Var.f5012g);
        this.f4351e = wx4Var;
        mr2 mr2Var = fg2Var.f5009d;
        this.f4348c = mr2Var;
        st3 st3Var = new st3(z, fg2Var.f5016k, fg2Var.f5017l, wx4Var);
        e23 e23Var = (e23) fg2Var.f5029x.f14600b;
        int iM1357C = ba0.m1357C(e23Var.f4042g);
        if (iM1357C == 0) {
            i = 443;
        } else if (iM1357C == 1) {
            i = 80;
        } else {
            C0522cg.m1948h(n32.m7646v(e23Var.f4042g).concat(" not handled"));
            i = 0;
        }
        Integer numValueOf = Integer.valueOf(i);
        xh3Var.getClass();
        ir2 ir2Var = new ir2(numValueOf, xh3Var, dd0Var, st3Var, cg2Var, c3112zw, wf2Var);
        this.f4350d = ir2Var;
        c3060yu.f20011a.getClass();
        this.f4368v = m3386s(str, mr2Var, ir2Var, Collections.singleton(InetSocketAddress.class));
        this.f4356j = new wf2(kd1Var);
        cl0 cl0Var = new cl0(executor, dd0Var);
        this.f4322E = cl0Var;
        cl0Var.mo1998e(r55Var);
        this.f4365s = jc4Var;
        boolean z2 = fg2Var.f5022q;
        this.f4337T = z2;
        bg2 bg2Var = new bg2(this, this.f4368v.mo8925B());
        this.f4334Q = bg2Var;
        Iterator it = arrayList.iterator();
        AbstractC2489lw h00Var = bg2Var;
        while (it.hasNext()) {
            if (it.next() != null) {
                xh2.m11303i();
                throw null;
            }
            h00Var = new h00(h00Var);
        }
        this.f4366t = h00Var;
        this.f4367u = new ArrayList(fg2Var.f5010e);
        jd1.m6448t(x94Var, "stopwatchSupplier");
        this.f4362p = x94Var;
        long j = fg2Var.f5015j;
        if (j == -1) {
            this.f4363q = j;
        } else {
            jd1.m6435k(j, "invalid idleTimeoutMillis %s", j >= fg2.f4999A);
            this.f4363q = fg2Var.f5015j;
        }
        this.f4347b0 = new po3(new rf2(this, 5), dd0Var, c3060yu.f20011a.f3399d, (p64) x94Var.get());
        ph0 ph0Var = fg2Var.f5013h;
        jd1.m6448t(ph0Var, "decompressorRegistry");
        this.f4360n = ph0Var;
        x50 x50Var = fg2Var.f5014i;
        jd1.m6448t(x50Var, "compressorRegistry");
        this.f4361o = x50Var;
        this.f4340W = fg2Var.f5018m;
        this.f4339V = fg2Var.f5019n;
        this.f4329L = new xp0(21);
        this.f4330M = new by3(3);
        py1 py1Var = fg2Var.f5021p;
        py1Var.getClass();
        this.f4333P = py1Var;
        if (z2) {
            return;
        }
        this.f4336S = true;
    }

    /* JADX INFO: renamed from: n */
    public static void m3383n(eg2 eg2Var) {
        eg2Var.m3397v(true);
        cl0 cl0Var = eg2Var.f4322E;
        cl0Var.m2001h(null);
        eg2Var.f4332O.mo4751q(2, "Entering IDLE state");
        eg2Var.f4364r.m187b(x60.f18736d);
        zy1 zy1Var = eg2Var.f4343Z;
        Object[] objArr = {eg2Var.f4320C, cl0Var};
        zy1Var.getClass();
        for (int i = 0; i < 2; i++) {
            if (((Set) zy1Var.f19021a).contains(objArr[i])) {
                eg2Var.m3394r();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m3384o(eg2 eg2Var) {
        if (eg2Var.f4325H) {
            for (iz1 iz1Var : eg2Var.f4318A) {
                dd0 dd0Var = iz1Var.f7654k;
                j64 j64Var = f4312f0;
                dd0Var.execute(new bz1(iz1Var, j64Var, 0));
                dd0Var.execute(new bz1(iz1Var, j64Var, 1));
            }
            Iterator it = eg2Var.f4321D.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                xh2.m11303i();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m3385p(eg2 eg2Var) {
        if (!eg2Var.f4327J && eg2Var.f4324G.get() && eg2Var.f4318A.isEmpty() && eg2Var.f4321D.isEmpty()) {
            eg2Var.f4332O.mo4751q(2, "Terminated");
            kd1 kd1Var = eg2Var.f4355i;
            r14.m9440b((q14) kd1Var.f9110b, eg2Var.f4354h);
            wf2 wf2Var = eg2Var.f4356j;
            synchronized (wf2Var) {
                Executor executor = wf2Var.f18288b;
                if (executor != null) {
                    r14.m9440b((q14) ((kd1) wf2Var.f18289c).f9110b, executor);
                    wf2Var.f18288b = null;
                }
            }
            wf2 wf2Var2 = eg2Var.f4357k;
            synchronized (wf2Var2) {
                Executor executor2 = wf2Var2.f18288b;
                if (executor2 != null) {
                    r14.m9440b((q14) ((kd1) wf2Var2.f18289c).f9110b, executor2);
                    wf2Var2.f18288b = null;
                }
            }
            eg2Var.f4352f.close();
            eg2Var.f4327J = true;
            eg2Var.f4328K.countDown();
        }
    }

    /* JADX INFO: renamed from: s */
    public static pq3 m3386s(String str, mr2 mr2Var, ir2 ir2Var, Collection collection) {
        URI uri;
        lr2 lr2Var;
        ir2 ir2Var2;
        rn0 rn0Var;
        String str2;
        String str3;
        String str4;
        nr1 nr1Var;
        nr1 nr1Var2;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e) {
            sb.append(e.getMessage());
            uri = null;
        }
        if (uri == null) {
            lr2Var = null;
        } else {
            String scheme = uri.getScheme();
            if (scheme == null) {
                mr2Var.getClass();
                lr2Var = null;
            } else {
                synchronized (mr2Var) {
                    nr1Var2 = mr2Var.f10754c;
                }
                lr2Var = (lr2) ((zm3) nr1Var2).get(scheme.toLowerCase(Locale.US));
            }
        }
        if (lr2Var == null && !f4311e0.matcher(str).matches()) {
            try {
                synchronized (mr2Var) {
                    str4 = mr2Var.f10752a;
                }
                uri = new URI(str4, "", "/" + str, null);
                String scheme2 = uri.getScheme();
                if (scheme2 == null) {
                    lr2Var = null;
                } else {
                    synchronized (mr2Var) {
                        nr1Var = mr2Var.f10754c;
                    }
                    lr2Var = (lr2) ((zm3) nr1Var).get(scheme2.toLowerCase(Locale.US));
                }
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        if (lr2Var == null) {
            if (sb.length() > 0) {
                str3 = " (" + ((Object) sb) + ")";
            } else {
                str3 = "";
            }
            throw new IllegalArgumentException(n32.m7633i("Could not find a NameResolverProvider for ", str, str3));
        }
        if (collection != null && !collection.containsAll(Collections.singleton(InetSocketAddress.class))) {
            C0522cg.m1952l(vc4.m10664q("Address types of NameResolver '", uri.getScheme(), "' for '", str, "' not supported by transport"));
            return null;
        }
        if ("dns".equals(uri.getScheme())) {
            String path = uri.getPath();
            jd1.m6448t(path, "targetPath");
            jd1.m6445q(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
            String strSubstring = path.substring(1);
            uri.getAuthority();
            ir2Var2 = ir2Var;
            rn0Var = new rn0(strSubstring, ir2Var2, kf1.f9173p, new p64(), sn0.f15594a);
        } else {
            ir2Var2 = ir2Var;
            rn0Var = null;
        }
        if (rn0Var != null) {
            jc4 jc4Var = new jc4(15);
            cg2 cg2Var = ir2Var2.f7489e;
            if (cg2Var != null) {
                dd0 dd0Var = ir2Var2.f7487c;
                return new pq3(rn0Var, new C1489gn(jc4Var, cg2Var, dd0Var), dd0Var);
            }
            C0522cg.m1953m("ScheduledExecutorService not set in Builder");
            return null;
        }
        if (sb.length() > 0) {
            str2 = " (" + ((Object) sb) + ")";
        } else {
            str2 = "";
        }
        throw new IllegalArgumentException(n32.m7633i("cannot create a NameResolver for ", str, str2));
    }

    @Override // p000.ry1
    /* JADX INFO: renamed from: c */
    public final vy1 mo1996c() {
        return this.f4344a;
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: f */
    public final String mo1453f() {
        return this.f4366t.mo1453f();
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: g */
    public final AbstractC2634oz mo1454g(sl2 sl2Var, C0447av c0447av) {
        return this.f4366t.mo1454g(sl2Var, c0447av);
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: h */
    public final boolean mo3387h(long j) {
        return this.f4328K.await(j, TimeUnit.SECONDS);
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: i */
    public final void mo3388i() {
        this.f4359m.execute(new rf2(this, 1));
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: j */
    public final x60 mo3389j() {
        x60 x60Var = (x60) this.f4364r.f137a;
        if (x60Var == null) {
            a34.m138k("Channel state API is not implemented");
            return null;
        }
        if (x60Var == x60.f18736d) {
            this.f4359m.execute(new rf2(this, 2));
        }
        return x60Var;
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: k */
    public final void mo3390k(x60 x60Var, gf1 gf1Var) {
        this.f4359m.execute(new uk0(this, gf1Var, x60Var, 2));
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: l */
    public final /* bridge */ /* synthetic */ of2 mo3391l() {
        m3396u();
        return this;
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: m */
    public final of2 mo3392m() {
        this.f4332O.mo4751q(1, "shutdownNow() called");
        m3396u();
        bg2 bg2Var = this.f4334Q;
        bg2Var.f1519d.f4359m.execute(new zf2(bg2Var, 1));
        this.f4359m.execute(new rf2(this, 4));
        return this;
    }

    /* JADX INFO: renamed from: q */
    public final void m3393q(boolean z) {
        ScheduledFuture scheduledFuture;
        po3 po3Var = this.f4347b0;
        po3Var.f13562f = false;
        if (!z || (scheduledFuture = po3Var.f13563g) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        po3Var.f13563g = null;
    }

    /* JADX INFO: renamed from: r */
    public final void m3394r() {
        this.f4359m.m3049f();
        if (this.f4324G.get() || this.f4372z) {
            return;
        }
        if (((Set) this.f4343Z.f19021a).isEmpty()) {
            m3395t();
        } else {
            m3393q(false);
        }
        if (this.f4370x != null) {
            return;
        }
        this.f4332O.mo4751q(2, "Exiting idle mode");
        xf2 xf2Var = new xf2(this);
        wx4 wx4Var = this.f4351e;
        wx4Var.getClass();
        by3 by3Var = new by3();
        by3Var.f1866d = wx4Var;
        by3Var.f1863a = xf2Var;
        q92 q92Var = (q92) wx4Var.f18595b;
        String str = (String) wx4Var.f18596c;
        p92 p92VarM9170b = q92Var.m9170b(str);
        by3Var.f1865c = p92VarM9170b;
        if (p92VarM9170b == null) {
            C0522cg.m1953m(n32.m7633i("Could not find policy '", str, "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files."));
            throw null;
        }
        by3Var.f1864b = p92VarM9170b.mo4727b(xf2Var);
        xf2Var.f18927o = by3Var;
        this.f4370x = xf2Var;
        this.f4368v.mo8928R(new yf2(this, xf2Var, this.f4368v));
        this.f4369w = true;
    }

    /* JADX INFO: renamed from: t */
    public final void m3395t() {
        long j = this.f4363q;
        if (j == -1) {
            return;
        }
        po3 po3Var = this.f4347b0;
        po3Var.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(j);
        long jM8756a = po3Var.f13560d.m8756a() + nanos;
        po3Var.f13562f = true;
        if (jM8756a - po3Var.f13561e < 0 || po3Var.f13563g == null) {
            ScheduledFuture scheduledFuture = po3Var.f13563g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            po3Var.f13563g = po3Var.f13557a.schedule(new oo3(po3Var, 1), nanos, TimeUnit.NANOSECONDS);
        }
        po3Var.f13561e = jM8756a;
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10229a(this.f4344a.f17961c, "logId");
        u11VarM9565A.m10230b(this.f4346b, "target");
        return u11VarM9565A.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m3396u() {
        this.f4332O.mo4751q(1, "shutdown() called");
        int i = 0;
        if (this.f4324G.compareAndSet(false, true)) {
            rf2 rf2Var = new rf2(this, 3);
            dd0 dd0Var = this.f4359m;
            dd0Var.execute(rf2Var);
            bg2 bg2Var = this.f4334Q;
            bg2Var.f1519d.f4359m.execute(new zf2(bg2Var, i));
            dd0Var.execute(new rf2(this, 0));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m3397v(boolean z) {
        this.f4359m.m3049f();
        if (z) {
            jd1.m6401A(this.f4369w, "nameResolver is not started");
            jd1.m6401A(this.f4370x != null, "lbHelper is null");
        }
        pq3 pq3Var = this.f4368v;
        if (pq3Var != null) {
            pq3Var.mo8927Q();
            this.f4369w = false;
            if (z) {
                String str = this.f4346b;
                mr2 mr2Var = this.f4348c;
                ir2 ir2Var = this.f4350d;
                this.f4352f.f20011a.getClass();
                this.f4368v = m3386s(str, mr2Var, ir2Var, Collections.singleton(InetSocketAddress.class));
            } else {
                this.f4368v = null;
            }
        }
        xf2 xf2Var = this.f4370x;
        if (xf2Var != null) {
            by3 by3Var = xf2Var.f18927o;
            ((o92) by3Var.f1864b).mo4464f();
            by3Var.f1864b = null;
            this.f4370x = null;
        }
        this.f4371y = null;
    }
}
