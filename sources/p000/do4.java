package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class do4 extends au3 {

    /* JADX INFO: renamed from: e */
    public final ThreadLocal f3827e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public do4(fa0 fa0Var, Continuation continuation) {
        eo4 eo4Var = eo4.f4500a;
        super(fa0Var.get(eo4Var) == null ? fa0Var.plus(eo4Var) : fa0Var, continuation);
        this.f3827e = new ThreadLocal();
        if (continuation.getContext().get(jg1.f8423b) instanceof ha0) {
            return;
        }
        Object objM8083f0 = AbstractC2606oe.m8083f0(fa0Var, null);
        AbstractC2606oe.m8067V(fa0Var, objM8083f0);
        m3142U(fa0Var, objM8083f0);
    }

    @Override // p000.au3
    /* JADX INFO: renamed from: R */
    public final void mo1238R() {
        m3141T();
    }

    /* JADX INFO: renamed from: S */
    public final boolean m3140S() {
        boolean z = this.threadLocalIsSet && this.f3827e.get() == null;
        this.f3827e.remove();
        return !z;
    }

    /* JADX INFO: renamed from: T */
    public final void m3141T() {
        if (this.threadLocalIsSet) {
            c93 c93Var = (c93) this.f3827e.get();
            if (c93Var != null) {
                AbstractC2606oe.m8067V((fa0) c93Var.f2126a, c93Var.f2127b);
            }
            this.f3827e.remove();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m3142U(fa0 fa0Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f3827e.set(new c93(fa0Var, obj));
    }

    @Override // p000.au3, p000.c22
    /* JADX INFO: renamed from: f */
    public final void mo1240f(Object obj) {
        m3141T();
        Object objM5000s = im4.m5000s(obj);
        Continuation continuation = this.f1101d;
        fa0 context = continuation.getContext();
        Object objM8083f0 = AbstractC2606oe.m8083f0(context, null);
        do4 do4VarM10778s = objM8083f0 != AbstractC2606oe.f11763f ? vx5.m10778s(continuation, context, objM8083f0) : null;
        try {
            continuation.resumeWith(objM5000s);
            Unit unit = Unit.INSTANCE;
        } finally {
            if (do4VarM10778s == null || do4VarM10778s.m3140S()) {
                AbstractC2606oe.m8067V(context, objM8083f0);
            }
        }
    }
}
