package p000;

import com.google.protobuf.MessageLite;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: tz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2854tz extends AbstractC2634oz {

    /* JADX INFO: renamed from: q */
    public static final Logger f16611q = Logger.getLogger(C2854tz.class.getName());

    /* JADX INFO: renamed from: r */
    public static final double f16612r;

    /* JADX INFO: renamed from: a */
    public final sl2 f16613a;

    /* JADX INFO: renamed from: b */
    public final Executor f16614b;

    /* JADX INFO: renamed from: c */
    public final boolean f16615c;

    /* JADX INFO: renamed from: d */
    public final by3 f16616d;

    /* JADX INFO: renamed from: e */
    public final l80 f16617e;

    /* JADX INFO: renamed from: f */
    public volatile ScheduledFuture f16618f;

    /* JADX INFO: renamed from: g */
    public final boolean f16619g;

    /* JADX INFO: renamed from: h */
    public C0447av f16620h;

    /* JADX INFO: renamed from: i */
    public j00 f16621i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f16622j;

    /* JADX INFO: renamed from: k */
    public boolean f16623k;

    /* JADX INFO: renamed from: l */
    public boolean f16624l;

    /* JADX INFO: renamed from: m */
    public final a70 f16625m;

    /* JADX INFO: renamed from: n */
    public final ScheduledExecutorService f16626n;

    /* JADX INFO: renamed from: o */
    public ph0 f16627o = ph0.f13438d;

    /* JADX INFO: renamed from: p */
    public x50 f16628p = x50.f18722b;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        f16612r = 1.0E9d;
    }

    public C2854tz(sl2 sl2Var, Executor executor, C0447av c0447av, a70 a70Var, ScheduledExecutorService scheduledExecutorService, by3 by3Var) {
        this.f16613a = sl2Var;
        String str = sl2Var.f15523b;
        System.identityHashCode(this);
        ha3.f6472a.getClass();
        if (executor == vm0.f17763a) {
            this.f16614b = new gx3();
            this.f16615c = true;
        } else {
            this.f16614b = new nx3(executor);
            this.f16615c = false;
        }
        this.f16616d = by3Var;
        this.f16617e = l80.m7109b();
        rl2 rl2Var = sl2Var.f15522a;
        this.f16619g = rl2Var == rl2.f14862a || rl2Var == rl2.f14863b;
        this.f16620h = c0447av;
        this.f16625m = a70Var;
        this.f16626n = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m10210a(String str, Throwable th) {
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            f16611q.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (this.f16623k) {
            return;
        }
        this.f16623k = true;
        try {
            if (this.f16621i != null) {
                j64 j64Var = j64.f8218f;
                j64 j64VarM6334h = str != null ? j64Var.m6334h(str) : j64Var.m6334h("Call cancelled without message");
                if (th != null) {
                    j64VarM6334h = j64VarM6334h.m6333g(th);
                }
                this.f16621i.mo1517f(j64VarM6334h);
            }
        } finally {
            m10211b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10211b() {
        this.f16617e.getClass();
        ScheduledFuture scheduledFuture = this.f16618f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10212c(Object obj) {
        jd1.m6401A(this.f16621i != null, "Not started");
        jd1.m6401A(!this.f16623k, "call was cancelled");
        jd1.m6401A(!this.f16624l, "call was half-closed");
        try {
            j00 j00Var = this.f16621i;
            if (j00Var instanceof uf2) {
                ((uf2) j00Var).m10390v(obj);
            } else {
                ih3 ih3Var = this.f16613a.f15525d;
                ih3Var.getClass();
                j00Var.mo3244e(new hh3((MessageLite) obj, ih3Var.f7219a));
            }
            if (this.f16619g) {
                return;
            }
            this.f16621i.flush();
        } catch (Error e) {
            this.f16621i.mo1517f(j64.f8218f.m6334h("Client sendMessage() failed with Error"));
            throw e;
        } catch (RuntimeException e2) {
            this.f16621i.mo1517f(j64.f8218f.m6333g(e2).m6334h("Failed to stream message"));
        }
    }

    @Override // p000.AbstractC2634oz
    public final void cancel(String str, Throwable th) {
        ha3.m4460c();
        try {
            ha3.m4458a();
            m10210a(str, th);
            ha3.f6472a.getClass();
        } catch (Throwable th2) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10213d(AbstractC2583nz abstractC2583nz, fl2 fl2Var) {
        long j;
        C0447av c0447av;
        v00 v00Var;
        j00 uf2Var;
        v00 v00Var2 = v00.f17387b;
        jd1.m6401A(this.f16621i == null, "Already started");
        jd1.m6401A(!this.f16623k, "call was cancelled");
        jd1.m6448t(abstractC2583nz, "observer");
        jd1.m6448t(fl2Var, "headers");
        this.f16617e.getClass();
        C0447av c0447av2 = this.f16620h;
        C3108zu c3108zu = jg2.f8432g;
        jg2 jg2Var = (jg2) c0447av2.m1255a(c3108zu);
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (jg2Var == null) {
            j = 0;
        } else {
            Integer num = jg2Var.f8436d;
            Integer num2 = jg2Var.f8435c;
            Long l = jg2Var.f8433a;
            if (l != null) {
                long jLongValue = l.longValue();
                if (timeUnit == null) {
                    C0522cg.m1954n("units");
                    return;
                }
                ih0 ih0Var = new ih0(jLongValue);
                C0447av c0447av3 = this.f16620h;
                ih0 ih0Var2 = c0447av3.f1112a;
                if (ih0Var2 != null) {
                    jg1 jg1Var = ih0Var.f7207a;
                    j = 0;
                    if (jg1Var != ih0Var2.f7207a) {
                        StringBuilder sb = new StringBuilder("Tickers (");
                        sb.append(jg1Var);
                        jg1 jg1Var2 = ih0Var2.f7207a;
                        sb.append(" and ");
                        sb.append(jg1Var2);
                        sb.append(") don't match. Custom Ticker should only be used in tests!");
                        throw new AssertionError(sb.toString());
                    }
                    if (ih0Var.f7208b - ih0Var2.f7208b < 0) {
                    }
                } else {
                    j = 0;
                }
                c0447av3.getClass();
                C2527ml c2527mlM1254b = C0447av.m1254b(c0447av3);
                c2527mlM1254b.f10673d = ih0Var;
                this.f16620h = new C0447av(c2527mlM1254b);
            } else {
                j = 0;
            }
            Boolean bool = jg2Var.f8434b;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                C0447av c0447av4 = this.f16620h;
                c0447av4.getClass();
                if (zBooleanValue) {
                    C2527ml c2527mlM1254b2 = C0447av.m1254b(c0447av4);
                    c2527mlM1254b2.f10678x = Boolean.TRUE;
                    c0447av = new C0447av(c2527mlM1254b2);
                } else {
                    C2527ml c2527mlM1254b3 = C0447av.m1254b(c0447av4);
                    c2527mlM1254b3.f10678x = Boolean.FALSE;
                    c0447av = new C0447av(c2527mlM1254b3);
                }
                this.f16620h = c0447av;
            }
            if (num2 != null) {
                C0447av c0447av5 = this.f16620h;
                Integer num3 = c0447av5.f1119h;
                if (num3 != null) {
                    this.f16620h = c0447av5.m1256c(Math.min(num3.intValue(), num2.intValue()));
                } else {
                    this.f16620h = c0447av5.m1256c(num2.intValue());
                }
            }
            if (num != null) {
                C0447av c0447av6 = this.f16620h;
                Integer num4 = c0447av6.f1120i;
                if (num4 != null) {
                    this.f16620h = c0447av6.m1257d(Math.min(num4.intValue(), num.intValue()));
                } else {
                    this.f16620h = c0447av6.m1257d(num.intValue());
                }
            }
        }
        String str = this.f16620h.f1115d;
        if (str != null) {
            v00 v00Var3 = (v00) this.f16628p.f18723a.get(str);
            if (v00Var3 == null) {
                this.f16621i = iu2.f7538a;
                this.f16614b.execute(new C2678pz(this, abstractC2583nz, str));
                return;
            }
            v00Var = v00Var3;
        } else {
            v00Var = v00Var2;
        }
        ph0 ph0Var = this.f16627o;
        fl2Var.m3663a(kf1.f9165h);
        cl2 cl2Var = kf1.f9161d;
        fl2Var.m3663a(cl2Var);
        if (v00Var != v00Var2) {
            fl2Var.m3668f(cl2Var, v00Var.m10552a());
        }
        cl2 cl2Var2 = kf1.f9162e;
        fl2Var.m3663a(cl2Var2);
        byte[] bArr = ph0Var.f13440b;
        if (bArr.length != 0) {
            fl2Var.m3668f(cl2Var2, bArr);
        }
        fl2Var.m3663a(kf1.f9163f);
        fl2Var.m3663a(kf1.f9164g);
        ih0 ih0Var3 = this.f16620h.f1112a;
        this.f16617e.getClass();
        ih0 ih0Var4 = ih0Var3 == null ? null : ih0Var3;
        if (ih0Var4 == null || !ih0Var4.m4936a()) {
            this.f16617e.getClass();
            ih0 ih0Var5 = this.f16620h.f1112a;
            Logger logger = f16611q;
            if (logger.isLoggable(Level.FINE) && ih0Var4 != null && ih0Var4.equals(null)) {
                long jMax = Math.max(j, ih0Var4.m4937b());
                Locale locale = Locale.US;
                StringBuilder sb2 = new StringBuilder(n32.m7631g(jMax, "Call timeout set to '", "' ns, due to context deadline."));
                if (ih0Var5 == null) {
                    sb2.append(" Explicit call timeout was not set.");
                } else {
                    sb2.append(" Explicit call timeout was '" + ih0Var5.m4937b() + "' ns.");
                }
                logger.fine(sb2.toString());
            }
            a70 a70Var = this.f16625m;
            sl2 sl2Var = this.f16613a;
            C0447av c0447av7 = this.f16620h;
            l80 l80Var = this.f16617e;
            if (((eg2) a70Var.f138b).f4341X) {
                jg2 jg2Var2 = (jg2) c0447av7.m1255a(c3108zu);
                uf2Var = new uf2(a70Var, sl2Var, fl2Var, c0447av7, jg2Var2 == null ? null : jg2Var2.f8437e, jg2Var2 == null ? null : jg2Var2.f8438f, l80Var);
            } else {
                n00 n00VarM186a = a70Var.m186a(new mb3(sl2Var, fl2Var, c0447av7));
                l80 l80VarM7110a = l80Var.m7110a();
                try {
                    uf2Var = n00VarM186a.mo1994a(sl2Var, fl2Var, c0447av7, kf1.m6755c(c0447av7, fl2Var, 0, false));
                    l80Var.m7111c(l80VarM7110a);
                } catch (Throwable th) {
                    l80Var.m7111c(l80VarM7110a);
                    throw th;
                }
            }
            this.f16621i = uf2Var;
        } else {
            nz1[] nz1VarArrM6755c = kf1.m6755c(this.f16620h, fl2Var, 0, false);
            ih0 ih0Var6 = this.f16620h.f1112a;
            this.f16617e.getClass();
            String str2 = ih0Var6 == null ? "Context" : "CallOptions";
            Long l2 = (Long) this.f16620h.m1255a(nz1.f11478a);
            double dM4937b = ih0Var4.m4937b();
            double d = f16612r;
            this.f16621i = new kw0(j64.f8220h.m6334h(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str2, Double.valueOf(dM4937b / d), Double.valueOf(l2 == null ? 0.0d : l2.longValue() / d))), k00.f8817a, nz1VarArrM6755c);
        }
        if (this.f16615c) {
            this.f16621i.mo3247i();
        }
        this.f16620h.getClass();
        Integer num5 = this.f16620h.f1119h;
        if (num5 != null) {
            this.f16621i.mo3246h(num5.intValue());
        }
        Integer num6 = this.f16620h.f1120i;
        if (num6 != null) {
            this.f16621i.mo3241a(num6.intValue());
        }
        if (ih0Var4 != null) {
            this.f16621i.mo3249k(ih0Var4);
        }
        this.f16621i.mo3243c(v00Var);
        this.f16621i.mo3248j(this.f16627o);
        by3 by3Var = this.f16616d;
        ((me2) by3Var.f1864b).mo4527b();
        ((xp0) by3Var.f1863a).m11360h();
        this.f16621i.mo3251m(new lx4(this, abstractC2583nz));
        this.f16617e.getClass();
        Logger logger2 = l80.f9723a;
        if (ih0Var4 != null) {
            this.f16617e.getClass();
            if (!ih0Var4.equals(null) && this.f16626n != null) {
                long jM4937b = ih0Var4.m4937b();
                this.f16618f = this.f16626n.schedule(new yb2(new RunnableC2814sz(this, jM4937b)), jM4937b, timeUnit);
            }
        }
        if (this.f16622j) {
            m10211b();
        }
    }

    @Override // p000.AbstractC2634oz
    public final C3045yf getAttributes() {
        j00 j00Var = this.f16621i;
        return j00Var != null ? j00Var.getAttributes() : C3045yf.f19635b;
    }

    @Override // p000.AbstractC2634oz
    public final void halfClose() {
        ha3.m4460c();
        try {
            ha3.m4458a();
            jd1.m6401A(this.f16621i != null, "Not started");
            jd1.m6401A(!this.f16623k, "call was cancelled");
            jd1.m6401A(!this.f16624l, "call already half-closed");
            this.f16624l = true;
            this.f16621i.mo3250l();
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.AbstractC2634oz
    public final boolean isReady() {
        if (this.f16624l) {
            return false;
        }
        return this.f16621i.isReady();
    }

    @Override // p000.AbstractC2634oz
    public final void request(int i) {
        ha3.m4460c();
        try {
            ha3.m4458a();
            jd1.m6401A(this.f16621i != null, "Not started");
            jd1.m6443o(i >= 0, "Number requested must be non-negative");
            this.f16621i.mo3245g(i);
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.AbstractC2634oz
    public final void sendMessage(Object obj) {
        ha3.m4460c();
        try {
            ha3.m4458a();
            m10212c(obj);
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.AbstractC2634oz
    public final void setMessageCompression(boolean z) {
        jd1.m6401A(this.f16621i != null, "Not started");
        this.f16621i.mo3242b(z);
    }

    @Override // p000.AbstractC2634oz
    public final void start(AbstractC2583nz abstractC2583nz, fl2 fl2Var) {
        ha3.m4460c();
        try {
            ha3.m4458a();
            m10213d(abstractC2583nz, fl2Var);
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f16613a, Constants.METHOD);
        return u11VarM9565A.toString();
    }
}
