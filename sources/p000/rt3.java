package p000;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rt3 {

    /* JADX INFO: renamed from: a */
    public static final List f15006a = i10.m4763p0(Application.class, dt3.class);

    /* JADX INFO: renamed from: b */
    public static final List f15007b = jd1.m6413S(dt3.class);

    /* JADX INFO: renamed from: a */
    public static final Constructor m9653a(Class cls, List list) {
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listM8077c0 = AbstractC2606oe.m8077c0(parameterTypes);
            if (list.equals(listM8077c0)) {
                return constructor;
            }
            if (list.size() == listM8077c0.size() && listM8077c0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final hs4 m9654b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (hs4) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            qg1.m9202j("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            xh2.m11308n("An exception happened in constructor of " + cls, e3.getCause());
            return null;
        }
    }
}
