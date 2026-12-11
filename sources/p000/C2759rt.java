package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: rt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2759rt extends pf3 {

    /* JADX INFO: renamed from: a */
    public byte[] f14994a;

    /* JADX INFO: renamed from: b */
    public int f14995b;

    @Override // p000.pf3
    /* JADX INFO: renamed from: a */
    public final Object mo1313a() {
        return Arrays.copyOf(this.f14994a, this.f14995b);
    }

    @Override // p000.pf3
    /* JADX INFO: renamed from: b */
    public final void mo1314b(int i) {
        byte[] bArr = this.f14994a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.f14994a = Arrays.copyOf(bArr, i);
        }
    }

    @Override // p000.pf3
    /* JADX INFO: renamed from: d */
    public final int mo1315d() {
        return this.f14995b;
    }
}
