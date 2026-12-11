package io.ktor.util.reflect;

import java.lang.reflect.Type;
import p000.C1337dz;
import p000.d42;
import p000.nz1;
import p000.s42;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeInfo {
    private final s42 kotlinType;
    private final d42 type;

    public TypeInfo(d42 d42Var, s42 s42Var) {
        d42Var.getClass();
        this.type = d42Var;
        this.kotlinType = s42Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeInfo)) {
            return false;
        }
        s42 s42Var = this.kotlinType;
        if (s42Var == null) {
            TypeInfo typeInfo = (TypeInfo) obj;
            if (typeInfo.kotlinType == null) {
                return nz1.m7903b(this.type, typeInfo.type);
            }
        }
        return nz1.m7903b(s42Var, ((TypeInfo) obj).kotlinType);
    }

    public final s42 getKotlinType() {
        return this.kotlinType;
    }

    public final d42 getType() {
        return this.type;
    }

    public int hashCode() {
        s42 s42Var = this.kotlinType;
        return s42Var != null ? s42Var.hashCode() : ((C1337dz) this.type).hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.kotlinType;
        if (obj == null) {
            obj = this.type;
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ TypeInfo(d42 d42Var, s42 s42Var, int i, si0 si0Var) {
        this(d42Var, (i & 2) != 0 ? null : s42Var);
    }

    public /* synthetic */ TypeInfo(d42 d42Var, Type type, s42 s42Var, int i, si0 si0Var) {
        this(d42Var, type, (i & 4) != 0 ? null : s42Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeInfo(d42 d42Var, Type type, s42 s42Var) {
        this(d42Var, s42Var);
        d42Var.getClass();
        type.getClass();
    }
}
