package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cb0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Comparator f2150a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ eb0 f2151b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f2152c;

    public cb0(Comparator comparator, eb0 eb0Var, long j) {
        this.f2150a = comparator;
        this.f2151b = eb0Var;
        this.f2152c = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long lValueOf;
        long jValueOf = Long.MIN_VALUE;
        int iCompare = this.f2150a.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        db0 db0Var = db0.f3562a;
        String str = ((ya0) obj2).f19547a;
        db0Var.getClass();
        eb0 eb0Var = this.f2151b;
        Long lM2952d = db0.m2952d(str, eb0Var);
        long j = this.f2152c;
        if (lM2952d != null) {
            long jLongValue = lM2952d.longValue();
            if (jLongValue > j) {
                jLongValue = j;
            }
            lValueOf = Long.valueOf(jLongValue);
        } else {
            lValueOf = Long.MIN_VALUE;
        }
        Long lM2952d2 = db0.m2952d(((ya0) obj).f19547a, eb0Var);
        if (lM2952d2 != null) {
            long jLongValue2 = lM2952d2.longValue();
            if (jLongValue2 <= j) {
                j = jLongValue2;
            }
            jValueOf = Long.valueOf(j);
        }
        return lValueOf.compareTo(jValueOf);
    }
}
