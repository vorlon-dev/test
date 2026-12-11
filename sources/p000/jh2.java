package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class jh2 extends t93 {
    /* JADX INFO: renamed from: J */
    public static Object m6504J(Map map, Object obj) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    /* JADX INFO: renamed from: K */
    public static int m6505K(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: L */
    public static Map m6506L(c93... c93VarArr) {
        if (c93VarArr.length <= 0) {
            return nr0.f11321a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6505K(c93VarArr.length));
        m6510P(linkedHashMap, c93VarArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: M */
    public static LinkedHashMap m6507M(c93... c93VarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6505K(c93VarArr.length));
        m6510P(linkedHashMap, c93VarArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: N */
    public static LinkedHashMap m6508N(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: O */
    public static Map m6509O(Map map, c93 c93Var) {
        Object obj = c93Var.f2127b;
        Object obj2 = c93Var.f2126a;
        if (map.isEmpty()) {
            Map mapSingletonMap = Collections.singletonMap(obj2, obj);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(obj2, obj);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: P */
    public static final void m6510P(HashMap map, c93[] c93VarArr) {
        for (c93 c93Var : c93VarArr) {
            map.put(c93Var.f2126a, c93Var.f2127b);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static final void m6511Q(LinkedHashMap linkedHashMap, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c93 c93Var = (c93) it.next();
            linkedHashMap.put(c93Var.f2126a, c93Var.f2127b);
        }
    }

    /* JADX INFO: renamed from: R */
    public static List m6512R(Map map) {
        map.getClass();
        int size = map.size();
        mr0 mr0Var = mr0.f10746a;
        if (size == 0) {
            return mr0Var;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return mr0Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return jd1.m6413S(new c93(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new c93(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new c93(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    /* JADX INFO: renamed from: S */
    public static Map m6513S(List list) {
        int size = list.size();
        if (size == 0) {
            return nr0.f11321a;
        }
        if (size != 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(m6505K(list.size()));
            m6511Q(linkedHashMap, list);
            return linkedHashMap;
        }
        c93 c93Var = (c93) list.get(0);
        c93Var.getClass();
        Map mapSingletonMap = Collections.singletonMap(c93Var.f2126a, c93Var.f2127b);
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: T */
    public static Map m6514T(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return nr0.f11321a;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: U */
    public static LinkedHashMap m6515U(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
