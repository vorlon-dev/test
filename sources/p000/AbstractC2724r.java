package p000;

import java.util.logging.Logger;

/* JADX INFO: renamed from: r */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2724r implements j00, v64 {

    /* JADX INFO: renamed from: g */
    public static final Logger f14481g = Logger.getLogger(AbstractC2724r.class.getName());

    /* JADX INFO: renamed from: a */
    public final wx4 f14482a;

    /* JADX INFO: renamed from: b */
    public final t81 f14483b;

    /* JADX INFO: renamed from: c */
    public final boolean f14484c;

    /* JADX INFO: renamed from: d */
    public final boolean f14485d;

    /* JADX INFO: renamed from: e */
    public fl2 f14486e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f14487f;

    public AbstractC2724r(jg1 jg1Var, h64 h64Var, wx4 wx4Var, fl2 fl2Var, C0447av c0447av, boolean z) {
        jd1.m6448t(fl2Var, "headers");
        jd1.m6448t(wx4Var, "transportTracer");
        this.f14482a = wx4Var;
        this.f14484c = !Boolean.TRUE.equals(c0447av.m1255a(kf1.f9171n));
        this.f14485d = z;
        if (!z) {
            this.f14483b = new ok2(this, jg1Var, h64Var);
            this.f14486e = fl2Var;
            return;
        }
        C2635p c2635p = new C2635p();
        c2635p.f13042e = this;
        jd1.m6448t(fl2Var, "headers");
        c2635p.f13039b = fl2Var;
        c2635p.f13040c = h64Var;
        this.f14483b = c2635p;
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: a */
    public final void mo3241a(int i) {
        this.f14483b.mo8153a(i);
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: b */
    public final void mo3242b(boolean z) {
        this.f14483b.mo8154b(z);
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: c */
    public final void mo3243c(v00 v00Var) {
        this.f14483b.mo8155c(v00Var);
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: d */
    public final void mo1516d(eg1 eg1Var) {
        eg1Var.m3382a(((h23) this).f6308n.f19636a.get(vx5.f17942b), "remote_addr");
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: e */
    public final void mo3244e(hh3 hh3Var) {
        t81 t81Var = this.f14483b;
        try {
            if (!t81Var.isClosed()) {
                t81Var.mo8156d(hh3Var);
            }
        } finally {
            kf1.m6754b(hh3Var);
        }
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: f */
    public final void mo1517f(j64 j64Var) {
        jd1.m6443o(!j64Var.m6332f(), "Should not cancel with OK status");
        this.f14487f = true;
        gr3 gr3Var = ((h23) this).f6307m;
        gr3Var.getClass();
        ha3.m4460c();
        try {
            synchronized (((h23) gr3Var.f6099b).f6306l.f5557v) {
                ((h23) gr3Var.f6099b).f6306l.m3998d(j64Var, true, null);
            }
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

    @Override // p000.v64
    public final void flush() {
        t81 t81Var = this.f14483b;
        if (t81Var.isClosed()) {
            return;
        }
        t81Var.flush();
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: g */
    public final void mo3245g(int i) {
        g23 g23Var = ((h23) this).f6306l;
        g23Var.getClass();
        ha3.m4459b();
        RunnableC2350j2 runnableC2350j2 = new RunnableC2350j2(g23Var, i, 0);
        synchronized (g23Var.f5557v) {
            runnableC2350j2.run();
        }
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: h */
    public final void mo3246h(int i) {
        ((h23) this).f6306l.f5536a.f10013b = i;
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: i */
    public final void mo3247i() {
        g23 g23Var = ((h23) this).f6306l;
        lk2 lk2Var = g23Var.f5539d;
        lk2Var.f10012a = g23Var;
        g23Var.f5536a = lk2Var;
    }

    @Override // p000.v64
    public final boolean isReady() {
        return ((h23) this).f6306l.m4002i() && !this.f14487f;
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: j */
    public final void mo3248j(ph0 ph0Var) {
        g23 g23Var = ((h23) this).f6306l;
        jd1.m6401A(g23Var.f5545j == null, "Already called start");
        jd1.m6448t(ph0Var, "decompressorRegistry");
        g23Var.f5546k = ph0Var;
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: k */
    public final void mo3249k(ih0 ih0Var) {
        fl2 fl2Var = this.f14486e;
        al2 al2Var = kf1.f9160c;
        fl2Var.m3663a(al2Var);
        this.f14486e.m3668f(al2Var, Long.valueOf(Math.max(0L, ih0Var.m4937b())));
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: l */
    public final void mo3250l() {
        h23 h23Var = (h23) this;
        if (h23Var.f6306l.f5549n) {
            return;
        }
        h23Var.f6306l.f5549n = true;
        this.f14483b.close();
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: m */
    public final void mo3251m(l00 l00Var) {
        h23 h23Var = (h23) this;
        g23 g23Var = h23Var.f6306l;
        jd1.m6401A(g23Var.f5545j == null, "Already called setListener");
        jd1.m6448t(l00Var, "listener");
        g23Var.f5545j = l00Var;
        if (this.f14485d) {
            return;
        }
        h23Var.f6307m.m4281A(this.f14486e, null);
        this.f14486e = null;
    }

    /* JADX INFO: renamed from: n */
    public final void m9433n(s23 s23Var, boolean z, boolean z2, int i) {
        C2714qs c2714qs;
        jd1.m6443o(s23Var != null || z, "null frame before EOS");
        gr3 gr3Var = ((h23) this).f6307m;
        gr3Var.getClass();
        ha3.m4460c();
        try {
            if (s23Var == null) {
                c2714qs = h23.f6301p;
            } else {
                c2714qs = s23Var.f15140a;
                int i2 = (int) c2714qs.f14365b;
                if (i2 > 0) {
                    g23 g23Var = ((h23) gr3Var.f6099b).f6306l;
                    synchronized (g23Var.f5537b) {
                        g23Var.f5540e += i2;
                    }
                }
            }
            synchronized (((h23) gr3Var.f6099b).f6306l.f5557v) {
                g23.m3994b(((h23) gr3Var.f6099b).f6306l, c2714qs, z, z2);
                wx4 wx4Var = ((h23) gr3Var.f6099b).f14482a;
                if (i == 0) {
                    wx4Var.getClass();
                } else {
                    wx4Var.getClass();
                    ((xp0) wx4Var.f18595b).m11360h();
                }
            }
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
}
