package p000;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kl2 {

    /* JADX INFO: renamed from: a */
    public final SparseArray f9330a;

    /* JADX INFO: renamed from: b */
    public um4 f9331b;

    public kl2(int i) {
        this.f9330a = new SparseArray(i);
    }

    /* JADX INFO: renamed from: a */
    public final void m6856a(um4 um4Var, int i, int i2) {
        int iM10399a = um4Var.m10399a(i);
        SparseArray sparseArray = this.f9330a;
        kl2 kl2Var = sparseArray == null ? null : (kl2) sparseArray.get(iM10399a);
        if (kl2Var == null) {
            kl2Var = new kl2(1);
            sparseArray.put(um4Var.m10399a(i), kl2Var);
        }
        if (i2 > i) {
            kl2Var.m6856a(um4Var, i + 1, i2);
        } else {
            kl2Var.f9331b = um4Var;
        }
    }
}
