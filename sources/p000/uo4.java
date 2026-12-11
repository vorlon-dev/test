package p000;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uo4 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f17102a;

    /* JADX INFO: renamed from: b */
    public static final Class f17103b;

    /* JADX INFO: renamed from: c */
    public static final to4 f17104c;

    /* JADX INFO: renamed from: d */
    public static final boolean f17105d;

    /* JADX INFO: renamed from: e */
    public static final boolean f17106e;

    /* JADX INFO: renamed from: f */
    public static final long f17107f;

    /* JADX INFO: renamed from: g */
    public static final boolean f17108g;

    static {
        Unsafe unsafeM10411i = m10411i();
        f17102a = unsafeM10411i;
        f17103b = AbstractC2451l8.f9721a;
        boolean zM10410h = m10410h(Long.TYPE);
        boolean zM10410h2 = m10410h(Integer.TYPE);
        char c = 1;
        int i = 0;
        to4 so4Var = null;
        if (unsafeM10411i != null) {
            if (!AbstractC2451l8.m7108a()) {
                so4Var = new so4(unsafeM10411i);
            } else if (zM10410h) {
                so4Var = new ro4(unsafeM10411i, c == true ? 1 : 0);
            } else if (zM10410h2) {
                so4Var = new ro4(unsafeM10411i, i);
            }
        }
        f17104c = so4Var;
        f17105d = so4Var == null ? false : so4Var.mo9625r();
        f17106e = so4Var == null ? false : so4Var.mo9897q();
        f17107f = m10407e(byte[].class);
        m10407e(boolean[].class);
        m10408f(boolean[].class);
        m10407e(int[].class);
        m10408f(int[].class);
        m10407e(long[].class);
        m10408f(long[].class);
        m10407e(float[].class);
        m10408f(float[].class);
        m10407e(double[].class);
        m10408f(double[].class);
        m10407e(Object[].class);
        m10408f(Object[].class);
        Field fieldM10409g = m10409g();
        if (fieldM10409g != null && so4Var != null) {
            so4Var.m10087i(fieldM10409g);
        }
        f17108g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m10403a(Throwable th) {
        Logger.getLogger(uo4.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10404b(Object obj, long j) {
        return ((byte) ((f17104c.m10084f(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m10405c(Object obj, long j) {
        return ((byte) ((f17104c.m10084f(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static Object m10406d(Class cls) {
        try {
            return f17102a.allocateInstance(cls);
        } catch (InstantiationException e) {
            a34.m140m(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m10407e(Class cls) {
        if (f17106e) {
            return f17104c.m10082a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static void m10408f(Class cls) {
        if (f17106e) {
            f17104c.m10083b(cls);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Field m10409g() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC2451l8.m7108a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m10410h(Class cls) {
        if (!AbstractC2451l8.m7108a()) {
            return false;
        }
        try {
            Class cls2 = f17103b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static Unsafe m10411i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new qo4());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m10412j(byte[] bArr, long j, byte b) {
        f17104c.mo9622k(bArr, f17107f + j, b);
    }

    /* JADX INFO: renamed from: k */
    public static void m10413k(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int iM10084f = f17104c.m10084f(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        m10415m(obj, j2, ((255 & b) << i) | (iM10084f & (~(255 << i))));
    }

    /* JADX INFO: renamed from: l */
    public static void m10414l(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m10415m(obj, j2, ((255 & b) << i) | (f17104c.m10084f(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: m */
    public static void m10415m(Object obj, long j, int i) {
        f17104c.m10088n(obj, j, i);
    }

    /* JADX INFO: renamed from: n */
    public static void m10416n(Object obj, long j, long j2) {
        f17104c.m10089o(obj, j, j2);
    }

    /* JADX INFO: renamed from: o */
    public static void m10417o(Object obj, long j, Object obj2) {
        f17104c.m10090p(obj, j, obj2);
    }
}
