package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xx3 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ xp0 f19268a;

    public xx3(xp0 xp0Var) {
        this.f19268a = xp0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        xp0 xp0Var = this.f19268a;
        int iM11361i = xp0Var.m11361i(obj) - xp0Var.m11361i(obj2);
        return iM11361i != 0 ? iM11361i : obj.getClass().getName().compareTo(obj2.getClass().getName());
    }
}
