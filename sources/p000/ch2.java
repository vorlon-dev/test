package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ch2 extends fm2 implements Map, k42 {
    public /* synthetic */ ch2(fm2 fm2Var, String str, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : fm2Var, (i & 2) != 0 ? null : str);
    }

    @Override // java.util.Map
    public final void clear() {
        Iterator<String> it = getData().keySet().iterator();
        while (it.hasNext()) {
            m3700z(it.next(), null, (12 & 4) != 0 ? "NORMAL" : "HYDRATE", false);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return getData().containsKey((String) obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return getData().containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj instanceof String) {
            return m3693k((String) obj, null);
        }
        return null;
    }

    public Set<Map.Entry<String, Object>> getEntries() {
        Set<Map.Entry<String, Object>> setEntrySet = getData().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if ((obj instanceof Map.Entry) && (!(obj instanceof h42) || (obj instanceof j42))) {
                arrayList.add(obj);
            }
        }
        return new LinkedHashSet(arrayList);
    }

    public Set<String> getKeys() {
        return getData().keySet();
    }

    public int getSize() {
        return getData().size();
    }

    public Collection<Object> getValues() {
        Collection<Object> collectionValues = getData().values();
        ArrayList arrayList = new ArrayList(j10.m6215t0(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return new ArrayList(arrayList);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return getData().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        str.getClass();
        m3700z(str, obj2, (12 & 4) != 0 ? "NORMAL" : "HYDRATE", false);
        return obj2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            m3700z((String) entry.getKey(), entry.getValue(), (12 & 4) != 0 ? "NORMAL" : "HYDRATE", false);
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        Object objM3693k = m3693k(str, null);
        m3700z(str, null, (12 & 4) != 0 ? "NORMAL" : "HYDRATE", false);
        return objM3693k;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return getValues();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ch2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ch2(fm2 fm2Var, String str) {
        super(fm2Var, str);
    }
}
