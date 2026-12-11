package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class eh5 implements mi5, ug5 {

    /* JADX INFO: renamed from: a */
    public final HashMap f4410a = new HashMap();

    @Override // p000.ug5
    /* JADX INFO: renamed from: a */
    public final mi5 mo3408a(String str) {
        HashMap map = this.f4410a;
        return map.containsKey(str) ? (mi5) map.get(str) : mi5.f10626n;
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: b */
    public mi5 mo3409b(String str, lb4 lb4Var, ArrayList arrayList) {
        return "toString".equals(str) ? new ej5(toString()) : ug5.m10392d(this, new ej5(str), lb4Var, arrayList);
    }

    @Override // p000.ug5
    /* JADX INFO: renamed from: c */
    public final void mo3410c(String str, mi5 mi5Var) {
        HashMap map = this.f4410a;
        if (mi5Var == null) {
            map.remove(str);
        } else {
            map.put(str, mi5Var);
        }
    }

    @Override // p000.ug5
    /* JADX INFO: renamed from: e */
    public final boolean mo3411e(String str) {
        return this.f4410a.containsKey(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eh5) {
            return this.f4410a.equals(((eh5) obj).f4410a);
        }
        return false;
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: f */
    public final mi5 mo385f() {
        eh5 eh5Var = new eh5();
        for (Map.Entry entry : this.f4410a.entrySet()) {
            boolean z = entry.getValue() instanceof ug5;
            HashMap map = eh5Var.f4410a;
            if (z) {
                map.put((String) entry.getKey(), (mi5) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((mi5) entry.getValue()).mo385f());
            }
        }
        return eh5Var;
    }

    public final int hashCode() {
        return this.f4410a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap map = this.f4410a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // p000.mi5
    public final String zzc() {
        return "[object Object]";
    }

    @Override // p000.mi5
    public final Double zzd() {
        return Double.valueOf(Double.NaN);
    }

    @Override // p000.mi5
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // p000.mi5
    public final Iterator zzf() {
        return new ag5(this.f4410a.keySet().iterator());
    }
}
