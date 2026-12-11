package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xh5 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final xh5 f18986b;

    /* JADX INFO: renamed from: a */
    public boolean f18987a = true;

    static {
        xh5 xh5Var = new xh5();
        f18986b = xh5Var;
        xh5Var.f18987a = false;
    }

    /* JADX INFO: renamed from: a */
    public static int m11311a(Object obj) {
        if (!(obj instanceof byte[])) {
            if (!(obj instanceof nh5)) {
                return obj.hashCode();
            }
            qg1.m9196d();
            return 0;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM8139a = oh5.m8139a(length, bArr, 0, length);
        if (iM8139a == 0) {
            return 1;
        }
        return iM8139a;
    }

    /* JADX INFO: renamed from: c */
    public final xh5 m11312c() {
        if (isEmpty()) {
            return new xh5();
        }
        xh5 xh5Var = new xh5(this);
        xh5Var.f18987a = true;
        return xh5Var;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m11313d();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m11313d() {
        if (this.f18987a) {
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
        boolean z;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this == map) {
                z = true;
            } else {
                if (size() == map.size()) {
                    Iterator it = entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            if (map.containsKey(entry.getKey())) {
                                Object value = entry.getValue();
                                Object obj2 = map.get(entry.getKey());
                                if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                                }
                            }
                        } else {
                            z = true;
                        }
                    }
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM11311a = 0;
        for (Map.Entry entry : entrySet()) {
            iM11311a += m11311a(entry.getValue()) ^ m11311a(entry.getKey());
        }
        return iM11311a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m11313d();
        byte[] bArr = oh5.f11836a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m11313d();
        for (Object obj : map.keySet()) {
            byte[] bArr = oh5.f11836a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m11313d();
        return super.remove(obj);
    }
}
