package io.ktor.util;

import java.util.Map;
import p000.j42;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class Entry<Key, Value> implements Map.Entry<Key, Value>, j42 {
    private final Key key;
    private Value value;

    public Entry(Key key, Value value) {
        this.key = key;
        this.value = value;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Map.Entry)) {
            Map.Entry entry = (Map.Entry) obj;
            if (nz1.m7903b(entry.getKey(), getKey()) && nz1.m7903b(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public Key getKey() {
        return this.key;
    }

    @Override // java.util.Map.Entry
    public Value getValue() {
        return this.value;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Key key = getKey();
        key.getClass();
        int iHashCode = key.hashCode() + 527;
        Value value = getValue();
        value.getClass();
        return value.hashCode() + iHashCode;
    }

    @Override // java.util.Map.Entry
    public Value setValue(Value value) {
        setValue((Object) value);
        return getValue();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }

    @Override // java.util.Map.Entry
    public void setValue(Value value) {
        this.value = value;
    }
}
