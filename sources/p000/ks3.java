package p000;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ks3 extends z80 implements y21 {

    /* JADX INFO: renamed from: a */
    public final y21 f9433a;

    /* JADX INFO: renamed from: b */
    public final fa0 f9434b;

    /* JADX INFO: renamed from: c */
    public final int f9435c;

    /* JADX INFO: renamed from: d */
    public fa0 f9436d;

    /* JADX INFO: renamed from: e */
    public Continuation f9437e;

    public ks3(y21 y21Var, fa0 fa0Var) {
        super(jr0.f8629a, h40.f6339c);
        this.f9433a = y21Var;
        this.f9434b = fa0Var;
        this.f9435c = ((Number) fa0Var.fold(0, new C2996xd(18))).intValue();
    }

    /* JADX INFO: renamed from: b */
    public final Object m6916b(Continuation continuation, Object obj) {
        fa0 context = continuation.getContext();
        g36.m4019e(context);
        fa0 fa0Var = this.f9436d;
        if (fa0Var != context) {
            if (fa0Var instanceof ko0) {
                throw new IllegalStateException(p74.m8760D0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((ko0) fa0Var).f9359b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new s70(this, 2))).intValue() != this.f9435c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f9434b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f9436d = context;
        }
        this.f9437e = continuation;
        da1 da1Var = ms3.f10782a;
        y21 y21Var = this.f9433a;
        y21Var.getClass();
        Object objInvoke = da1Var.invoke(y21Var, obj, this);
        if (!nz1.m7903b(objInvoke, vz1.getCOROUTINE_SUSPENDED())) {
            this.f9437e = null;
        }
        return objInvoke;
    }

    @Override // p000.y21
    public final Object emit(Object obj, Continuation continuation) {
        try {
            Object objM6916b = m6916b(continuation, obj);
            vz1.getCOROUTINE_SUSPENDED();
            return objM6916b == vz1.getCOROUTINE_SUSPENDED() ? objM6916b : Unit.INSTANCE;
        } catch (Throwable th) {
            this.f9436d = new ko0(continuation.getContext(), th);
            throw th;
        }
    }

    @Override // p000.AbstractC2620on, p000.ra0
    public final ra0 getCallerFrame() {
        Continuation continuation = this.f9437e;
        if (continuation instanceof ra0) {
            return (ra0) continuation;
        }
        return null;
    }

    @Override // p000.z80, kotlin.coroutines.Continuation
    public final fa0 getContext() {
        fa0 fa0Var = this.f9436d;
        return fa0Var == null ? jr0.f8629a : fa0Var;
    }

    @Override // p000.AbstractC2620on
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(obj);
        if (thM12276exceptionOrNullimpl != null) {
            this.f9436d = new ko0(getContext(), thM12276exceptionOrNullimpl);
        }
        Continuation continuation = this.f9437e;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return vz1.getCOROUTINE_SUSPENDED();
    }
}
