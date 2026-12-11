package p000;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wj5 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ se5 f18410a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ lb4 f18411b;

    public wj5(se5 se5Var, lb4 lb4Var) {
        this.f18410a = se5Var;
        this.f18411b = lb4Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        mi5 mi5Var = (mi5) obj;
        mi5 mi5Var2 = (mi5) obj2;
        if (mi5Var instanceof hj5) {
            return !(mi5Var2 instanceof hj5) ? 1 : 0;
        }
        if (mi5Var2 instanceof hj5) {
            return -1;
        }
        se5 se5Var = this.f18410a;
        return se5Var == null ? mi5Var.zzc().compareTo(mi5Var2.zzc()) : (int) yk3.m11636B(se5Var.mo386g(this.f18411b, Arrays.asList(mi5Var, mi5Var2)).zzd().doubleValue());
    }
}
