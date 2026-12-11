package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xi5 implements mi5 {

    /* JADX INFO: renamed from: a */
    public final String f19007a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f19008b;

    public xi5(String str, ArrayList arrayList) {
        this.f19007a = str;
        ArrayList arrayList2 = new ArrayList();
        this.f19008b = arrayList2;
        arrayList2.addAll(arrayList);
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: b */
    public final mi5 mo3409b(String str, lb4 lb4Var, ArrayList arrayList) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi5)) {
            return false;
        }
        xi5 xi5Var = (xi5) obj;
        String str = xi5Var.f19007a;
        String str2 = this.f19007a;
        if (str2 == null ? str == null : str2.equals(str)) {
            return this.f19008b.equals(xi5Var.f19008b);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f19007a;
        return this.f19008b.hashCode() + ((str != null ? str.hashCode() : 0) * 31);
    }

    @Override // p000.mi5
    public final String zzc() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // p000.mi5
    public final Double zzd() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // p000.mi5
    public final Boolean zze() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // p000.mi5
    public final Iterator zzf() {
        return null;
    }

    @Override // p000.mi5
    /* JADX INFO: renamed from: f */
    public final mi5 mo385f() {
        return this;
    }
}
