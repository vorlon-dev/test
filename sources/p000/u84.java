package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u84 {

    /* JADX INFO: renamed from: a */
    public final List f16833a;

    /* JADX INFO: renamed from: b */
    public final po1 f16834b;

    public u84(List<? extends hp1> list, po1 po1Var) {
        list.getClass();
        po1Var.getClass();
        this.f16833a = list;
        this.f16834b = po1Var;
    }

    /* JADX INFO: renamed from: a */
    public final po1 m10336a() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f16833a) {
            if (obj instanceof po1) {
                arrayList.add(obj);
            }
        }
        po1 po1Var = (po1) h10.m4362D0(arrayList);
        return po1Var == null ? this.f16834b : po1Var;
    }
}
