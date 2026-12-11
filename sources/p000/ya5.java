package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ya5 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final ya5 f19560b;

    /* JADX INFO: renamed from: a */
    public boolean f19561a = true;

    static {
        ya5 ya5Var = new ya5();
        f19560b = ya5Var;
        ya5Var.f19561a = false;
    }

    /* JADX INFO: renamed from: c */
    public static int m11569c(Object obj) {
        if (!(obj instanceof byte[])) {
            if (!(obj instanceof ea5)) {
                return obj.hashCode();
            }
            qg1.m9196d();
            return 0;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM6706a = ka5.m6706a(length, bArr, 0, length);
        if (iM6706a == 0) {
            return 1;
        }
        return iM6706a;
    }

    /* JADX INFO: renamed from: a */
    public final ya5 m11570a() {
        if (isEmpty()) {
            return new ya5();
        }
        ya5 ya5Var = new ya5(this);
        ya5Var.f19561a = true;
        return ya5Var;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m11571d();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m11571d() {
        if (this.f19561a) {
            return;
        }
        qg1.m9196d();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM11569c = 0;
        for (Map.Entry entry : entrySet()) {
            iM11569c += m11569c(entry.getValue()) ^ m11569c(entry.getKey());
        }
        return iM11569c;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m11571d();
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m11571d();
        for (Object obj : map.keySet()) {
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m11571d();
        return super.remove(obj);
    }
}
