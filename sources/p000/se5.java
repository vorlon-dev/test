package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class se5 implements mi5, ug5 {

    /* JADX INFO: renamed from: a */
    public final String f15406a;

    /* JADX INFO: renamed from: b */
    public final HashMap f15407b = new HashMap();

    public se5(String str) {
        this.f15406a = str;
    }

    @Override // p000.ug5
    /* JADX INFO: renamed from: a */
    public final mi5 mo3408a(String str) {
        HashMap map = this.f15407b;
        return map.containsKey(str) ? (mi5) map.get(str) : mi5.f10626n;
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: b */
    public final mi5 mo3409b(String str, lb4 lb4Var, ArrayList arrayList) {
        return "toString".equals(str) ? new ej5(this.f15406a) : ug5.m10392d(this, new ej5(str), lb4Var, arrayList);
    }

    @Override // p000.ug5
    /* JADX INFO: renamed from: c */
    public final void mo3410c(String str, mi5 mi5Var) {
        HashMap map = this.f15407b;
        if (mi5Var == null) {
            map.remove(str);
        } else {
            map.put(str, mi5Var);
        }
    }

    @Override // p000.ug5
    /* JADX INFO: renamed from: e */
    public final boolean mo3411e(String str) {
        return this.f15407b.containsKey(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof se5)) {
            return false;
        }
        se5 se5Var = (se5) obj;
        String str = this.f15406a;
        if (str != null) {
            return str.equals(se5Var.f15406a);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract mi5 mo386g(lb4 lb4Var, List list);

    public final int hashCode() {
        String str = this.f15406a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // p000.mi5
    public final String zzc() {
        return this.f15406a;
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
        return new ag5(this.f15407b.keySet().iterator());
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: f */
    public mi5 mo385f() {
        return this;
    }
}
