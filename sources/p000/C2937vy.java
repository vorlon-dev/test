package p000;

/* JADX INFO: renamed from: vy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2937vy {

    /* JADX INFO: renamed from: a */
    public int[] f17954a;

    /* JADX INFO: renamed from: b */
    public int f17955b;

    /* JADX INFO: renamed from: c */
    public int f17956c;

    /* JADX INFO: renamed from: d */
    public int f17957d;

    public C2937vy() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f17957d = iHighestOneBit - 1;
        this.f17954a = new int[iHighestOneBit];
    }

    /* JADX INFO: renamed from: a */
    public final void m10786a(int i) {
        int[] iArr = this.f17954a;
        int i2 = this.f17956c;
        iArr[i2] = i;
        int i3 = this.f17957d & (i2 + 1);
        this.f17956c = i3;
        int i4 = this.f17955b;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                gu0.m4315f("Max array capacity exceeded");
                return;
            }
            int[] iArr2 = new int[i6];
            AbstractC2606oe.m8086h(0, i4, length, iArr, iArr2);
            AbstractC2606oe.m8086h(i5, 0, this.f17955b, this.f17954a, iArr2);
            this.f17954a = iArr2;
            this.f17955b = 0;
            this.f17956c = length;
            this.f17957d = i6 - 1;
        }
    }
}
