package p000;

import java.util.Random;

/* JADX INFO: renamed from: y1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3024y1 extends nk3 {
    @Override // p000.nk3
    /* JADX INFO: renamed from: a */
    public final int mo4351a(int i) {
        return (mo7875h().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // p000.nk3
    /* JADX INFO: renamed from: b */
    public final void mo7514b(byte[] bArr) {
        bArr.getClass();
        mo7875h().nextBytes(bArr);
    }

    @Override // p000.nk3
    /* JADX INFO: renamed from: d */
    public final int mo4352d() {
        return mo7875h().nextInt();
    }

    @Override // p000.nk3
    /* JADX INFO: renamed from: e */
    public final long mo7516e() {
        return mo7875h().nextLong();
    }

    /* JADX INFO: renamed from: h */
    public abstract Random mo7875h();
}
