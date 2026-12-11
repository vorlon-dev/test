package p000;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iu3 extends AbstractC3070z1 {

    /* JADX INFO: renamed from: a */
    public final C1337dz f7539a;

    /* JADX INFO: renamed from: b */
    public final List f7540b;

    /* JADX INFO: renamed from: c */
    public final w52 f7541c;

    /* JADX INFO: renamed from: d */
    public final Map f7542d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f7543e;

    public iu3(String str, C1337dz c1337dz, d42[] d42VarArr, r42[] r42VarArr, Annotation[] annotationArr) {
        this.f7539a = c1337dz;
        this.f7540b = mr0.f10746a;
        this.f7541c = tx3.m10190r(i62.f6985a, new is0(str, this));
        if (d42VarArr.length != r42VarArr.length) {
            qg1.m9208p(c1337dz.m3239f(), " should be marked @Serializable", "All subclasses of sealed class ");
            throw null;
        }
        int iMin = Math.min(d42VarArr.length, r42VarArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new c93(d42VarArr[i], r42VarArr[i]));
        }
        Map mapM6513S = jh2.m6513S(arrayList);
        this.f7542d = mapM6513S;
        Set<Map.Entry> setEntrySet = mapM6513S.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strMo356h = ((r42) entry.getValue()).getDescriptor().mo356h();
            Object obj = linkedHashMap.get(strMo356h);
            if (obj == null) {
                linkedHashMap.containsKey(strMo356h);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.f7539a);
                sb.append("' have the same serial name '");
                sb.append(strMo356h);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append('\'');
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(strMo356h, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(jh2.m6505K(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (r42) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f7543e = linkedHashMap2;
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.f7540b = listAsList;
    }

    @Override // p000.AbstractC3070z1
    /* JADX INFO: renamed from: a */
    public final r42 mo5751a(p50 p50Var, String str) {
        r42 r42Var = (r42) this.f7543e.get(str);
        if (r42Var != null) {
            return r42Var;
        }
        super.mo5751a(p50Var, str);
        return null;
    }

    @Override // p000.AbstractC3070z1
    /* JADX INFO: renamed from: b */
    public final r42 mo5752b(y64 y64Var, Object obj) {
        r42 r42Var;
        obj.getClass();
        r42 r42Var2 = (r42) this.f7542d.get(fm3.m3701a(obj.getClass()));
        if (r42Var2 != null) {
            r42Var = r42Var2;
        } else {
            super.mo5752b(y64Var, obj);
            r42Var = null;
        }
        if (r42Var != null) {
            return r42Var;
        }
        return null;
    }

    @Override // p000.AbstractC3070z1
    /* JADX INFO: renamed from: c */
    public final d42 mo1435c() {
        return this.f7539a;
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return (ww3) this.f7541c.getValue();
    }
}
