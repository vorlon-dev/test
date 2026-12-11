package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class to4 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f16307a;

    public to4(Unsafe unsafe) {
        this.f16307a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m10082a(Class cls) {
        return this.f16307a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m10083b(Class cls) {
        return this.f16307a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo9618c(Object obj, long j);

    /* JADX INFO: renamed from: d */
    public abstract double mo9619d(Object obj, long j);

    /* JADX INFO: renamed from: e */
    public abstract float mo9620e(Object obj, long j);

    /* JADX INFO: renamed from: f */
    public final int m10084f(Object obj, long j) {
        return this.f16307a.getInt(obj, j);
    }

    /* JADX INFO: renamed from: g */
    public final long m10085g(Object obj, long j) {
        return this.f16307a.getLong(obj, j);
    }

    /* JADX INFO: renamed from: h */
    public final Object m10086h(Object obj, long j) {
        return this.f16307a.getObject(obj, j);
    }

    /* JADX INFO: renamed from: i */
    public final long m10087i(Field field) {
        return this.f16307a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo9621j(Object obj, long j, boolean z);

    /* JADX INFO: renamed from: k */
    public abstract void mo9622k(Object obj, long j, byte b);

    /* JADX INFO: renamed from: l */
    public abstract void mo9623l(Object obj, long j, double d);

    /* JADX INFO: renamed from: m */
    public abstract void mo9624m(Object obj, long j, float f);

    /* JADX INFO: renamed from: n */
    public final void m10088n(Object obj, long j, int i) {
        this.f16307a.putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: o */
    public final void m10089o(Object obj, long j, long j2) {
        this.f16307a.putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: p */
    public final void m10090p(Object obj, long j, Object obj2) {
        this.f16307a.putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: q */
    public boolean mo9897q() {
        Unsafe unsafe = this.f16307a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            uo4.m10403a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo9625r();
}
