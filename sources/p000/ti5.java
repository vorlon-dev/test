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
public abstract class ti5 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f16131a;

    /* JADX INFO: renamed from: b */
    public static final Class f16132b;

    /* JADX INFO: renamed from: c */
    public static final si5 f16133c;

    /* JADX INFO: renamed from: d */
    public static final boolean f16134d;

    /* JADX INFO: renamed from: e */
    public static final boolean f16135e;

    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    static {
        ri5 ri5Var;
        Unsafe unsafe;
        boolean z;
        si5 si5Var;
        Unsafe unsafe2;
        Unsafe unsafeM10052f = m10052f();
        f16131a = unsafeM10052f;
        f16132b = tg5.f16107a;
        Class cls = Long.TYPE;
        boolean zM10057k = m10057k(cls);
        Class cls2 = Integer.TYPE;
        boolean zM10057k2 = m10057k(cls2);
        if (unsafeM10052f == null) {
            ri5Var = null;
        } else if (zM10057k) {
            ri5Var = new ri5(unsafeM10052f, 1);
        } else if (zM10057k2) {
            ri5Var = new ri5(unsafeM10052f, 0);
        } else {
            ri5Var = null;
        }
        f16133c = ri5Var;
        if (ri5Var != null && (unsafe2 = ri5Var.f15475a) != null) {
            try {
                Class<?> cls3 = unsafe2.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                m10055i();
            } catch (Throwable th) {
                Logger.getLogger(ti5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th)));
            }
        }
        si5 si5Var2 = f16133c;
        if (si5Var2 == null || (unsafe = si5Var2.f15475a) == null) {
            z = false;
        } else {
            try {
                Class<?> cls4 = unsafe.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z = true;
            } catch (Throwable th2) {
                Logger.getLogger(ti5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th2)));
                z = false;
            }
        }
        f16134d = z;
        m10053g(byte[].class);
        m10053g(boolean[].class);
        m10056j(boolean[].class);
        m10053g(int[].class);
        m10056j(int[].class);
        m10053g(long[].class);
        m10056j(long[].class);
        m10053g(float[].class);
        m10056j(float[].class);
        m10053g(double[].class);
        m10056j(double[].class);
        m10053g(Object[].class);
        m10056j(Object[].class);
        Field fieldM10055i = m10055i();
        if (fieldM10055i != null && (si5Var = f16133c) != null) {
            si5Var.f15475a.objectFieldOffset(fieldM10055i);
        }
        f16135e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static Object m10047a(Class cls) {
        try {
            return f16131a.allocateInstance(cls);
        } catch (InstantiationException e) {
            a34.m140m(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m10048b(Object obj, long j, int i) {
        f16133c.m9846d(obj, j, i);
    }

    /* JADX INFO: renamed from: c */
    public static void m10049c(Object obj, long j, long j2) {
        f16133c.m9847e(obj, j, j2);
    }

    /* JADX INFO: renamed from: d */
    public static void m10050d(Object obj, long j, Object obj2) {
        f16133c.f15475a.putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: e */
    public static void m10051e(Object obj, long j, boolean z) {
        byte b = z ? (byte) 1 : (byte) 0;
        long j2 = (-4) & j;
        int iM9848i = f16133c.m9848i(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        m10048b(obj, j2, ((255 & b) << i) | (iM9848i & (~(255 << i))));
    }

    /* JADX INFO: renamed from: f */
    public static Unsafe m10052f() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new ui5());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(ti5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m10053g(Class cls) {
        if (f16134d) {
            f16133c.f15475a.arrayBaseOffset(cls);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m10054h(Object obj, long j, boolean z) {
        byte b = z ? (byte) 1 : (byte) 0;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m10048b(obj, j2, ((255 & b) << i) | (f16133c.m9848i(j2, obj) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: i */
    public static Field m10055i() {
        Field declaredField;
        Field declaredField2;
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            declaredField = null;
        }
        if (declaredField != null) {
            return declaredField;
        }
        try {
            declaredField2 = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField2 = null;
        }
        if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
            return null;
        }
        return declaredField2;
    }

    /* JADX INFO: renamed from: j */
    public static void m10056j(Class cls) {
        if (f16134d) {
            f16133c.f15475a.arrayIndexScale(cls);
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m10057k(Class cls) {
        try {
            Class cls2 = f16132b;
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

    /* JADX INFO: renamed from: l */
    public static Object m10058l(long j, Object obj) {
        return f16133c.f15475a.getObject(obj, j);
    }
}
