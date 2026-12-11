package io.ktor.util;

import java.util.HashMap;
import java.util.Map;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class HashMapAttributes extends AttributesJvmBase {
    private final Map<AttributeKey<?>, Object> map = new HashMap();

    @Override // io.ktor.util.Attributes
    public <T> T computeIfAbsent(AttributeKey<T> attributeKey, l91 l91Var) {
        attributeKey.getClass();
        l91Var.getClass();
        T t = (T) getMap().get(attributeKey);
        if (t != null) {
            return t;
        }
        T t2 = (T) l91Var.invoke();
        Object objPut = getMap().put(attributeKey, t2);
        if (objPut != null) {
            t2 = (T) objPut;
        }
        t2.getClass();
        return t2;
    }

    @Override // io.ktor.util.AttributesJvmBase
    public Map<AttributeKey<?>, Object> getMap() {
        return this.map;
    }
}
