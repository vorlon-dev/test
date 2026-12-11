package io.ktor.util;

import java.util.List;
import p000.a73;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface Attributes {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static <T> T get(Attributes attributes, AttributeKey<T> attributeKey) {
            attributeKey.getClass();
            T t = (T) attributes.getOrNull(attributeKey);
            if (t != null) {
                return t;
            }
            a73.m202m(attributeKey, "No instance for key ");
            return null;
        }

        public static <T> T take(Attributes attributes, AttributeKey<T> attributeKey) {
            attributeKey.getClass();
            T t = (T) attributes.get(attributeKey);
            attributes.remove(attributeKey);
            return t;
        }

        public static <T> T takeOrNull(Attributes attributes, AttributeKey<T> attributeKey) {
            attributeKey.getClass();
            T t = (T) attributes.getOrNull(attributeKey);
            attributes.remove(attributeKey);
            return t;
        }
    }

    <T> T computeIfAbsent(AttributeKey<T> attributeKey, l91 l91Var);

    boolean contains(AttributeKey<?> attributeKey);

    <T> T get(AttributeKey<T> attributeKey);

    List<AttributeKey<?>> getAllKeys();

    <T> T getOrNull(AttributeKey<T> attributeKey);

    <T> void put(AttributeKey<T> attributeKey, T t);

    <T> void remove(AttributeKey<T> attributeKey);

    <T> T take(AttributeKey<T> attributeKey);

    <T> T takeOrNull(AttributeKey<T> attributeKey);
}
