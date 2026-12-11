package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bb0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Comparator f1418a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ eb0 f1419b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f1420c;

    public bb0(Comparator comparator, eb0 eb0Var, long j) {
        this.f1418a = comparator;
        this.f1419b = eb0Var;
        this.f1420c = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long lValueOf;
        long jValueOf = Long.MIN_VALUE;
        int iCompare = this.f1418a.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        db0.f3562a.getClass();
        eb0 eb0Var = this.f1419b;
        Long lM2949a = db0.m2949a((ya0) obj2, eb0Var);
        long j = this.f1420c;
        if (lM2949a != null) {
            long jLongValue = lM2949a.longValue();
            if (jLongValue > j) {
                jLongValue = j;
            }
            lValueOf = Long.valueOf(jLongValue);
        } else {
            lValueOf = Long.MIN_VALUE;
        }
        Long lM2949a2 = db0.m2949a((ya0) obj, eb0Var);
        if (lM2949a2 != null) {
            long jLongValue2 = lM2949a2.longValue();
            if (jLongValue2 <= j) {
                j = jLongValue2;
            }
            jValueOf = Long.valueOf(j);
        }
        return lValueOf.compareTo(jValueOf);
    }
}
