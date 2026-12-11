package p000;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f93 implements ParameterizedType, Type {

    /* JADX INFO: renamed from: a */
    public final Class f4903a;

    /* JADX INFO: renamed from: b */
    public final Type f4904b;

    /* JADX INFO: renamed from: c */
    public final Type[] f4905c;

    public f93(Class cls, Type type, ArrayList arrayList) {
        this.f4903a = cls;
        this.f4904b = type;
        this.f4905c = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return this.f4903a.equals(parameterizedType.getRawType()) && nz1.m7903b(this.f4904b, parameterizedType.getOwnerType()) && Arrays.equals(this.f4905c, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f4905c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f4904b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f4903a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb = new StringBuilder();
        Class cls = this.f4903a;
        Type type = this.f4904b;
        if (type != null) {
            sb.append(ym4.m11688a(type));
            sb.append("$");
            sb.append(cls.getSimpleName());
        } else {
            sb.append(ym4.m11688a(cls));
        }
        Type[] typeArr = this.f4905c;
        if (typeArr.length != 0) {
            AbstractC2606oe.m8056K(typeArr, sb, ", ", "<", ">", "...", e93.f4160a);
        }
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.f4903a.hashCode();
        Type type = this.f4904b;
        return Arrays.hashCode(this.f4905c) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
