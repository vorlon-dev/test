package p000;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: on */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2620on implements Continuation, ra0, Serializable {
    private final Continuation<Object> completion;

    public AbstractC2620on(Continuation continuation) {
        this.completion = continuation;
    }

    public Continuation<Unit> create(Continuation<?> continuation) {
        continuation.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public ra0 getCallerFrame() {
        Continuation<Object> continuation = this.completion;
        if (continuation instanceof ra0) {
            return (ra0) continuation;
        }
        return null;
    }

    public final Continuation<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strM6769c;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        kh0 kh0Var = (kh0) getClass().getAnnotation(kh0.class);
        String str = null;
        if (kh0Var == null || kh0Var.m6773v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? kh0Var.m6771l()[iIntValue] : -1;
        lx4 lx4Var = nz1.f11479b;
        lx4 lx4Var2 = nz1.f11480c;
        if (lx4Var2 == null) {
            try {
                lx4 lx4Var3 = new lx4(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), 19);
                nz1.f11480c = lx4Var3;
                lx4Var2 = lx4Var3;
            } catch (Exception unused2) {
                nz1.f11480c = lx4Var;
                lx4Var2 = lx4Var;
            }
        }
        if (lx4Var2 != lx4Var && (method = (Method) lx4Var2.f10255b) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) lx4Var2.f10256c) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) lx4Var2.f10257d;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strM6769c = kh0Var.m6769c();
        } else {
            strM6769c = str + '/' + kh0Var.m6769c();
        }
        return new StackTraceElement(strM6769c, kh0Var.m6772m(), kh0Var.m6770f(), i);
    }

    public abstract Object invokeSuspend(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        ?? r2 = this;
        while (true) {
            AbstractC2620on abstractC2620on = (AbstractC2620on) r2;
            Continuation<Object> continuation = abstractC2620on.completion;
            continuation.getClass();
            try {
                Object objInvokeSuspend = abstractC2620on.invokeSuspend(obj);
                if (objInvokeSuspend == vz1.getCOROUTINE_SUSPENDED()) {
                    return;
                } else {
                    obj = Result.m12273constructorimpl(objInvokeSuspend);
                }
            } catch (Throwable th) {
                obj = ba0.m1370i(th);
            }
            abstractC2620on.releaseIntercepted();
            if (!(continuation instanceof AbstractC2620on)) {
                continuation.resumeWith(obj);
                return;
            }
            r2 = continuation;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        continuation.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
