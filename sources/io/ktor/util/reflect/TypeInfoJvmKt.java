package io.ktor.util.reflect;

import java.lang.reflect.Type;
import p000.d42;
import p000.lh0;
import p000.s42;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeInfoJvmKt {
    public static final Type getPlatformType(s42 s42Var) {
        s42Var.getClass();
        return ym4.m11692g(s42Var, false);
    }

    public static final Type getReifiedType(TypeInfo typeInfo) {
        typeInfo.getClass();
        s42 kotlinType = typeInfo.getKotlinType();
        return kotlinType != null ? ym4.m11692g(kotlinType, false) : lh0.m7202A(typeInfo.getType());
    }

    public static final boolean instanceOf(Object obj, d42 d42Var) {
        obj.getClass();
        d42Var.getClass();
        return lh0.m7202A(d42Var).isInstance(obj);
    }

    public static final TypeInfo typeInfoImpl(Type type, d42 d42Var, s42 s42Var) {
        type.getClass();
        d42Var.getClass();
        return new TypeInfo(d42Var, s42Var);
    }

    public static /* synthetic */ void Type$annotations() {
    }

    public static /* synthetic */ void getPlatformType$annotations(s42 s42Var) {
    }

    public static /* synthetic */ void getReifiedType$annotations(TypeInfo typeInfo) {
    }
}
