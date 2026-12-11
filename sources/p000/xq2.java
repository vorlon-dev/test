package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xq2 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f19120a;

    /* JADX INFO: renamed from: b */
    public final gr3 f19121b;

    public xq2(LinkedHashMap linkedHashMap, boolean z) {
        this.f19120a = linkedHashMap;
        this.f19121b = new gr3(z);
    }

    /* JADX INFO: renamed from: a */
    public final Map m11367a() {
        c93 c93Var;
        Set<Map.Entry> setEntrySet = this.f19120a.entrySet();
        int iM6505K = jh2.m6505K(j10.m6215t0(setEntrySet, 10));
        if (iM6505K < 16) {
            iM6505K = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM6505K);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                c93Var = new c93(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                c93Var = new c93(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c93Var.f2126a, c93Var.f2127b);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: b */
    public final void m11368b() {
        if (((AtomicBoolean) this.f19121b.f6099b).get()) {
            C0522cg.m1953m("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m11369c(xe3 xe3Var) {
        xe3Var.getClass();
        Object obj = this.f19120a.get(xe3Var);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public final void m11370d(xe3 xe3Var) {
        xe3Var.getClass();
        m11368b();
        this.f19120a.remove(xe3Var);
    }

    /* JADX INFO: renamed from: e */
    public final void m11371e(xe3 xe3Var, Object obj) {
        xe3Var.getClass();
        m11372f(xe3Var, obj);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zM7903b;
        if (obj instanceof xq2) {
            LinkedHashMap linkedHashMap = ((xq2) obj).f19120a;
            LinkedHashMap linkedHashMap2 = this.f19120a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zM7903b = nz1.m7903b(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zM7903b = true;
                                } else {
                                    zM7903b = false;
                                }
                            } else {
                                zM7903b = false;
                            }
                            if (!zM7903b) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m11372f(xe3 xe3Var, Object obj) {
        xe3Var.getClass();
        m11368b();
        if (obj == null) {
            m11370d(xe3Var);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f19120a;
        if (z) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(h10.m4391g1((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(xe3Var, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(xe3Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(xe3Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final int hashCode() {
        Iterator it = this.f19120a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return h10.m4367I0(this.f19120a.entrySet(), ",\n", "{\n", "\n}", new rd2(6), 24);
    }

    public /* synthetic */ xq2(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
