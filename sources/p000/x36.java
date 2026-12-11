package p000;

import com.google.android.gms.measurement.internal.C0538b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x36 {

    /* JADX INFO: renamed from: a */
    public final C0538b f18700a;

    /* JADX INFO: renamed from: b */
    public int f18701b = 1;

    /* JADX INFO: renamed from: c */
    public long f18702c = m11172a();

    public x36(C0538b c0538b) {
        this.f18700a = c0538b;
    }

    /* JADX INFO: renamed from: a */
    public final long m11172a() {
        C0538b c0538b = this.f18700a;
        lh0.m7228k(c0538b);
        long jLongValue = ((Long) tq5.f16441v.m9898a(null)).longValue();
        long jLongValue2 = ((Long) tq5.f16443w.m9898a(null)).longValue();
        for (int i = 1; i < this.f18701b; i++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        c0538b.mo2088e().getClass();
        return Math.min(jLongValue, jLongValue2) + System.currentTimeMillis();
    }
}
