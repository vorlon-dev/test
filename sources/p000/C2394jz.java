package p000;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: jz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2394jz {

    /* JADX INFO: renamed from: c */
    public static final C2394jz f8804c = new C2394jz();

    /* JADX INFO: renamed from: a */
    public final HashMap f8805a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f8806b = new HashMap();

    /* JADX INFO: renamed from: b */
    public static void m6645b(HashMap map, C2138iz c2138iz, u62 u62Var, Class cls) {
        u62 u62Var2 = (u62) map.get(c2138iz);
        if (u62Var2 == null || u62Var == u62Var2) {
            if (u62Var2 == null) {
                map.put(c2138iz, u62Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c2138iz.f7640b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + u62Var2 + ", new value " + u62Var);
    }

    /* JADX INFO: renamed from: a */
    public final C1550hz m6646a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f8805a;
        if (superclass != null) {
            C1550hz c1550hzM6646a = (C1550hz) map2.get(superclass);
            if (c1550hzM6646a == null) {
                c1550hzM6646a = m6646a(superclass, null);
            }
            map.putAll(c1550hzM6646a.f6863b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C1550hz c1550hzM6646a2 = (C1550hz) map2.get(cls2);
            if (c1550hzM6646a2 == null) {
                c1550hzM6646a2 = m6646a(cls2, null);
            }
            for (Map.Entry entry : c1550hzM6646a2.f6863b.entrySet()) {
                m6645b(map, (C2138iz) entry.getKey(), (u62) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            g33 g33Var = (g33) method.getAnnotation(g33.class);
            if (g33Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!f72.class.isAssignableFrom(parameterTypes[0])) {
                        C0522cg.m1952l("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                u62 u62VarValue = g33Var.value();
                if (parameterTypes.length > 1) {
                    if (!u62.class.isAssignableFrom(parameterTypes[1])) {
                        C0522cg.m1952l("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (u62VarValue != u62.ON_ANY) {
                        C0522cg.m1952l("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    C0522cg.m1952l("cannot have more than 2 params");
                    return null;
                }
                m6645b(map, new C2138iz(i, method), u62VarValue, cls);
                z = true;
            }
        }
        C1550hz c1550hz = new C1550hz(map);
        map2.put(cls, c1550hz);
        this.f8806b.put(cls, Boolean.valueOf(z));
        return c1550hz;
    }
}
