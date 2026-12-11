package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dh6 extends l65 {

    /* JADX INFO: renamed from: b */
    public final Map f3694b;

    public dh6(g36 g36Var, g36 g36Var2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m3107d(linkedHashMap, g36Var);
        m3107d(linkedHashMap, g36Var2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((if6) entry.getKey()).f7180c) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.f3694b = Collections.unmodifiableMap(linkedHashMap);
    }

    /* JADX INFO: renamed from: d */
    public static void m3107d(LinkedHashMap linkedHashMap, g36 g36Var) {
        for (int i = 0; i < g36Var.mo4043v(); i++) {
            if6 if6VarMo4040C = g36Var.mo4040C(i);
            Object obj = linkedHashMap.get(if6VarMo4040C);
            boolean z = if6VarMo4040C.f7180c;
            Class cls = if6VarMo4040C.f7179b;
            if (z) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(if6VarMo4040C, arrayList);
                }
                arrayList.add(cls.cast(g36Var.mo4041D(i)));
            } else {
                linkedHashMap.put(if6VarMo4040C, cls.cast(g36Var.mo4041D(i)));
            }
        }
    }

    @Override // p000.l65
    /* JADX INFO: renamed from: a */
    public final void mo1970a(by3 by3Var, mg6 mg6Var) {
        for (Map.Entry entry : this.f3694b.entrySet()) {
            if6 if6Var = (if6) entry.getKey();
            Object value = entry.getValue();
            if (if6Var.f7180c) {
                by3Var.m1684C(if6Var, ((List) value).iterator(), mg6Var);
            } else {
                by3Var.m1709z(if6Var, value, mg6Var);
            }
        }
    }

    @Override // p000.l65
    /* JADX INFO: renamed from: b */
    public final int mo1971b() {
        return this.f3694b.size();
    }

    @Override // p000.l65
    /* JADX INFO: renamed from: c */
    public final Set mo1972c() {
        return this.f3694b.keySet();
    }
}
