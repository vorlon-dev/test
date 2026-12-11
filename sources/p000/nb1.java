package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nb1 implements GenericArrayType, Type {

    /* JADX INFO: renamed from: a */
    public final Type f11080a;

    public nb1(Type type) {
        type.getClass();
        this.f11080a = type;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return nz1.m7903b(this.f11080a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f11080a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return ym4.m11688a(this.f11080a) + "[]";
    }

    public final int hashCode() {
        return this.f11080a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
