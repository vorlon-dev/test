package com.google.firebase.firestore.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p000.qg1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ApiUtil {
    public static Object invoke(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            qg1.m9205m(e);
            return null;
        } catch (InvocationTargetException e2) {
            qg1.m9205m(e2);
            return null;
        }
    }

    public static AssertionError newAssertionError(String str, Throwable th) {
        AssertionError assertionError = new AssertionError(str);
        assertionError.initCause(th);
        return assertionError;
    }

    public static <T> T newInstance(Constructor<T> constructor) {
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            qg1.m9205m(e);
            return null;
        } catch (InstantiationException e2) {
            qg1.m9205m(e2);
            return null;
        } catch (InvocationTargetException e3) {
            qg1.m9205m(e3);
            return null;
        }
    }
}
