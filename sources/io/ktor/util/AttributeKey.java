package io.ktor.util;

import io.ktor.util.reflect.TypeInfo;
import p000.C0522cg;
import p000.C1337dz;
import p000.fm3;
import p000.mm4;
import p000.nz1;
import p000.o74;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AttributeKey<T> {
    private final String name;
    private final TypeInfo type;

    public AttributeKey(String str, TypeInfo typeInfo) {
        str.getClass();
        typeInfo.getClass();
        this.name = str;
        this.type = typeInfo;
        if (o74.m7986g1(str)) {
            C0522cg.m1952l("Name can't be blank");
            throw null;
        }
    }

    private final TypeInfo component2() {
        return this.type;
    }

    public static /* synthetic */ AttributeKey copy$default(AttributeKey attributeKey, String str, TypeInfo typeInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attributeKey.name;
        }
        if ((i & 2) != 0) {
            typeInfo = attributeKey.type;
        }
        return attributeKey.copy(str, typeInfo);
    }

    public final String component1() {
        return this.name;
    }

    public final AttributeKey<T> copy(String str, TypeInfo typeInfo) {
        str.getClass();
        typeInfo.getClass();
        return new AttributeKey<>(str, typeInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributeKey)) {
            return false;
        }
        AttributeKey attributeKey = (AttributeKey) obj;
        return nz1.m7903b(this.name, attributeKey.name) && nz1.m7903b(this.type, attributeKey.type);
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "AttributeKey: " + this.name;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AttributeKey(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
        str.getClass();
    }

    public /* synthetic */ AttributeKey(String str, TypeInfo typeInfo, int i, si0 si0Var) {
        mm4 mm4VarM3702b;
        if ((i & 2) != 0) {
            C1337dz c1337dzM3701a = fm3.m3701a(Object.class);
            try {
                mm4VarM3702b = fm3.m3702b(Object.class);
            } catch (Throwable unused) {
                mm4VarM3702b = null;
            }
            typeInfo = new TypeInfo(c1337dzM3701a, mm4VarM3702b);
        }
        this(str, typeInfo);
    }
}
