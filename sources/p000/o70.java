package p000;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o70 implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public final C1337dz f11642a;

    /* JADX INFO: renamed from: b */
    public final jv0 f11643b;

    public o70(C1337dz c1337dz, jv0 jv0Var) {
        this.f11642a = c1337dz;
        this.f11643b = jv0Var;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        obj.getClass();
        method.getClass();
        boolean zM7903b = nz1.m7903b(method.getName(), "accept");
        jv0 jv0Var = this.f11643b;
        if (zM7903b && objArr != null && objArr.length == 1) {
            Object obj2 = objArr[0];
            C1337dz c1337dz = this.f11642a;
            if (c1337dz.m3240g(obj2)) {
                obj2.getClass();
                jv0Var.invoke(obj2);
                return Unit.INSTANCE;
            }
            throw new ClassCastException("Value cannot be cast to " + c1337dz.m3238e());
        }
        if (nz1.m7903b(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
            return Boolean.valueOf(obj == objArr[0]);
        }
        if (nz1.m7903b(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            return Integer.valueOf(jv0Var.hashCode());
        }
        if (nz1.m7903b(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
            return jv0Var.toString();
        }
        throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
    }
}
