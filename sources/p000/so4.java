package p000;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class so4 extends to4 {
    @Override // p000.to4
    /* JADX INFO: renamed from: c */
    public final boolean mo9618c(Object obj, long j) {
        return this.f16307a.getBoolean(obj, j);
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: d */
    public final double mo9619d(Object obj, long j) {
        return this.f16307a.getDouble(obj, j);
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: e */
    public final float mo9620e(Object obj, long j) {
        return this.f16307a.getFloat(obj, j);
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: j */
    public final void mo9621j(Object obj, long j, boolean z) {
        this.f16307a.putBoolean(obj, j, z);
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: k */
    public final void mo9622k(Object obj, long j, byte b) {
        this.f16307a.putByte(obj, j, b);
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: l */
    public final void mo9623l(Object obj, long j, double d) {
        this.f16307a.putDouble(obj, j, d);
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: m */
    public final void mo9624m(Object obj, long j, float f) {
        this.f16307a.putFloat(obj, j, f);
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: q */
    public final boolean mo9897q() {
        if (!super.mo9897q()) {
            return false;
        }
        try {
            Class<?> cls = this.f16307a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            uo4.m10403a(th);
            return false;
        }
    }

    @Override // p000.to4
    /* JADX INFO: renamed from: r */
    public final boolean mo9625r() {
        Unsafe unsafe = this.f16307a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (uo4.m10409g() != null) {
                    try {
                        Class<?> cls3 = this.f16307a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        uo4.m10403a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                uo4.m10403a(th2);
            }
        }
        return false;
    }
}
