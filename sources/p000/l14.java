package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class l14 extends pa4 implements da1 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ o14 f9613a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ xq2 f9614b;

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        l14 l14Var = new l14(3, (Continuation) obj3);
        l14Var.f9613a = (o14) obj;
        l14Var.f9614b = (xq2) obj2;
        return l14Var.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        o14 o14Var = this.f9613a;
        xq2 xq2Var = this.f9614b;
        Set setKeySet = xq2Var.m11367a().keySet();
        ArrayList arrayList = new ArrayList(j10.m6215t0(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((xe3) it.next()).f18921a);
        }
        Map<String, ?> all = o14Var.f11537a.getAll();
        all.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            Set set = o14Var.f11538b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(jh2.m6505K(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = h10.m4391g1((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        xq2 xq2Var2 = new xq2(new LinkedHashMap(xq2Var.m11367a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                str.getClass();
                xq2Var2.m11372f(new xe3(str), value2);
            } else if (value2 instanceof Float) {
                str.getClass();
                xq2Var2.m11372f(new xe3(str), value2);
            } else if (value2 instanceof Integer) {
                str.getClass();
                xq2Var2.m11372f(new xe3(str), value2);
            } else if (value2 instanceof Long) {
                str.getClass();
                xq2Var2.m11372f(new xe3(str), value2);
            } else if (value2 instanceof String) {
                str.getClass();
                xq2Var2.m11372f(new xe3(str), value2);
            } else if (value2 instanceof Set) {
                str.getClass();
                xq2Var2.m11372f(new xe3(str), (Set) value2);
            }
        }
        return new xq2(new LinkedHashMap(xq2Var2.m11367a()), true);
    }
}
