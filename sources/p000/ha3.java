package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ha3 {

    /* JADX INFO: renamed from: a */
    public static final ds1 f6472a;

    static {
        Object obj;
        Class<?> cls;
        ds1 ds1Var;
        try {
            cls = Class.forName("io.perfmark.impl.SecretPerfMarkImpl$PerfMarkImpl");
            obj = null;
        } catch (Throwable th) {
            obj = th;
            cls = null;
        }
        if (cls != null) {
            try {
                ds1Var = (ds1) cls.asSubclass(ds1.class).getConstructor(jc4.class).newInstance(ds1.f3883a);
            } catch (Throwable th2) {
                obj = th2;
                ds1Var = null;
            }
        } else {
            ds1Var = null;
        }
        if (ds1Var != null) {
            f6472a = ds1Var;
        } else {
            f6472a = new ds1();
        }
        if (obj != null) {
            try {
                if (Boolean.getBoolean("io.perfmark.PerfMark.debug")) {
                    Class<?> cls2 = Class.forName("java.util.logging.Logger");
                    Object objInvoke = cls2.getMethod("getLogger", String.class).invoke(null, ha3.class.getName());
                    Class<?> cls3 = Class.forName("java.util.logging.Level");
                    cls2.getMethod("log", cls3, String.class, Throwable.class).invoke(objInvoke, cls3.getField("FINE").get(null), "Error during PerfMark.<clinit>", obj);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4458a() {
        f6472a.getClass();
    }

    /* JADX INFO: renamed from: b */
    public static void m4459b() {
        f6472a.getClass();
    }

    /* JADX INFO: renamed from: c */
    public static void m4460c() {
        f6472a.getClass();
    }
}
