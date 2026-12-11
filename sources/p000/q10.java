package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q10 extends AbstractC2403k7 {

    /* JADX INFO: renamed from: D */
    public static final f62 f13799D = new f62(q10.class);

    /* JADX INFO: renamed from: A */
    public br1 f13800A;

    /* JADX INFO: renamed from: B */
    public final boolean f13801B;

    /* JADX INFO: renamed from: C */
    public p10 f13802C;

    public q10(br1 br1Var, boolean z) {
        int size = br1Var.size();
        this.f8985w = null;
        this.f8986x = size;
        this.f13800A = br1Var;
        this.f13801B = z;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: c */
    public final void mo6375c() {
        br1 br1Var = this.f13800A;
        this.f13800A = null;
        this.f13802C = null;
        if ((this.f16647a instanceof C3022y) && (br1Var != null)) {
            boolean zM10227p = m10227p();
            mo4 it = br1Var.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zM10227p);
            }
        }
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: i */
    public final void mo9020i() {
        p10 p10Var = this.f13802C;
        if (p10Var != null) {
            p10Var.m7600c();
        }
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: j */
    public final String mo6376j() {
        br1 br1Var = this.f13800A;
        if (br1Var == null) {
            return super.mo6376j();
        }
        return "futures=" + br1Var;
    }

    /* JADX INFO: renamed from: q */
    public final void m9021q(br1 br1Var) {
        int iMo4827g = AbstractC2403k7.f8983y.mo4827g(this);
        jd1.m6401A(iMo4827g >= 0, "Less than 0 remaining futures");
        if (iMo4827g == 0) {
            if (br1Var != null) {
                mo4 it = br1Var.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        boolean z = false;
                        while (true) {
                            try {
                                future.get();
                                break;
                            } catch (InterruptedException unused) {
                                z = true;
                            } catch (Throwable th) {
                                if (z) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (z) {
                            try {
                                Thread.currentThread().interrupt();
                            } catch (ExecutionException e) {
                                m9022r(e.getCause());
                            } catch (Throwable th2) {
                                m9022r(th2);
                            }
                        }
                    }
                }
            }
            this.f8985w = null;
            p10 p10Var = this.f13802C;
            if (p10Var != null) {
                try {
                    p10Var.f13055c.execute(p10Var);
                } catch (RejectedExecutionException e2) {
                    p10Var.f13056d.m10224m(e2);
                }
            }
            this.f13800A = null;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m9022r(Throwable th) {
        th.getClass();
        if (this.f13801B && !m10224m(th)) {
            Set set = this.f8985w;
            if (set == null) {
                Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                setNewSetFromMap.getClass();
                if (!(this.f16647a instanceof C3022y)) {
                    Throwable thM10226o = m10226o();
                    Objects.requireNonNull(thM10226o);
                    while (thM10226o != null && setNewSetFromMap.add(thM10226o)) {
                        thM10226o = thM10226o.getCause();
                    }
                }
                AbstractC2403k7.f8983y.mo4826e(this, setNewSetFromMap);
                set = this.f8985w;
                Objects.requireNonNull(set);
            }
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    f13799D.m3558a().log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
                    return;
                } else if (!set.add(cause)) {
                    break;
                } else {
                    cause = cause.getCause();
                }
            }
        }
        if (th instanceof Error) {
            f13799D.m3558a().log(Level.SEVERE, "Input Future failed with Error", th);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m9023s() {
        Objects.requireNonNull(this.f13800A);
        if (this.f13800A.isEmpty()) {
            p10 p10Var = this.f13802C;
            if (p10Var != null) {
                try {
                    p10Var.f13055c.execute(p10Var);
                    return;
                } catch (RejectedExecutionException e) {
                    p10Var.f13056d.m10224m(e);
                    return;
                }
            }
            return;
        }
        boolean z = this.f13801B;
        vm0 vm0Var = vm0.f17763a;
        if (!z) {
            RunnableC2780s6 runnableC2780s6 = new RunnableC2780s6(4, this, (Object) null);
            mo4 it = this.f13800A.iterator();
            while (it.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) it.next();
                if (listenableFuture.isDone()) {
                    m9021q(null);
                } else {
                    listenableFuture.mo2193a(runnableC2780s6, vm0Var);
                }
            }
            return;
        }
        mo4 it2 = this.f13800A.iterator();
        int i = 0;
        while (it2.hasNext()) {
            ListenableFuture listenableFuture2 = (ListenableFuture) it2.next();
            int i2 = i + 1;
            if (listenableFuture2.isDone()) {
                m9024t(listenableFuture2);
            } else {
                listenableFuture2.mo2193a(new RunnableC2780s6(this, i, listenableFuture2), vm0Var);
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m9024t(ListenableFuture listenableFuture) {
        try {
            boolean z = false;
            if (listenableFuture.isCancelled()) {
                this.f13800A = null;
                cancel(false);
            } else {
                while (true) {
                    try {
                        try {
                            listenableFuture.get();
                            break;
                        } catch (InterruptedException unused) {
                            z = true;
                        } catch (Throwable th) {
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    } catch (ExecutionException e) {
                        m9022r(e.getCause());
                    } catch (Throwable th2) {
                        m9022r(th2);
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
            m9021q(null);
        } catch (Throwable th3) {
            m9021q(null);
            throw th3;
        }
    }
}
