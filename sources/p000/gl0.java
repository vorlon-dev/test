package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class gl0 implements j00 {

    /* JADX INFO: renamed from: a */
    public volatile boolean f5990a;

    /* JADX INFO: renamed from: b */
    public l00 f5991b;

    /* JADX INFO: renamed from: c */
    public j00 f5992c;

    /* JADX INFO: renamed from: d */
    public j64 f5993d;

    /* JADX INFO: renamed from: f */
    public fl0 f5995f;

    /* JADX INFO: renamed from: g */
    public long f5996g;

    /* JADX INFO: renamed from: h */
    public long f5997h;

    /* JADX INFO: renamed from: e */
    public List f5994e = new ArrayList();

    /* JADX INFO: renamed from: i */
    public ArrayList f5998i = new ArrayList();

    @Override // p000.j00
    /* JADX INFO: renamed from: a */
    public final void mo3241a(int i) {
        jd1.m6401A(this.f5991b == null, "May only be called before start");
        this.f5998i.add(new dl0(this, i, 2));
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: b */
    public final void mo3242b(boolean z) {
        jd1.m6401A(this.f5991b != null, "May only be called after start");
        if (this.f5990a) {
            this.f5992c.mo3242b(z);
        } else {
            m4226n(new vk0(1, this, z));
        }
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: c */
    public final void mo3243c(v00 v00Var) {
        jd1.m6401A(this.f5991b == null, "May only be called before start");
        this.f5998i.add(new t45(13, this, v00Var));
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: d */
    public void mo1516d(eg1 eg1Var) {
        synchronized (this) {
            try {
                if (this.f5991b == null) {
                    return;
                }
                if (this.f5992c != null) {
                    eg1Var.m3382a(Long.valueOf(this.f5997h - this.f5996g), "buffered_nanos");
                    this.f5992c.mo1516d(eg1Var);
                } else {
                    eg1Var.m3382a(Long.valueOf(System.nanoTime() - this.f5996g), "buffered_nanos");
                    eg1Var.f4309b.add("waiting_for_connection");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: e */
    public final void mo3244e(hh3 hh3Var) {
        jd1.m6401A(this.f5991b != null, "May only be called after start");
        if (this.f5990a) {
            this.f5992c.mo3244e(hh3Var);
        } else {
            m4226n(new t45(16, this, hh3Var));
        }
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: f */
    public void mo1517f(j64 j64Var) {
        boolean z = false;
        boolean z2 = true;
        jd1.m6401A(this.f5991b != null, "May only be called after start");
        jd1.m6448t(j64Var, Constants.REASON);
        synchronized (this) {
            try {
                j00 j00Var = this.f5992c;
                if (j00Var == null) {
                    iu2 iu2Var = iu2.f7538a;
                    if (j00Var != null) {
                        z2 = false;
                    }
                    jd1.m6453y(j00Var, "realStream already set to %s", z2);
                    this.f5992c = iu2Var;
                    this.f5997h = System.nanoTime();
                    this.f5993d = j64Var;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m4226n(new t45(17, this, j64Var));
            return;
        }
        m4227o();
        mo1518q(j64Var);
        this.f5991b.mo1553h(j64Var, k00.f8817a, new fl2());
    }

    @Override // p000.v64
    public final void flush() {
        jd1.m6401A(this.f5991b != null, "May only be called after start");
        if (this.f5990a) {
            this.f5992c.flush();
        } else {
            m4226n(new el0(this, 2));
        }
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: g */
    public final void mo3245g(int i) {
        jd1.m6401A(this.f5991b != null, "May only be called after start");
        if (this.f5990a) {
            this.f5992c.mo3245g(i);
        } else {
            m4226n(new dl0(this, i, 0));
        }
    }

    @Override // p000.j00
    public final C3045yf getAttributes() {
        j00 j00Var;
        synchronized (this) {
            j00Var = this.f5992c;
        }
        return j00Var != null ? j00Var.getAttributes() : C3045yf.f19635b;
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: h */
    public final void mo3246h(int i) {
        jd1.m6401A(this.f5991b == null, "May only be called before start");
        this.f5998i.add(new dl0(this, i, 1));
    }

    @Override // p000.v64
    /* JADX INFO: renamed from: i */
    public final void mo3247i() {
        jd1.m6401A(this.f5991b == null, "May only be called before start");
        this.f5998i.add(new el0(this, 0));
    }

    @Override // p000.v64
    public final boolean isReady() {
        if (this.f5990a) {
            return this.f5992c.isReady();
        }
        return false;
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: j */
    public final void mo3248j(ph0 ph0Var) {
        jd1.m6401A(this.f5991b == null, "May only be called before start");
        jd1.m6448t(ph0Var, "decompressorRegistry");
        this.f5998i.add(new t45(14, this, ph0Var));
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: k */
    public final void mo3249k(ih0 ih0Var) {
        jd1.m6401A(this.f5991b == null, "May only be called before start");
        this.f5998i.add(new t45(15, this, ih0Var));
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: l */
    public final void mo3250l() {
        jd1.m6401A(this.f5991b != null, "May only be called after start");
        m4226n(new el0(this, 3));
    }

    @Override // p000.j00
    /* JADX INFO: renamed from: m */
    public final void mo3251m(l00 l00Var) {
        j64 j64Var;
        boolean z;
        jd1.m6448t(l00Var, "listener");
        jd1.m6401A(this.f5991b == null, "already started");
        synchronized (this) {
            try {
                j64Var = this.f5993d;
                z = this.f5990a;
                if (!z) {
                    fl0 fl0Var = new fl0(l00Var);
                    this.f5995f = fl0Var;
                    l00Var = fl0Var;
                }
                this.f5991b = l00Var;
                this.f5996g = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (j64Var != null) {
            l00Var.mo1553h(j64Var, k00.f8817a, new fl2());
        } else if (z) {
            m4228p(l00Var);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m4226n(Runnable runnable) {
        jd1.m6401A(this.f5991b != null, "May only be called after start");
        synchronized (this) {
            try {
                if (this.f5990a) {
                    runnable.run();
                } else {
                    this.f5994e.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:11:0x001f, B:13:0x0029, B:14:0x002d, B:18:0x0031, B:19:0x0037), top: B:41:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042 A[LOOP:3: B:21:0x003c->B:23:0x0042, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        if (r0.hasNext() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m4227o() {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r5)
            java.util.List r1 = r5.f5994e     // Catch: java.lang.Throwable -> L54
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto L56
            r0 = 0
            r5.f5994e = r0     // Catch: java.lang.Throwable -> L54
            r1 = 1
            r5.f5990a = r1     // Catch: java.lang.Throwable -> L54
            fl0 r2 = r5.f5995f     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L53
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L1e:
            monitor-enter(r2)
            java.util.Collection r3 = r2.f5118c     // Catch: java.lang.Throwable -> L2f
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L2f
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L31
            r2.f5118c = r0     // Catch: java.lang.Throwable -> L2f
            r2.f5116a = r1     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            return
        L2f:
            r5 = move-exception
            goto L51
        L31:
            java.util.Collection r3 = r2.f5118c     // Catch: java.lang.Throwable -> L2f
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L2f
            r2.f5118c = r5     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            java.util.Iterator r5 = r3.iterator()
        L3c:
            boolean r4 = r5.hasNext()
            if (r4 == 0) goto L4c
            java.lang.Object r4 = r5.next()
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r4.run()
            goto L3c
        L4c:
            r3.clear()
            r5 = r3
            goto L1e
        L51:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            throw r5
        L53:
            return
        L54:
            r0 = move-exception
            goto L74
        L56:
            java.util.List r1 = r5.f5994e     // Catch: java.lang.Throwable -> L54
            r5.f5994e = r0     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            java.util.Iterator r0 = r1.iterator()
        L5f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L5f
        L6f:
            r1.clear()
            r0 = r1
            goto L5
        L74:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.gl0.m4227o():void");
    }

    /* JADX INFO: renamed from: p */
    public final void m4228p(l00 l00Var) {
        Iterator it = this.f5998i.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f5998i = null;
        this.f5992c.mo3251m(l00Var);
    }

    /* JADX INFO: renamed from: r */
    public final el0 m4229r(j00 j00Var) {
        synchronized (this) {
            try {
                if (this.f5992c != null) {
                    return null;
                }
                jd1.m6448t(j00Var, "stream");
                j00 j00Var2 = this.f5992c;
                jd1.m6453y(j00Var2, "realStream already set to %s", j00Var2 == null);
                this.f5992c = j00Var;
                this.f5997h = System.nanoTime();
                l00 l00Var = this.f5991b;
                if (l00Var == null) {
                    this.f5994e = null;
                    this.f5990a = true;
                }
                if (l00Var == null) {
                    return null;
                }
                m4228p(l00Var);
                return new el0(this, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo1518q(j64 j64Var) {
    }
}
