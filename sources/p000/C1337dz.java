package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: dz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1337dz implements d42, InterfaceC0451az, h52 {
    public static final C1291cz Companion = new C1291cz();

    /* JADX INFO: renamed from: b */
    public static final Map f3980b;

    /* JADX INFO: renamed from: a */
    public final Class f3981a;

    static {
        List listM4763p0 = i10.m4763p0(l91.class, n91.class, ba1.class, da1.class, ea1.class, fa1.class, ga1.class, ha1.class, ia1.class, ja1.class, m91.class, o91.class, p91.class, q91.class, r91.class, s91.class, t91.class, u91.class, v91.class, w91.class, y91.class, z91.class, aa1.class);
        ArrayList arrayList = new ArrayList(j10.m6215t0(listM4763p0, 10));
        int i = 0;
        for (Object obj : listM4763p0) {
            int i2 = i + 1;
            if (i < 0) {
                i10.m4766s0();
                throw null;
            }
            arrayList.add(new c93((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        f3980b = jh2.m6513S(arrayList);
    }

    public C1337dz(Class cls) {
        cls.getClass();
        this.f3981a = cls;
    }

    @Override // p000.InterfaceC0451az
    /* JADX INFO: renamed from: c */
    public final Class mo1298c() {
        return this.f3981a;
    }

    /* JADX INFO: renamed from: e */
    public final String m3238e() {
        String strM2833a;
        Companion.getClass();
        Class cls = this.f3981a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strM2833a2 = C1291cz.m2833a(cls.getName());
            return strM2833a2 == null ? cls.getCanonicalName() : strM2833a2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strM2833a = C1291cz.m2833a(componentType.getName())) != null) {
            strConcat = strM2833a.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1337dz) && lh0.m7203B(this).equals(lh0.m7203B((d42) obj));
    }

    /* JADX INFO: renamed from: f */
    public final String m3239f() {
        String strM2834b;
        Companion.getClass();
        Class cls = this.f3981a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strM2834b2 = C1291cz.m2834b(cls.getName());
                return strM2834b2 == null ? cls.getSimpleName() : strM2834b2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strM2834b = C1291cz.m2834b(componentType.getName())) != null) {
                strConcat = strM2834b.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return o74.m7968A1(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int iM7983d1 = o74.m7983d1(simpleName, '$', 0, 6);
            return iM7983d1 == -1 ? simpleName : simpleName.substring(iM7983d1 + 1, simpleName.length());
        }
        return o74.m7968A1(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    @Override // p000.h52
    public final GenericDeclaration findJavaDeclaration() {
        return this.f3981a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3240g(Object obj) {
        Companion.getClass();
        Class clsM7203B = this.f3981a;
        clsM7203B.getClass();
        Map map = f3980b;
        map.getClass();
        Integer num = (Integer) map.get(clsM7203B);
        if (num != null) {
            return im4.m4996o(num.intValue(), obj);
        }
        if (clsM7203B.isPrimitive()) {
            clsM7203B = lh0.m7203B(fm3.m3701a(clsM7203B));
        }
        return clsM7203B.isInstance(obj);
    }

    public final int hashCode() {
        return lh0.m7203B(this).hashCode();
    }

    public final String toString() {
        return this.f3981a.toString() + " (Kotlin reflection is not available)";
    }
}
