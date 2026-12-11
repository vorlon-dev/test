package p000;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xb3 extends AbstractC3024y1 {
    @Override // p000.nk3
    /* JADX INFO: renamed from: f */
    public final long mo7517f(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    @Override // p000.nk3
    /* JADX INFO: renamed from: g */
    public final long mo7518g(long j) {
        return ThreadLocalRandom.current().nextLong(0L, j);
    }

    @Override // p000.AbstractC3024y1
    /* JADX INFO: renamed from: h */
    public final Random mo7875h() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        return threadLocalRandomCurrent;
    }
}
