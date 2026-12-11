package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class an0 extends cn0 implements ra0, Continuation {

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f437w = AtomicReferenceFieldUpdater.newUpdater(an0.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d */
    public final ha0 f438d;

    /* JADX INFO: renamed from: e */
    public final z80 f439e;

    /* JADX INFO: renamed from: f */
    public Object f440f;

    /* JADX INFO: renamed from: v */
    public final Object f441v;

    public an0(ha0 ha0Var, z80 z80Var) {
        super(-1);
        this.f438d = ha0Var;
        this.f439e = z80Var;
        this.f440f = oq4.f12851a;
        this.f441v = AbstractC2606oe.m8070Y(z80Var.getContext());
    }

    @Override // p000.ra0
    public final ra0 getCallerFrame() {
        return this.f439e;
    }

    @Override // kotlin.coroutines.Continuation
    public final fa0 getContext() {
        return this.f439e.getContext();
    }

    @Override // p000.cn0
    /* JADX INFO: renamed from: j */
    public final Object mo420j() {
        Object obj = this.f440f;
        this.f440f = oq4.f12851a;
        return obj;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) throws zm0 {
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(obj);
        Object i40Var = thM12276exceptionOrNullimpl == null ? obj : new i40(thM12276exceptionOrNullimpl, false);
        z80 z80Var = this.f439e;
        fa0 context = z80Var.getContext();
        ha0 ha0Var = this.f438d;
        if (oq4.m8574N(ha0Var, context)) {
            this.f440f = i40Var;
            this.f2360c = 0;
            oq4.m8573M(ha0Var, z80Var.getContext(), this);
            return;
        }
        ht0 ht0VarM1922a = cd4.m1922a();
        if (ht0VarM1922a.f6781b >= 4294967296L) {
            this.f440f = i40Var;
            this.f2360c = 0;
            ht0VarM1922a.m4555S(this);
            return;
        }
        ht0VarM1922a.m4556T(true);
        try {
            fa0 context2 = z80Var.getContext();
            Object objM8083f0 = AbstractC2606oe.m8083f0(context2, this.f441v);
            try {
                z80Var.resumeWith(obj);
                Unit unit = Unit.INSTANCE;
                AbstractC2606oe.m8067V(context2, objM8083f0);
                while (ht0VarM1922a.m4558V()) {
                }
            } catch (Throwable th) {
                AbstractC2606oe.m8067V(context2, objM8083f0);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m2018i(th2);
            } finally {
                ht0VarM1922a.m4554Q(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f438d + ", " + lh0.m7213N(this.f439e) + ']';
    }

    @Override // p000.cn0
    /* JADX INFO: renamed from: f */
    public final Continuation mo419f() {
        return this;
    }
}
