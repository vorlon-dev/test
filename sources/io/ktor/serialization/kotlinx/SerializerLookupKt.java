package io.ktor.serialization.kotlinx;

import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p007io.InternalAPI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import p000.AbstractC2606oe;
import p000.C0020ae;
import p000.a74;
import p000.fm3;
import p000.h10;
import p000.j10;
import p000.kx3;
import p000.r42;
import p000.s42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SerializerLookupKt {
    private static final r42 elementSerializer(Collection<?> collection, kx3 kx3Var) {
        ArrayList arrayListM4360B0 = h10.m4360B0(collection);
        ArrayList arrayList = new ArrayList(j10.m6215t0(arrayListM4360B0, 10));
        Iterator it = arrayListM4360B0.iterator();
        while (it.hasNext()) {
            arrayList.add(guessSerializer(it.next(), kx3Var));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((r42) obj).getDescriptor().mo356h())) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() > 1) {
            StringBuilder sb = new StringBuilder("Serializing collections of different element types is not yet supported. Selected serializers: ");
            ArrayList arrayList3 = new ArrayList(j10.m6215t0(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((r42) it2.next()).getDescriptor().mo356h());
            }
            sb.append(arrayList3);
            throw new IllegalStateException(sb.toString().toString());
        }
        r42 r42VarSerializer = (r42) h10.m4379U0(arrayList2);
        if (r42VarSerializer == null) {
            r42VarSerializer = BuiltinSerializersKt.serializer(a74.f140a);
        }
        if (!r42VarSerializer.getDescriptor().mo350b() && (collection == null || !collection.isEmpty())) {
            Iterator<T> it3 = collection.iterator();
            while (it3.hasNext()) {
                if (it3.next() == null) {
                    return BuiltinSerializersKt.m6900b(r42VarSerializer);
                }
            }
        }
        return r42VarSerializer;
    }

    @InternalAPI
    public static final r42 guessSerializer(Object obj, kx3 kx3Var) {
        r42 r42VarSerializer;
        C0020ae c0020ae;
        kx3Var.getClass();
        a74 a74Var = a74.f140a;
        if (obj == null) {
            r42VarSerializer = BuiltinSerializersKt.m6900b(BuiltinSerializersKt.serializer(a74Var));
        } else {
            if (obj instanceof List) {
                r42 r42VarElementSerializer = elementSerializer((Collection) obj, kx3Var);
                r42VarElementSerializer.getClass();
                c0020ae = new C0020ae(r42VarElementSerializer, 0);
            } else if (obj instanceof Object[]) {
                Object objM8110z = AbstractC2606oe.m8110z((Object[]) obj);
                if (objM8110z == null || (r42VarSerializer = guessSerializer(objM8110z, kx3Var)) == null) {
                    r42 r42VarSerializer2 = BuiltinSerializersKt.serializer(a74Var);
                    r42VarSerializer2.getClass();
                    c0020ae = new C0020ae(r42VarSerializer2, 0);
                }
            } else if (obj instanceof Set) {
                r42 r42VarElementSerializer2 = elementSerializer((Collection) obj, kx3Var);
                r42VarElementSerializer2.getClass();
                c0020ae = new C0020ae(r42VarElementSerializer2, 2);
            } else if (obj instanceof Map) {
                Map map = (Map) obj;
                r42VarSerializer = BuiltinSerializersKt.m6899a(elementSerializer(map.keySet(), kx3Var), elementSerializer(map.values(), kx3Var));
            } else {
                kx3.m6974b(kx3Var, fm3.m3701a(obj.getClass()));
                r42VarSerializer = SerializersKt.serializer(fm3.m3701a(obj.getClass()));
            }
            r42VarSerializer = c0020ae;
        }
        r42VarSerializer.getClass();
        return r42VarSerializer;
    }

    private static final <T> r42 maybeNullable(r42 r42Var, TypeInfo typeInfo) {
        s42 kotlinType = typeInfo.getKotlinType();
        return (kotlinType == null || !kotlinType.mo7533a()) ? r42Var : BuiltinSerializersKt.m6900b(r42Var);
    }

    public static final r42 serializerForTypeInfo(kx3 kx3Var, TypeInfo typeInfo) {
        kx3Var.getClass();
        typeInfo.getClass();
        s42 kotlinType = typeInfo.getKotlinType();
        if (kotlinType != null) {
            r42 r42VarM6893c = kotlinType.mo7536d().isEmpty() ? null : SerializersKt.m6893c(kx3Var, kotlinType);
            if (r42VarM6893c != null) {
                return r42VarM6893c;
            }
        }
        kx3.m6974b(kx3Var, typeInfo.getType());
        return maybeNullable(SerializersKt.serializer(typeInfo.getType()), typeInfo);
    }
}
