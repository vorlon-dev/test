package androidx.work;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import p000.gf0;
import p000.hf0;
import p000.hx1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends hx1 {
    @Override // p000.hx1
    /* JADX INFO: renamed from: a */
    public final hf0 mo1166a(ArrayList arrayList) throws Throwable {
        gf0 gf0Var = new gf0(0);
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map.putAll(Collections.unmodifiableMap(((hf0) it.next()).f6586a));
        }
        gf0Var.m4149a(map);
        hf0 hf0Var = new hf0(gf0Var.f5838a);
        hf0.m4507c(hf0Var);
        return hf0Var;
    }
}
