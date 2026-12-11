package io.ktor.util;

import java.util.concurrent.ConcurrentHashMap;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class ConcurrentSafeAttributes extends AttributesJvmBase {
    private final ConcurrentHashMap<AttributeKey<?>, Object> map = new ConcurrentHashMap<>();

    @Override // io.ktor.util.Attributes
    public <T> T computeIfAbsent(AttributeKey<T> attributeKey, l91 l91Var) {
        attributeKey.getClass();
        l91Var.getClass();
        T t = (T) getMap().get(attributeKey);
        if (t != null) {
            return t;
        }
        T t2 = (T) l91Var.invoke();
        Object objPutIfAbsent = getMap().putIfAbsent(attributeKey, t2);
        if (objPutIfAbsent != null) {
            t2 = (T) objPutIfAbsent;
        }
        t2.getClass();
        return t2;
    }

    @Override // io.ktor.util.AttributesJvmBase
    public ConcurrentHashMap<AttributeKey<?>, Object> getMap() {
        return this.map;
    }
}
