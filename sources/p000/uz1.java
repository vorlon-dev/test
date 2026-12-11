package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uz1 {
    /* JADX INFO: renamed from: a */
    public static final AbstractC2620on m10541a(Continuation continuation) {
        fa0 context = continuation.getContext();
        return context == jr0.f8629a ? new sz1(continuation) : new tz1(context, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Continuation<Unit> createCoroutineUnintercepted(n91 n91Var, Continuation<? super T> continuation) {
        n91Var.getClass();
        continuation.getClass();
        if (n91Var instanceof AbstractC2620on) {
            return ((AbstractC2620on) n91Var).create(continuation);
        }
        fa0 context = continuation.getContext();
        return context == jr0.f8629a ? new oz1(n91Var, continuation) : new pz1(continuation, context, n91Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Continuation<T> intercepted(Continuation<? super T> continuation) {
        Continuation<T> continuation2;
        continuation.getClass();
        z80 z80Var = continuation instanceof z80 ? (z80) continuation : null;
        return (z80Var == null || (continuation2 = (Continuation<T>) z80Var.intercepted()) == null) ? continuation : continuation2;
    }

    public static final <T> Object wrapWithContinuationImpl(n91 n91Var, Continuation<? super T> continuation) {
        n91Var.getClass();
        continuation.getClass();
        AbstractC2620on abstractC2620onM10541a = m10541a(continuation);
        im4.m4988g(1, n91Var);
        return n91Var.invoke(abstractC2620onM10541a);
    }

    public static <R, T> Object wrapWithContinuationImpl(ba1 ba1Var, R r, Continuation<? super T> continuation) {
        ba1Var.getClass();
        continuation.getClass();
        AbstractC2620on abstractC2620onM10541a = m10541a(continuation);
        im4.m4988g(2, ba1Var);
        return ba1Var.invoke(r, abstractC2620onM10541a);
    }

    public static <R, P, T> Object wrapWithContinuationImpl(da1 da1Var, R r, P p, Continuation<? super T> continuation) {
        da1Var.getClass();
        continuation.getClass();
        AbstractC2620on abstractC2620onM10541a = m10541a(continuation);
        im4.m4988g(3, da1Var);
        return da1Var.invoke(r, p, abstractC2620onM10541a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <R, T> Continuation<Unit> createCoroutineUnintercepted(ba1 ba1Var, R r, Continuation<? super T> continuation) {
        ba1Var.getClass();
        continuation.getClass();
        if (ba1Var instanceof AbstractC2620on) {
            return ((AbstractC2620on) ba1Var).create(r, continuation);
        }
        fa0 context = continuation.getContext();
        if (context == jr0.f8629a) {
            return new qz1(ba1Var, r, continuation);
        }
        return new rz1(continuation, context, ba1Var, r);
    }
}
