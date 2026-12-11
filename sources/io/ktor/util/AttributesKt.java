package io.ktor.util;

import java.util.Iterator;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AttributesKt {
    public static final <T> AttributeKey<T> AttributeKey(String str) {
        str.getClass();
        nz1.m7895K();
        throw null;
    }

    public static final void putAll(Attributes attributes, Attributes attributes2) {
        attributes.getClass();
        attributes2.getClass();
        Iterator<T> it = attributes2.getAllKeys().iterator();
        while (it.hasNext()) {
            AttributeKey attributeKey = (AttributeKey) it.next();
            attributeKey.getClass();
            attributes.put(attributeKey, attributes2.get(attributeKey));
        }
    }

    public static /* synthetic */ void EquatableAttributeKey$annotations() {
    }
}
