package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cl0 implements ng2 {

    /* JADX INFO: renamed from: c */
    public final Executor f2340c;

    /* JADX INFO: renamed from: d */
    public final dd0 f2341d;

    /* JADX INFO: renamed from: e */
    public al0 f2342e;

    /* JADX INFO: renamed from: f */
    public al0 f2343f;

    /* JADX INFO: renamed from: g */
    public al0 f2344g;

    /* JADX INFO: renamed from: h */
    public r55 f2345h;

    /* JADX INFO: renamed from: j */
    public j64 f2347j;

    /* JADX INFO: renamed from: k */
    public m92 f2348k;

    /* JADX INFO: renamed from: l */
    public long f2349l;

    /* JADX INFO: renamed from: a */
    public final vy1 f2338a = vy1.m10788a(cl0.class, null);

    /* JADX INFO: renamed from: b */
    public final Object f2339b = new Object();

    /* JADX INFO: renamed from: i */
    public Collection f2346i = new LinkedHashSet();

    public cl0(Executor executor, dd0 dd0Var) {
        this.f2340c = executor;
        this.f2341d = dd0Var;
    }

    @Override // p000.n00
    /* JADX INFO: renamed from: a */
    public final j00 mo1994a(sl2 sl2Var, fl2 fl2Var, C0447av c0447av, nz1[] nz1VarArr) {
        j00 kw0Var;
        try {
            mb3 mb3Var = new mb3(sl2Var, fl2Var, c0447av);
            m92 m92Var = null;
            long j = -1;
            while (true) {
                synchronized (this.f2339b) {
                    j64 j64Var = this.f2347j;
                    if (j64Var == null) {
                        m92 m92Var2 = this.f2348k;
                        if (m92Var2 != null) {
                            if (m92Var != null && j == this.f2349l) {
                                kw0Var = m1999f(mb3Var, nz1VarArr);
                                break;
                            }
                            j = this.f2349l;
                            n00 n00VarM6758f = kf1.m6758f(m92Var2.mo3351a(mb3Var), Boolean.TRUE.equals(c0447av.f1118g));
                            if (n00VarM6758f != null) {
                                kw0Var = n00VarM6758f.mo1994a(mb3Var.f10467c, mb3Var.f10466b, mb3Var.f10465a, nz1VarArr);
                                break;
                            }
                            m92Var = m92Var2;
                        } else {
                            kw0Var = m1999f(mb3Var, nz1VarArr);
                            break;
                        }
                    } else {
                        kw0Var = new kw0(j64Var, k00.f8817a, nz1VarArr);
                        break;
                    }
                }
            }
            this.f2341d.m3044a();
            return kw0Var;
        } catch (Throwable th) {
            this.f2341d.m3044a();
            throw th;
        }
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: b */
    public final void mo1995b(j64 j64Var) {
        al0 al0Var;
        synchronized (this.f2339b) {
            try {
                if (this.f2347j != null) {
                    return;
                }
                this.f2347j = j64Var;
                this.f2341d.m3045b(new t45(12, this, j64Var));
                if (!m2000g() && (al0Var = this.f2344g) != null) {
                    this.f2341d.m3045b(al0Var);
                    this.f2344g = null;
                }
                this.f2341d.m3044a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.ry1
    /* JADX INFO: renamed from: c */
    public final vy1 mo1996c() {
        return this.f2338a;
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: d */
    public final void mo1997d(j64 j64Var) {
        Collection<bl0> collection;
        al0 al0Var;
        mo1995b(j64Var);
        synchronized (this.f2339b) {
            try {
                collection = this.f2346i;
                al0Var = this.f2344g;
                this.f2344g = null;
                if (!collection.isEmpty()) {
                    this.f2346i = Collections.EMPTY_LIST;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (al0Var != null) {
            for (bl0 bl0Var : collection) {
                el0 el0VarM4229r = bl0Var.m4229r(new kw0(j64Var, k00.f8818b, bl0Var.f1619l));
                if (el0VarM4229r != null) {
                    el0VarM4229r.run();
                }
            }
            this.f2341d.execute(al0Var);
        }
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: e */
    public final Runnable mo1998e(mg2 mg2Var) {
        r55 r55Var = (r55) mg2Var;
        this.f2345h = r55Var;
        this.f2342e = new al0(r55Var, 0);
        this.f2343f = new al0(r55Var, 1);
        this.f2344g = new al0(r55Var, 2);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final bl0 m1999f(mb3 mb3Var, nz1[] nz1VarArr) {
        int size;
        bl0 bl0Var = new bl0(this, mb3Var, nz1VarArr);
        this.f2346i.add(bl0Var);
        synchronized (this.f2339b) {
            size = this.f2346i.size();
        }
        if (size == 1) {
            this.f2341d.m3045b(this.f2342e);
        }
        for (nz1 nz1Var : nz1VarArr) {
            nz1Var.mo7421m();
        }
        return bl0Var;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m2000g() {
        boolean z;
        synchronized (this.f2339b) {
            z = !this.f2346i.isEmpty();
        }
        return z;
    }

    /* JADX INFO: renamed from: h */
    public final void m2001h(m92 m92Var) {
        al0 al0Var;
        synchronized (this.f2339b) {
            this.f2348k = m92Var;
            this.f2349l++;
            if (m92Var != null && m2000g()) {
                ArrayList<bl0> arrayList = new ArrayList(this.f2346i);
                ArrayList arrayList2 = new ArrayList();
                for (bl0 bl0Var : arrayList) {
                    k92 k92VarMo3351a = m92Var.mo3351a(bl0Var.f1617j);
                    C0447av c0447av = bl0Var.f1617j.f10465a;
                    n00 n00VarM6758f = kf1.m6758f(k92VarMo3351a, Boolean.TRUE.equals(c0447av.f1118g));
                    if (n00VarM6758f != null) {
                        Executor executor = this.f2340c;
                        Executor executor2 = c0447av.f1113b;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        l80 l80Var = bl0Var.f1618k;
                        l80 l80VarM7110a = l80Var.m7110a();
                        try {
                            mb3 mb3Var = bl0Var.f1617j;
                            j00 j00VarMo1994a = n00VarM6758f.mo1994a(mb3Var.f10467c, mb3Var.f10466b, mb3Var.f10465a, bl0Var.f1619l);
                            l80Var.m7111c(l80VarM7110a);
                            el0 el0VarM4229r = bl0Var.m4229r(j00VarMo1994a);
                            if (el0VarM4229r != null) {
                                executor.execute(el0VarM4229r);
                            }
                            arrayList2.add(bl0Var);
                        } catch (Throwable th) {
                            l80Var.m7111c(l80VarM7110a);
                            throw th;
                        }
                    }
                }
                synchronized (this.f2339b) {
                    try {
                        if (m2000g()) {
                            this.f2346i.removeAll(arrayList2);
                            if (this.f2346i.isEmpty()) {
                                this.f2346i = new LinkedHashSet();
                            }
                            if (!m2000g()) {
                                this.f2341d.m3045b(this.f2343f);
                                if (this.f2347j != null && (al0Var = this.f2344g) != null) {
                                    this.f2341d.m3045b(al0Var);
                                    this.f2344g = null;
                                }
                            }
                            this.f2341d.m3044a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }
}
