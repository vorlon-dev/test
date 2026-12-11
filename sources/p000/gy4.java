package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gy4 extends nk3 implements Serializable {
    private static final fy4 Companion = new fy4();

    /* JADX INFO: renamed from: c */
    public int f6242c;

    /* JADX INFO: renamed from: d */
    public int f6243d;

    /* JADX INFO: renamed from: e */
    public int f6244e;

    /* JADX INFO: renamed from: f */
    public int f6245f;

    /* JADX INFO: renamed from: v */
    public int f6246v;

    /* JADX INFO: renamed from: w */
    public int f6247w;

    @Override // p000.nk3
    /* JADX INFO: renamed from: a */
    public final int mo4351a(int i) {
        return (mo4352d() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // p000.nk3
    /* JADX INFO: renamed from: d */
    public final int mo4352d() {
        int i = this.f6242c;
        int i2 = i ^ (i >>> 2);
        this.f6242c = this.f6243d;
        this.f6243d = this.f6244e;
        this.f6244e = this.f6245f;
        int i3 = this.f6246v;
        this.f6245f = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.f6246v = i4;
        int i5 = this.f6247w + 362437;
        this.f6247w = i5;
        return i4 + i5;
    }
}
