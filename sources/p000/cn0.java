package p000;

import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class cn0 extends mc4 {

    /* JADX INFO: renamed from: c */
    public int f2360c;

    public cn0(int i) {
        super(0L, false);
        this.f2360c = i;
    }

    /* JADX INFO: renamed from: f */
    public abstract Continuation mo419f();

    /* JADX INFO: renamed from: g */
    public Throwable mo2016g(Object obj) {
        i40 i40Var = obj instanceof i40 ? (i40) obj : null;
        if (i40Var != null) {
            return i40Var.f6952a;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m2018i(Throwable th) {
        pd6.m8885y(mo419f().getContext(), new ua0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo420j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation continuationMo419f = mo419f();
            continuationMo419f.getClass();
            an0 an0Var = (an0) continuationMo419f;
            z80 z80Var = an0Var.f439e;
            Object obj = an0Var.f441v;
            fa0 context = z80Var.getContext();
            Object objM8083f0 = AbstractC2606oe.m8083f0(context, obj);
            f12 f12Var = null;
            do4 do4VarM10778s = objM8083f0 != AbstractC2606oe.f11763f ? vx5.m10778s(z80Var, context, objM8083f0) : null;
            try {
                fa0 context2 = z80Var.getContext();
                Object objMo420j = mo420j();
                Throwable thMo2016g = mo2016g(objMo420j);
                if (thMo2016g == null) {
                    int i = this.f2360c;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        f12Var = (f12) context2.get(xp0.f19105d);
                    }
                }
                if (f12Var != null && !f12Var.isActive()) {
                    CancellationException cancellationException = f12Var.getCancellationException();
                    mo2015e(cancellationException);
                    z80Var.resumeWith(Result.m12273constructorimpl(AbstractC2425a.m6889a(cancellationException)));
                } else if (thMo2016g != null) {
                    z80Var.resumeWith(Result.m12273constructorimpl(new Result.Failure(thMo2016g)));
                } else {
                    z80Var.resumeWith(Result.m12273constructorimpl(mo2017h(objMo420j)));
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                if (do4VarM10778s == null || do4VarM10778s.m3140S()) {
                    AbstractC2606oe.m8067V(context, objM8083f0);
                }
            }
        } catch (zm0 e) {
            pd6.m8885y(mo419f().getContext(), e.f20621a);
        } catch (Throwable th) {
            m2018i(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo2015e(CancellationException cancellationException) {
    }

    /* JADX INFO: renamed from: h */
    public Object mo2017h(Object obj) {
        return obj;
    }
}
