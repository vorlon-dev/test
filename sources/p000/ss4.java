package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ss4 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f15680a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m9907a() {
        LinkedHashMap linkedHashMap = this.f15680a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((hs4) it.next()).m4551b();
        }
        linkedHashMap.clear();
    }
}
