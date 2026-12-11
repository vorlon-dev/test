package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hm3 implements me2 {

    /* JADX INFO: renamed from: b */
    public static final Logger f6705b = Logger.getLogger(hm3.class.getName());

    /* JADX INFO: renamed from: c */
    public static final Constructor f6706c;

    /* JADX INFO: renamed from: d */
    public static final Method f6707d;

    /* JADX INFO: renamed from: e */
    public static final RuntimeException f6708e;

    /* JADX INFO: renamed from: f */
    public static final Object[] f6709f;

    /* JADX INFO: renamed from: a */
    public final Object f6710a;

    static {
        Method method;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
            try {
                cls.getMethod("sum", null);
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = constructors[i];
                    if (constructor.getParameterTypes().length == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                th = null;
            } catch (Throwable th) {
                th = th;
                f6705b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                constructor = null;
            }
        } catch (Throwable th2) {
            th = th2;
            method = null;
        }
        if (th != null || constructor == null) {
            f6706c = null;
            f6707d = null;
            f6708e = new RuntimeException(th);
        } else {
            f6706c = constructor;
            f6707d = method;
            f6708e = null;
        }
        f6709f = new Object[]{1L};
    }

    public hm3() {
        RuntimeException runtimeException = f6708e;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.f6710a = f6706c.newInstance(null);
        } catch (IllegalAccessException e) {
            qg1.m9205m(e);
            throw null;
        } catch (InstantiationException e2) {
            qg1.m9205m(e2);
            throw null;
        } catch (InvocationTargetException e3) {
            qg1.m9205m(e3);
            throw null;
        }
    }

    @Override // p000.me2
    /* JADX INFO: renamed from: b */
    public final void mo4527b() {
        try {
            f6707d.invoke(this.f6710a, f6709f);
        } catch (IllegalAccessException e) {
            qg1.m9205m(e);
        } catch (InvocationTargetException e2) {
            qg1.m9205m(e2);
        }
    }
}
