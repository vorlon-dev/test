package kotlinx.serialization;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.List;
import p000.AbstractC2606oe;
import p000.C1337dz;
import p000.be3;
import p000.fm3;
import p000.fx3;
import p000.g36;
import p000.kx3;
import p000.r42;
import p000.rl5;
import p000.tx3;
import p000.uf3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class SerializersKt__SerializersJvmKt {
    /* JADX INFO: renamed from: a */
    public static final Class m6895a(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            return m6895a(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            upperBounds.getClass();
            Object objM8109y = AbstractC2606oe.m8109y(upperBounds);
            objM8109y.getClass();
            return m6895a((Type) objM8109y);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            genericComponentType.getClass();
            return m6895a(genericComponentType);
        }
        StringBuilder sb = new StringBuilder("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument ");
        sb.append(type);
        C1337dz c1337dzM3701a = fm3.m3701a(type.getClass());
        sb.append(" has type ");
        sb.append(c1337dzM3701a);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    public static final r42 m6896b(kx3 kx3Var, Class cls, List list) throws IllegalAccessException, InvocationTargetException {
        r42[] r42VarArr = (r42[]) list.toArray(new r42[0]);
        r42 r42VarM4018d = g36.m4018d(cls, (r42[]) Arrays.copyOf(r42VarArr, r42VarArr.length));
        if (r42VarM4018d != null) {
            return r42VarM4018d;
        }
        r42 r42Var = (r42) uf3.f16988a.get(fm3.m3701a(cls));
        if (r42Var != null) {
            return r42Var;
        }
        if (cls.isInterface()) {
            return new be3(fm3.m3701a(cls));
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v21 r42, still in use, count: 2, list:
          (r7v21 r42) from 0x002d: IF  (r7v21 r42) == (null r42)  -> B:50:0x00eb A[HIDDEN] (LINE:46)
          (r7v21 r42) from 0x0031: PHI (r7 I:??) = (r7v21 r42) binds: [B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:133)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX INFO: renamed from: c */
    public static final p000.r42 m6897c(p000.kx3 r7, java.lang.reflect.Type r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.SerializersKt__SerializersJvmKt.m6897c(kx3, java.lang.reflect.Type, boolean):r42");
    }

    public static final r42 serializer(kx3 kx3Var, Type type) {
        kx3Var.getClass();
        type.getClass();
        r42 r42VarM6897c = m6897c(kx3Var, type, true);
        if (r42VarM6897c != null) {
            return r42VarM6897c;
        }
        Class clsM6895a = m6895a(type);
        clsM6895a.getClass();
        throw new fx3(tx3.m10192t(fm3.m3701a(clsM6895a)));
    }

    public static final r42 serializer(Type type) {
        type.getClass();
        return SerializersKt.serializer(rl5.f14869b, type);
    }
}
