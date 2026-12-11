package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class re2 implements Iterable, h42 {
    public static final qe2 Companion = new qe2();

    /* JADX INFO: renamed from: a */
    public final long f14716a;

    /* JADX INFO: renamed from: b */
    public final long f14717b;

    /* JADX INFO: renamed from: c */
    public final long f14718c;

    public re2(long j, long j2) {
        this.f14716a = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.f14717b = j2;
        this.f14718c = 1L;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new se2(this.f14716a, this.f14717b, this.f14718c);
    }
}
