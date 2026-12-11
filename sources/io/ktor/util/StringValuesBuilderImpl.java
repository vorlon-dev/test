package io.ktor.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import p000.h10;
import p000.k74;
import p000.pr0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class StringValuesBuilderImpl implements StringValuesBuilder {
    private final boolean caseInsensitiveName;
    private final Map<String, List<String>> values;

    public StringValuesBuilderImpl(boolean z, int i) {
        this.caseInsensitiveName = z;
        this.values = z ? CollectionsKt.caseInsensitiveMap() : new LinkedHashMap<>(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit appendAll$lambda$0(StringValuesBuilderImpl stringValuesBuilderImpl, String str, List list) {
        str.getClass();
        list.getClass();
        stringValuesBuilderImpl.appendAll(str, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit appendMissing$lambda$1(StringValuesBuilderImpl stringValuesBuilderImpl, String str, List list) {
        str.getClass();
        list.getClass();
        stringValuesBuilderImpl.appendMissing(str, list);
        return Unit.INSTANCE;
    }

    private final List<String> ensureListForKey(String str) {
        List<String> list = this.values.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        validateName(str);
        this.values.put(str, arrayList);
        return arrayList;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void append(String str, String str2) {
        str.getClass();
        str2.getClass();
        validateValue(str2);
        ensureListForKey(str).add(str2);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void appendAll(String str, Iterable<String> iterable) {
        str.getClass();
        iterable.getClass();
        List<String> listEnsureListForKey = ensureListForKey(str);
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            validateValue(it.next());
        }
        h10.m4392v0(iterable, listEnsureListForKey);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void appendMissing(String str, Iterable<String> iterable) {
        str.getClass();
        iterable.getClass();
        List<String> list = this.values.get(str);
        Set setM4391g1 = list != null ? h10.m4391g1(list) : pr0.f13592a;
        ArrayList arrayList = new ArrayList();
        for (String str2 : iterable) {
            if (!setM4391g1.contains(str2)) {
                arrayList.add(str2);
            }
        }
        appendAll(str, arrayList);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public StringValues build() {
        return new StringValuesImpl(this.caseInsensitiveName, this.values);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void clear() {
        this.values.clear();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean contains(String str, String str2) {
        str.getClass();
        str2.getClass();
        List<String> list = this.values.get(str);
        if (list != null) {
            return list.contains(str2);
        }
        return false;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public Set<Map.Entry<String, List<String>>> entries() {
        return CollectionsJvmKt.unmodifiable(this.values.entrySet());
    }

    @Override // io.ktor.util.StringValuesBuilder
    public String get(String str) {
        str.getClass();
        List<String> all = getAll(str);
        if (all != null) {
            return (String) h10.m4362D0(all);
        }
        return null;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public List<String> getAll(String str) {
        str.getClass();
        return this.values.get(str);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean getCaseInsensitiveName() {
        return this.caseInsensitiveName;
    }

    public final Map<String, List<String>> getValues() {
        return this.values;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean isEmpty() {
        return this.values.isEmpty();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public Set<String> names() {
        return this.values.keySet();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean remove(String str, String str2) {
        str.getClass();
        str2.getClass();
        List<String> list = this.values.get(str);
        if (list != null) {
            return list.remove(str2);
        }
        return false;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void removeKeysWithNoEntries() {
        Map<String, List<String>> map = this.values;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getValue().isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            remove((String) ((Map.Entry) it.next()).getKey());
        }
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void set(String str, String str2) {
        str.getClass();
        str2.getClass();
        validateValue(str2);
        List<String> listEnsureListForKey = ensureListForKey(str);
        listEnsureListForKey.clear();
        listEnsureListForKey.add(str2);
    }

    public void validateName(String str) {
        str.getClass();
    }

    public void validateValue(String str) {
        str.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StringValuesBuilderImpl() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    public /* synthetic */ StringValuesBuilderImpl(boolean z, int i, int i2, si0 si0Var) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 8 : i);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public boolean contains(String str) {
        str.getClass();
        return this.values.containsKey(str);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void remove(String str) {
        str.getClass();
        this.values.remove(str);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void appendAll(StringValues stringValues) {
        stringValues.getClass();
        stringValues.forEach(new k74(this, 1));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public void appendMissing(StringValues stringValues) {
        stringValues.getClass();
        stringValues.forEach(new k74(this, 0));
    }
}
