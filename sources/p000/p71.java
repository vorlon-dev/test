package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p71 implements n71 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ q71 f13198a;

    public p71(q71 q71Var) {
        this.f13198a = q71Var;
    }

    @Override // p000.n71
    /* JADX INFO: renamed from: a */
    public final boolean mo7677a(ArrayList arrayList, ArrayList arrayList2) {
        q71 q71Var = this.f13198a;
        ArrayList arrayList3 = q71Var.f13940m;
        ArrayList arrayList4 = q71Var.f13931d;
        C2799sm c2799sm = (C2799sm) arrayList4.get(arrayList4.size() - 1);
        q71Var.f13935h = c2799sm;
        Iterator it = c2799sm.f15556a.iterator();
        while (it.hasNext()) {
            t61 t61Var = ((c81) it.next()).f2104b;
            if (t61Var != null) {
                t61Var.mTransitioning = true;
            }
        }
        boolean zM9117Q = q71Var.m9117Q(arrayList, arrayList2, -1, 0);
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(q71.m9100E((C2799sm) it2.next()));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                if (it3.next() != null) {
                    xh2.m11303i();
                    return false;
                }
                Iterator it4 = linkedHashSet.iterator();
                if (it4.hasNext()) {
                    throw null;
                }
            }
        }
        return zM9117Q;
    }
}
