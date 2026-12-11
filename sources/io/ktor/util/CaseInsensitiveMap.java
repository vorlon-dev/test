package io.ktor.util;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p000.C1400et;
import p000.k42;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CaseInsensitiveMap<Value> implements Map<String, Value>, k42 {
    private final Map<CaseInsensitiveString, Value> delegate = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map.Entry _get_entries_$lambda$3(Map.Entry entry) {
        entry.getClass();
        return new Entry(((CaseInsensitiveString) entry.getKey()).getContent(), entry.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map.Entry _get_entries_$lambda$4(Map.Entry entry) {
        entry.getClass();
        return new Entry(TextKt.caseInsensitive((String) entry.getKey()), entry.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_keys_$lambda$1(CaseInsensitiveString caseInsensitiveString) {
        caseInsensitiveString.getClass();
        return caseInsensitiveString.getContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CaseInsensitiveString _get_keys_$lambda$2(String str) {
        str.getClass();
        return TextKt.caseInsensitive(str);
    }

    @Override // java.util.Map
    public void clear() {
        this.delegate.clear();
    }

    public boolean containsKey(String str) {
        str.getClass();
        return this.delegate.containsKey(new CaseInsensitiveString(str));
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.delegate.containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Value>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof CaseInsensitiveMap)) {
            return false;
        }
        return nz1.m7903b(((CaseInsensitiveMap) obj).delegate, this.delegate);
    }

    public Value get(String str) {
        str.getClass();
        return this.delegate.get(TextKt.caseInsensitive(str));
    }

    public Set<Map.Entry<String, Value>> getEntries() {
        return new DelegatingMutableSet(this.delegate.entrySet(), new C1400et(26), new C1400et(27));
    }

    public Set<String> getKeys() {
        return new DelegatingMutableSet(this.delegate.keySet(), new C1400et(28), new C1400et(29));
    }

    public int getSize() {
        return this.delegate.size();
    }

    public Collection<Value> getValues() {
        return this.delegate.values();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.delegate.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    public Value put(String str, Value value) {
        str.getClass();
        value.getClass();
        return this.delegate.put(TextKt.caseInsensitive(str), value);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Value> map) {
        map.getClass();
        for (Map.Entry<? extends String, ? extends Value> entry : map.entrySet()) {
            put(entry.getKey(), (Object) entry.getValue());
        }
    }

    public Value remove(String str) {
        str.getClass();
        return this.delegate.remove(TextKt.caseInsensitive(str));
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Value> values() {
        return getValues();
    }

    @Override // java.util.Map
    public final /* bridge */ Value get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Value remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }
}
