package p000;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mc5 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f10492a;

    /* JADX INFO: renamed from: b */
    public static final Class f10493b;

    /* JADX INFO: renamed from: c */
    public static final xj0 f10494c;

    /* JADX INFO: renamed from: d */
    public static final boolean f10495d;

    /* JADX INFO: renamed from: e */
    public static final long f10496e;

    /* JADX INFO: renamed from: f */
    public static final boolean f10497f;

    static {
        boolean z;
        xj0 xj0Var;
        Unsafe unsafeM7462l = m7462l();
        f10492a = unsafeM7462l;
        int i = q85.f13994a;
        f10493b = Memory.class;
        Class cls = Long.TYPE;
        boolean zM7463m = m7463m(cls);
        Class cls2 = Integer.TYPE;
        boolean zM7463m2 = m7463m(cls2);
        xj0 kc5Var = null;
        if (unsafeM7462l != null) {
            if (zM7463m) {
                kc5Var = new lc5(unsafeM7462l);
            } else if (zM7463m2) {
                kc5Var = new kc5(unsafeM7462l);
            }
        }
        f10494c = kc5Var;
        if (kc5Var != null) {
            try {
                Class<?> cls3 = ((Unsafe) kc5Var.f19021a).getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                m7451a();
            } catch (Throwable th) {
                Logger.getLogger(mc5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        xj0 xj0Var2 = f10494c;
        if (xj0Var2 == null) {
            z = false;
        } else {
            try {
                Class<?> cls4 = ((Unsafe) xj0Var2.f19021a).getClass();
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
                Logger.getLogger(mc5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                z = false;
            }
        }
        f10495d = z;
        f10496e = m7466p(byte[].class);
        m7466p(boolean[].class);
        m7467q(boolean[].class);
        m7466p(int[].class);
        m7467q(int[].class);
        m7466p(long[].class);
        m7467q(long[].class);
        m7466p(float[].class);
        m7467q(float[].class);
        m7466p(double[].class);
        m7467q(double[].class);
        m7466p(Object[].class);
        m7467q(Object[].class);
        Field fieldM7451a = m7451a();
        if (fieldM7451a != null && (xj0Var = f10494c) != null) {
            ((Unsafe) xj0Var.f19021a).objectFieldOffset(fieldM7451a);
        }
        f10497f = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static Field m7451a() {
        Field declaredField;
        Field declaredField2;
        int i = q85.f13994a;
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

    /* JADX INFO: renamed from: b */
    public static void m7452b(Object obj, long j, byte b) {
        Unsafe unsafe = (Unsafe) f10494c.f19021a;
        long j2 = (-4) & j;
        int i = unsafe.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i2) | (i & (~(255 << i2))));
    }

    /* JADX INFO: renamed from: c */
    public static void m7453c(Object obj, long j, byte b) {
        Unsafe unsafe = (Unsafe) f10494c.f19021a;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i) | (unsafe.getInt(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: d */
    public static Object m7454d(Class cls) {
        try {
            return f10492a.allocateInstance(cls);
        } catch (InstantiationException e) {
            a34.m140m(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m7455e(Object obj, long j) {
        return ((Unsafe) f10494c.f19021a).getInt(obj, j);
    }

    /* JADX INFO: renamed from: f */
    public static void m7456f(Object obj, long j, int i) {
        ((Unsafe) f10494c.f19021a).putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: g */
    public static long m7457g(long j, Object obj) {
        return ((Unsafe) f10494c.f19021a).getLong(obj, j);
    }

    /* JADX INFO: renamed from: h */
    public static void m7458h(Object obj, long j, long j2) {
        ((Unsafe) f10494c.f19021a).putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: i */
    public static Object m7459i(long j, Object obj) {
        return ((Unsafe) f10494c.f19021a).getObject(obj, j);
    }

    /* JADX INFO: renamed from: j */
    public static void m7460j(Object obj, long j, Object obj2) {
        ((Unsafe) f10494c.f19021a).putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: k */
    public static void m7461k(byte[] bArr, long j, byte b) {
        f10494c.mo6731t(bArr, f10496e + j, b);
    }

    /* JADX INFO: renamed from: l */
    public static Unsafe m7462l() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new jc5());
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
            Logger.getLogger(mc5.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m7463m(Class cls) {
        int i = q85.f13994a;
        try {
            Class cls2 = f10493b;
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

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ boolean m7464n(Object obj, long j) {
        return ((byte) ((((Unsafe) f10494c.f19021a).getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ boolean m7465o(Object obj, long j) {
        return ((byte) ((((Unsafe) f10494c.f19021a).getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: p */
    public static int m7466p(Class cls) {
        if (f10495d) {
            return ((Unsafe) f10494c.f19021a).arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public static void m7467q(Class cls) {
        if (f10495d) {
            ((Unsafe) f10494c.f19021a).arrayIndexScale(cls);
        }
    }
}
