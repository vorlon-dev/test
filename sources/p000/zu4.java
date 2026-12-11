package p000;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zu4 implements WildcardType, Type {
    public static final yu4 Companion = new yu4();

    /* JADX INFO: renamed from: c */
    public static final zu4 f20756c = new zu4(null, null);

    /* JADX INFO: renamed from: a */
    public final Type f20757a;

    /* JADX INFO: renamed from: b */
    public final Type f20758b;

    public zu4(Type type, Type type2) {
        this.f20757a = type;
        this.f20758b = type2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f20758b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        Type type = this.f20758b;
        if (type != null) {
            return "? super " + ym4.m11688a(type);
        }
        Type type2 = this.f20757a;
        if (type2 == null || nz1.m7903b(type2, Object.class)) {
            return "?";
        }
        return "? extends " + ym4.m11688a(type2);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        Type type = this.f20757a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public final int hashCode() {
        return Arrays.hashCode(getLowerBounds()) ^ Arrays.hashCode(getUpperBounds());
    }

    public final String toString() {
        return getTypeName();
    }
}
