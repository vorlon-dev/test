package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qx0 {

    /* JADX INFO: renamed from: a */
    public final wb3 f14431a = new wb3();

    /* JADX INFO: renamed from: b */
    public Map f14432b = nr0.f11321a;

    /* JADX INFO: renamed from: c */
    public boolean f14433c;

    /* JADX INFO: renamed from: d */
    public Set f14434d;

    /* JADX INFO: renamed from: a */
    public final ArrayList m9410a(boolean z, boolean z2, List list, List list2) {
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(nz1.m7904c((String) it.next()));
        }
        HashSet hashSet2 = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet2.add(nz1.m7904c((String) it2.next()));
        }
        LinkedHashSet linkedHashSetM4784p = i15.m4784p(hashSet2, hashSet);
        Set set = this.f14434d;
        LinkedHashMap linkedHashMapM6515U = jh2.m6515U(this.f14432b);
        ArrayList arrayList = new ArrayList();
        AbstractC1340e1 abstractC1340e1 = (AbstractC1340e1) uw0.m10515b();
        abstractC1340e1.getClass();
        C0455b1 c0455b1 = new C0455b1(abstractC1340e1, 0);
        while (true) {
            boolean z3 = true;
            if (!c0455b1.hasNext()) {
                this.f14432b = linkedHashMapM6515U;
                this.f14433c = true;
                return arrayList;
            }
            uw0 uw0Var = (uw0) c0455b1.next();
            boolean zM10518d = uw0Var.m10518d(linkedHashSetM4784p);
            int i = kx0.f9515a[uw0Var.m10516a().ordinal()];
            if (i == 1) {
                linkedHashMapM6515U.put(uw0Var, Boolean.valueOf(zM10518d));
            } else if (i == 2) {
                boolean zContainsKey = linkedHashMapM6515U.containsKey(uw0Var);
                if (z2 || !zContainsKey || (z && !this.f14433c)) {
                    if (set == null) {
                        z3 = zM10518d;
                    } else if (!set.contains(uw0Var.m10517c()) && !hashSet.contains(uw0Var.m10517c())) {
                        z3 = false;
                    }
                    linkedHashMapM6515U.put(uw0Var, Boolean.valueOf(z3));
                    if (z3 != zM10518d) {
                        arrayList.add(new ok0(uw0Var.m10517c(), zM10518d, z3));
                    }
                } else {
                    Boolean bool = (Boolean) linkedHashMapM6515U.get(uw0Var);
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (zBooleanValue != zM10518d) {
                        arrayList.add(new ok0(uw0Var.m10517c(), zM10518d, zBooleanValue));
                    }
                }
            }
        }
    }
}
