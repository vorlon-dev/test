package p000;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r54 {

    /* JADX INFO: renamed from: a */
    public final x54 f14593a;

    /* JADX INFO: renamed from: b */
    public final Set f14594b;

    public r54(x54 x54Var, Set<String> set) {
        Set linkedHashSet;
        x54Var.getClass();
        set.getClass();
        this.f14593a = x54Var;
        if (x54Var == x54.STORE) {
            linkedHashSet = new LinkedHashSet();
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(nz1.m7904c((String) it.next()));
            }
        } else {
            linkedHashSet = pr0.f13592a;
        }
        this.f14594b = linkedHashSet;
    }
}
