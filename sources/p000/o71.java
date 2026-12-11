package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o71 implements n71 {

    /* JADX INFO: renamed from: a */
    public final int f11644a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ q71 f11645b;

    public o71(q71 q71Var, int i) {
        this.f11645b = q71Var;
        this.f11644a = i;
    }

    @Override // p000.n71
    /* JADX INFO: renamed from: a */
    public final boolean mo7677a(ArrayList arrayList, ArrayList arrayList2) {
        q71 q71Var = this.f11645b;
        t61 t61Var = q71Var.f13952y;
        int i = this.f11644a;
        if (t61Var == null || i >= 0 || !t61Var.getChildFragmentManager().m9116P()) {
            return q71Var.m9117Q(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
