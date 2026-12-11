package p000;

import java.util.AbstractList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ja5 extends AbstractList {

    /* JADX INFO: renamed from: a */
    public final ha5 f8306a;

    /* JADX INFO: renamed from: b */
    public final ia5 f8307b;

    public ja5(ha5 ha5Var, ia5 ia5Var) {
        this.f8306a = ha5Var;
        this.f8307b = ia5Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iM1894c = ((ca5) this.f8306a).m1894c(i);
        ((t06) this.f8307b).getClass();
        k85 k85VarM6700a = k85.m6700a(iM1894c);
        return k85VarM6700a == null ? k85.UNKNOWN : k85VarM6700a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((ca5) this.f8306a).f2148c;
    }
}
