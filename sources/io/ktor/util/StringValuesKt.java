package io.ktor.util;

import io.ktor.util.StringValuesKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import p000.ba1;
import p000.c93;
import p000.h10;
import p000.j10;
import p000.jd1;
import p000.jh2;
import p000.l74;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StringValuesKt {
    public static final StringValuesBuilder appendAll(StringValuesBuilder stringValuesBuilder, StringValuesBuilder stringValuesBuilder2) {
        stringValuesBuilder.getClass();
        stringValuesBuilder2.getClass();
        Iterator<T> it = stringValuesBuilder2.entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            stringValuesBuilder.appendAll((String) entry.getKey(), (List) entry.getValue());
        }
        return stringValuesBuilder;
    }

    public static final void appendFiltered(final StringValuesBuilder stringValuesBuilder, StringValues stringValues, final boolean z, final ba1 ba1Var) {
        stringValuesBuilder.getClass();
        stringValues.getClass();
        ba1Var.getClass();
        stringValues.forEach(new ba1() { // from class: m74
            @Override // p000.ba1
            public final Object invoke(Object obj, Object obj2) {
                return StringValuesKt.appendFiltered$lambda$10(z, stringValuesBuilder, ba1Var, (String) obj, (List) obj2);
            }
        });
    }

    public static /* synthetic */ void appendFiltered$default(StringValuesBuilder stringValuesBuilder, StringValues stringValues, boolean z, ba1 ba1Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        appendFiltered(stringValuesBuilder, stringValues, z, ba1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit appendFiltered$lambda$10(boolean z, StringValuesBuilder stringValuesBuilder, ba1 ba1Var, String str, List list) {
        str.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            if (((Boolean) ba1Var.invoke(str, (String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        if (z || !arrayList.isEmpty()) {
            stringValuesBuilder.appendAll(str, arrayList);
        }
        return Unit.INSTANCE;
    }

    public static final StringValuesBuilder appendIfNameAbsent(StringValuesBuilder stringValuesBuilder, String str, String str2) {
        stringValuesBuilder.getClass();
        str.getClass();
        str2.getClass();
        if (!stringValuesBuilder.contains(str)) {
            stringValuesBuilder.append(str, str2);
        }
        return stringValuesBuilder;
    }

    public static final StringValuesBuilder appendIfNameAndValueAbsent(StringValuesBuilder stringValuesBuilder, String str, String str2) {
        stringValuesBuilder.getClass();
        str.getClass();
        str2.getClass();
        if (!stringValuesBuilder.contains(str, str2)) {
            stringValuesBuilder.append(str, str2);
        }
        return stringValuesBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean entriesEquals(Set<? extends Map.Entry<String, ? extends List<String>>> set, Set<? extends Map.Entry<String, ? extends List<String>>> set2) {
        return nz1.m7903b(set, set2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int entriesHashCode(Set<? extends Map.Entry<String, ? extends List<String>>> set, int i) {
        return set.hashCode() + (i * 31);
    }

    public static final StringValues filter(StringValues stringValues, boolean z, ba1 ba1Var) {
        stringValues.getClass();
        ba1Var.getClass();
        Set<Map.Entry<String, List<String>>> setEntries = stringValues.entries();
        Map mapCaseInsensitiveMap = stringValues.getCaseInsensitiveName() ? CollectionsKt.caseInsensitiveMap() : new LinkedHashMap(setEntries.size());
        Iterator<T> it = setEntries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(((List) entry.getValue()).size());
            for (Object obj : iterable) {
                if (((Boolean) ba1Var.invoke(entry.getKey(), (String) obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            if (z || !arrayList.isEmpty()) {
                mapCaseInsensitiveMap.put(entry.getKey(), arrayList);
            }
        }
        return new StringValuesImpl(stringValues.getCaseInsensitiveName(), mapCaseInsensitiveMap);
    }

    public static /* synthetic */ StringValues filter$default(StringValues stringValues, boolean z, ba1 ba1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return filter(stringValues, z, ba1Var);
    }

    public static final List<c93> flattenEntries(StringValues stringValues) {
        stringValues.getClass();
        Set<Map.Entry<String, List<String>>> setEntries = stringValues.entries();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new c93(entry.getKey(), (String) it2.next()));
            }
            h10.m4392v0(arrayList2, arrayList);
        }
        return arrayList;
    }

    public static final void flattenForEach(StringValues stringValues, ba1 ba1Var) {
        stringValues.getClass();
        ba1Var.getClass();
        stringValues.forEach(new l74(ba1Var, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flattenForEach$lambda$6(ba1 ba1Var, String str, List list) {
        str.getClass();
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ba1Var.invoke(str, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    public static final Map<String, List<String>> toMap(StringValues stringValues) {
        stringValues.getClass();
        Set<Map.Entry<String, List<String>>> setEntries = stringValues.entries();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = setEntries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put((String) entry.getKey(), h10.m4386b1((Iterable) entry.getValue()));
        }
        return linkedHashMap;
    }

    public static final StringValues valuesOf(Map<String, ? extends Iterable<String>> map, boolean z) {
        map.getClass();
        int size = map.size();
        if (size == 1) {
            Map.Entry entry = (Map.Entry) h10.m4377S0(map.entrySet());
            return new StringValuesSingleImpl(z, (String) entry.getKey(), h10.m4386b1((Iterable) entry.getValue()));
        }
        Map mapCaseInsensitiveMap = z ? CollectionsKt.caseInsensitiveMap() : new LinkedHashMap(size);
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            mapCaseInsensitiveMap.put(entry2.getKey(), h10.m4386b1((Iterable) entry2.getValue()));
        }
        return new StringValuesImpl(z, mapCaseInsensitiveMap);
    }

    public static /* synthetic */ StringValues valuesOf$default(c93[] c93VarArr, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return valuesOf(c93VarArr, z);
    }

    public static /* synthetic */ StringValues valuesOf$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return valuesOf(str, str2, z);
    }

    public static /* synthetic */ StringValues valuesOf$default(String str, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return valuesOf(str, (List<String>) list, z);
    }

    public static /* synthetic */ StringValues valuesOf$default(Map map, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return valuesOf((Map<String, ? extends Iterable<String>>) map, z);
    }

    public static final StringValues valuesOf(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return new StringValuesSingleImpl(z, str, jd1.m6413S(str2));
    }

    public static final StringValues valuesOf(String str, List<String> list, boolean z) {
        str.getClass();
        list.getClass();
        return new StringValuesSingleImpl(z, str, list);
    }

    public static final StringValues valuesOf() {
        return StringValues.Companion.getEmpty();
    }

    public static final StringValues valuesOf(c93[] c93VarArr, boolean z) {
        c93VarArr.getClass();
        List listAsList = Arrays.asList(c93VarArr);
        listAsList.getClass();
        return new StringValuesImpl(z, jh2.m6513S(listAsList));
    }
}
