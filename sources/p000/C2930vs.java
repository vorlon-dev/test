package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;

/* JADX INFO: renamed from: vs */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2930vs implements mt4 {

    /* JADX INFO: renamed from: a */
    public Object f17840a = AbstractC3058ys.f19978p;

    /* JADX INFO: renamed from: b */
    public C2891uv f17841b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2972ws f17842c;

    public C2930vs(C2972ws c2972ws) {
        this.f17842c = c2972ws;
    }

    /* JADX INFO: renamed from: a */
    public final Object m10717a(z80 z80Var) throws Throwable {
        C1405ex c1405ex;
        C1405ex c1405ex2;
        Object obj = this.f17840a;
        boolean z = true;
        if (obj == AbstractC3058ys.f19978p || obj == AbstractC3058ys.f19974l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2972ws.f18522v;
            C2972ws c2972ws = this.f17842c;
            C1405ex c1405ex3 = (C1405ex) atomicReferenceFieldUpdater.get(c2972ws);
            while (!c2972ws.m11076p(C2972ws.f18517b.get(c2972ws), true)) {
                long andIncrement = C2972ws.f18518c.getAndIncrement(c2972ws);
                long j = AbstractC3058ys.f19964b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (c1405ex3.f20778c != j2) {
                    C1405ex c1405exM11071j = c2972ws.m11071j(j2, c1405ex3);
                    if (c1405exM11071j == null) {
                        continue;
                    } else {
                        c1405ex = c1405exM11071j;
                    }
                } else {
                    c1405ex = c1405ex3;
                }
                Object objM11082x = c2972ws.m11082x(c1405ex, i, andIncrement, null);
                po5 po5Var = AbstractC3058ys.f19975m;
                if (objM11082x == po5Var) {
                    C0522cg.m1953m("unreachable");
                    return null;
                }
                po5 po5Var2 = AbstractC3058ys.f19977o;
                if (objM11082x == po5Var2) {
                    if (andIncrement < c2972ws.m11075n()) {
                        c1405ex.m1840b();
                    }
                    c1405ex3 = c1405ex;
                } else {
                    if (objM11082x == AbstractC3058ys.f19976n) {
                        C2891uv c2891uvM4213n = gk5.m4213n(uz1.intercepted(z80Var));
                        try {
                            this.f17841b = c2891uvM4213n;
                            Object objM11082x2 = c2972ws.m11082x(c1405ex, i, andIncrement, this);
                            if (objM11082x2 == po5Var) {
                                mo3440b(c1405ex, i);
                            } else {
                                if (objM11082x2 == po5Var2) {
                                    if (andIncrement < c2972ws.m11075n()) {
                                        c1405ex.m1840b();
                                    }
                                    C1405ex c1405ex4 = (C1405ex) C2972ws.f18522v.get(c2972ws);
                                    while (true) {
                                        if (c2972ws.m11076p(C2972ws.f18517b.get(c2972ws), true)) {
                                            C2891uv c2891uv = this.f17841b;
                                            c2891uv.getClass();
                                            this.f17841b = null;
                                            this.f17840a = AbstractC3058ys.f19974l;
                                            Throwable thM11072k = c2972ws.m11072k();
                                            if (thM11072k == null) {
                                                c2891uv.resumeWith(Result.m12273constructorimpl(Boolean.FALSE));
                                            } else {
                                                c2891uv.resumeWith(Result.m12273constructorimpl(new Result.Failure(thM11072k)));
                                            }
                                        } else {
                                            long andIncrement2 = C2972ws.f18518c.getAndIncrement(c2972ws);
                                            long j3 = AbstractC3058ys.f19964b;
                                            long j4 = andIncrement2 / j3;
                                            int i2 = (int) (andIncrement2 % j3);
                                            if (c1405ex4.f20778c != j4) {
                                                C1405ex c1405exM11071j2 = c2972ws.m11071j(j4, c1405ex4);
                                                if (c1405exM11071j2 != null) {
                                                    c1405ex2 = c1405exM11071j2;
                                                }
                                            } else {
                                                c1405ex2 = c1405ex4;
                                            }
                                            Object objM11082x3 = c2972ws.m11082x(c1405ex2, i2, andIncrement2, this);
                                            C1405ex c1405ex5 = c1405ex2;
                                            if (objM11082x3 == AbstractC3058ys.f19975m) {
                                                mo3440b(c1405ex5, i2);
                                            } else {
                                                if (objM11082x3 != AbstractC3058ys.f19977o) {
                                                    if (objM11082x3 == AbstractC3058ys.f19976n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    c1405ex5.m1840b();
                                                    this.f17840a = objM11082x3;
                                                    this.f17841b = null;
                                                    break;
                                                }
                                                if (andIncrement2 < c2972ws.m11075n()) {
                                                    c1405ex5.m1840b();
                                                }
                                                c1405ex4 = c1405ex5;
                                            }
                                        }
                                    }
                                } else {
                                    c1405ex.m1840b();
                                    this.f17840a = objM11082x2;
                                    this.f17841b = null;
                                }
                                c2891uvM4213n.mo3441c(Boolean.TRUE, null);
                            }
                            Object objM10477q = c2891uvM4213n.m10477q();
                            vz1.getCOROUTINE_SUSPENDED();
                            return objM10477q;
                        } catch (Throwable th) {
                            c2891uvM4213n.m10483y();
                            throw th;
                        }
                    }
                    c1405ex.m1840b();
                    this.f17840a = objM11082x;
                }
            }
            this.f17840a = AbstractC3058ys.f19974l;
            Throwable thM11072k2 = c2972ws.m11072k();
            if (thM11072k2 != null) {
                int i3 = j54.f8192a;
                throw thM11072k2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000.mt4
    /* JADX INFO: renamed from: b */
    public final void mo3440b(zv3 zv3Var, int i) {
        C2891uv c2891uv = this.f17841b;
        if (c2891uv != null) {
            c2891uv.mo3440b(zv3Var, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m10718c() throws Throwable {
        Object obj = this.f17840a;
        po5 po5Var = AbstractC3058ys.f19978p;
        if (obj == po5Var) {
            C0522cg.m1953m("`hasNext()` has not been invoked");
            return null;
        }
        this.f17840a = po5Var;
        if (obj != AbstractC3058ys.f19974l) {
            return obj;
        }
        Throwable thM11073l = this.f17842c.m11073l();
        int i = j54.f8192a;
        throw thM11073l;
    }
}
