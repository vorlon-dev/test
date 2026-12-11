package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ab0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f185a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ eb0 f186b;

    public ab0(long j, eb0 eb0Var) {
        this.f185a = j;
        this.f186b = eb0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        ya0 ya0Var = (ya0) obj2;
        db0.f3562a.getClass();
        eb0 eb0Var = this.f186b;
        Long lM2949a = db0.m2949a(ya0Var, eb0Var);
        long j = eb0Var.f4212a;
        int i2 = 3;
        long j2 = this.f185a;
        if (lM2949a == null || lM2949a.longValue() - j2 <= j) {
            Long lM2949a2 = db0.m2949a(ya0Var, eb0Var);
            if (lM2949a2 == null || j2 - lM2949a2.longValue() <= j) {
                i = db0.m2949a(ya0Var, eb0Var) == null ? 2 : 3;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        Integer numValueOf = Integer.valueOf(i);
        ya0 ya0Var2 = (ya0) obj;
        Long lM2949a3 = db0.m2949a(ya0Var2, eb0Var);
        if (lM2949a3 == null || lM2949a3.longValue() - j2 <= j) {
            Long lM2949a4 = db0.m2949a(ya0Var2, eb0Var);
            if (lM2949a4 != null && j2 - lM2949a4.longValue() > j) {
                i2 = 1;
            } else if (db0.m2949a(ya0Var2, eb0Var) == null) {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        return numValueOf.compareTo(Integer.valueOf(i2));
    }
}
