package p000;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vb3 {

    /* JADX INFO: renamed from: a */
    public static final Method f17574a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        methods.getClass();
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                break;
            }
            Method method2 = methods[i];
            if (nz1.m7903b(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                if (nz1.m7903b(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i++;
        }
        f17574a = method;
        int length2 = methods.length;
        for (int i2 = 0; i2 < length2 && !nz1.m7903b(methods[i2].getName(), "getSuppressed"); i2++) {
        }
    }
}
