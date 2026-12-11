package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kb1 extends AbstractC2817t1 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, kb1> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected jo4 unknownFields;

    public kb1() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = jo4.f8592f;
    }

    /* JADX INFO: renamed from: d */
    public static kb1 m6707d(Class cls) {
        kb1 kb1Var = defaultInstanceMap.get(cls);
        if (kb1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                kb1Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                qg1.m9203k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (kb1Var != null) {
            return kb1Var;
        }
        kb1 kb1Var2 = (kb1) ((kb1) uo4.m10406d(cls)).mo3380c(6);
        if (kb1Var2 != null) {
            defaultInstanceMap.put(cls, kb1Var2);
            return kb1Var2;
        }
        a73.m192c();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static Object m6708e(Method method, kb1 kb1Var, Object... objArr) {
        try {
            return method.invoke(kb1Var, objArr);
        } catch (IllegalAccessException e) {
            xh2.m11308n("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            xh2.m11308n("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m6709f(kb1 kb1Var, boolean z) {
        byte bByteValue = ((Byte) kb1Var.mo3380c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        nh3 nh3Var = nh3.f11159c;
        nh3Var.getClass();
        boolean zIsInitialized = nh3Var.m7734a(kb1Var.getClass()).isInitialized(kb1Var);
        if (z) {
            kb1Var.mo3380c(2);
        }
        return zIsInitialized;
    }

    /* JADX INFO: renamed from: j */
    public static void m6710j(Class cls, kb1 kb1Var) {
        kb1Var.m6714h();
        defaultInstanceMap.put(cls, kb1Var);
    }

    @Override // p000.AbstractC2817t1
    /* JADX INFO: renamed from: a */
    public final int mo6711a(wt3 wt3Var) {
        int iMo9546e;
        int iMo9546e2;
        if (m6713g()) {
            if (wt3Var == null) {
                nh3 nh3Var = nh3.f11159c;
                nh3Var.getClass();
                iMo9546e2 = nh3Var.m7734a(getClass()).mo9546e(this);
            } else {
                iMo9546e2 = wt3Var.mo9546e(this);
            }
            if (iMo9546e2 >= 0) {
                return iMo9546e2;
            }
            C0522cg.m1953m(n32.m7629e(iMo9546e2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (wt3Var == null) {
            nh3 nh3Var2 = nh3.f11159c;
            nh3Var2.getClass();
            iMo9546e = nh3Var2.m7734a(getClass()).mo9546e(this);
        } else {
            iMo9546e = wt3Var.mo9546e(this);
        }
        m6716k(iMo9546e);
        return iMo9546e;
    }

    @Override // p000.AbstractC2817t1
    /* JADX INFO: renamed from: b */
    public final void mo6712b(c10 c10Var) {
        nh3 nh3Var = nh3.f11159c;
        nh3Var.getClass();
        wt3 wt3VarM7734a = nh3Var.m7734a(getClass());
        r55 r55Var = c10Var.f1938a;
        if (r55Var == null) {
            r55Var = new r55(c10Var);
        }
        wt3VarM7734a.mo9545d(this, r55Var);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo3380c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        nh3 nh3Var = nh3.f11159c;
        nh3Var.getClass();
        return nh3Var.m7734a(getClass()).mo9542a(this, (kb1) obj);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6713g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m6714h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (m6713g()) {
            nh3 nh3Var = nh3.f11159c;
            nh3Var.getClass();
            return nh3Var.m7734a(getClass()).mo9544c(this);
        }
        if (this.memoizedHashCode == 0) {
            nh3 nh3Var2 = nh3.f11159c;
            nh3Var2.getClass();
            this.memoizedHashCode = nh3Var2.m7734a(getClass()).mo9544c(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final kb1 m6715i() {
        return (kb1) mo3380c(4);
    }

    /* JADX INFO: renamed from: k */
    public final void m6716k(int i) {
        if (i < 0) {
            C0522cg.m1953m(n32.m7629e(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = qk2.f14224a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        qk2.m9290c(this, sb, 0);
        return sb.toString();
    }
}
