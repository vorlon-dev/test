package p000;

import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: v */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2897v extends c22 implements Continuation, qa0 {

    /* JADX INFO: renamed from: c */
    public final fa0 f17379c;

    public AbstractC2897v(fa0 fa0Var, boolean z, boolean z2) {
        super(z2);
        if (z) {
            m1799w((f12) fa0Var.get(xp0.f19105d));
        }
        this.f17379c = fa0Var.plus(this);
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: F */
    public final void mo1776F(Object obj) {
        if (!(obj instanceof i40)) {
            mo8130P(obj);
        } else {
            i40 i40Var = (i40) obj;
            mo8129O(i40Var.f6952a, i40.f6951b.get(i40Var) == 1);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m10544Q(sa0 sa0Var, AbstractC2897v abstractC2897v, ba1 ba1Var) {
        Object objInvoke;
        int iOrdinal = sa0Var.ordinal();
        if (iOrdinal == 0) {
            rl5.m9601y(ba1Var, abstractC2897v, this);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                ba1Var.getClass();
                uz1.intercepted(uz1.createCoroutineUnintercepted(ba1Var, abstractC2897v, this)).resumeWith(Result.m12273constructorimpl(Unit.INSTANCE));
                return;
            }
            if (iOrdinal != 3) {
                C0522cg.m1945e();
                return;
            }
            try {
                fa0 fa0Var = this.f17379c;
                Object objM8083f0 = AbstractC2606oe.m8083f0(fa0Var, null);
                try {
                    if (ba1Var instanceof AbstractC2620on) {
                        im4.m4988g(2, ba1Var);
                        objInvoke = ba1Var.invoke(abstractC2897v, this);
                    } else {
                        objInvoke = uz1.wrapWithContinuationImpl(ba1Var, abstractC2897v, this);
                    }
                    AbstractC2606oe.m8067V(fa0Var, objM8083f0);
                    if (objInvoke != vz1.getCOROUTINE_SUSPENDED()) {
                        resumeWith(Result.m12273constructorimpl(objInvoke));
                    }
                } catch (Throwable th) {
                    AbstractC2606oe.m8067V(fa0Var, objM8083f0);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof zm0) {
                    th = ((zm0) th).f20621a;
                }
                resumeWith(Result.m12273constructorimpl(AbstractC2425a.m6889a(th)));
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final fa0 getContext() {
        return this.f17379c;
    }

    @Override // p000.qa0
    public final fa0 getCoroutineContext() {
        return this.f17379c;
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: k */
    public final String mo1787k() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(obj);
        if (thM12276exceptionOrNullimpl != null) {
            obj = new i40(thM12276exceptionOrNullimpl, false);
        }
        Object objM1773A = m1773A(obj);
        if (objM1773A == AbstractC3062yw.f20058h) {
            return;
        }
        mo1240f(objM1773A);
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: v */
    public final void mo1798v(j40 j40Var) {
        pd6.m8885y(this.f17379c, j40Var);
    }

    /* JADX INFO: renamed from: P */
    public void mo8130P(Object obj) {
    }

    /* JADX INFO: renamed from: O */
    public void mo8129O(Throwable th, boolean z) {
    }
}
