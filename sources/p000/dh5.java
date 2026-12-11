package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dh5 extends xj0 {

    /* JADX INFO: renamed from: b */
    public final byte[] f3691b;

    /* JADX INFO: renamed from: c */
    public final int f3692c;

    /* JADX INFO: renamed from: d */
    public int f3693d;

    public dh5(byte[] bArr, int i) {
        if (((bArr.length - i) | i) < 0) {
            Locale locale = Locale.US;
            C0522cg.m1952l(n32.m7628d(bArr.length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.f3691b = bArr;
        this.f3693d = 0;
        this.f3692c = i;
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: D */
    public final void mo3090D(int i) throws b10 {
        int i2 = this.f3693d;
        int i3 = i & (-128);
        byte[] bArr = this.f3691b;
        try {
            if (i3 == 0) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) i;
                this.f3693d = i4;
                return;
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i | 128);
            int i6 = i >>> 7;
            try {
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.f3693d = i7;
                    return;
                }
                int i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | 128);
                    int i9 = i >>> 14;
                    if ((i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[i8] = (byte) i9;
                        this.f3693d = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[i8] = (byte) (i9 | 128);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.f3693d = i13;
                            return;
                        } else {
                            i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | 128);
                            int i14 = i2 + 5;
                            bArr[i8] = (byte) (i >>> 28);
                            this.f3693d = i14;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        e = e;
                        i3 = i11;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i3 = i8;
                }
                throw new b10(i3, this.f3692c, 1, e);
            } catch (IndexOutOfBoundsException e3) {
                i3 = i;
                e = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            e = e4;
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: E */
    public final void mo3091E(int i, int i2) throws b10 {
        mo3090D((i << 3) | i2);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: J */
    public final void mo3092J(int i, int i2) throws b10 {
        mo3091E(i, 0);
        mo3090D(i2);
    }

    /* JADX INFO: renamed from: P */
    public final int m3093P() {
        return this.f3692c - this.f3693d;
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: l */
    public final void mo3094l(byte b) throws b10 {
        int i = this.f3693d;
        try {
            int i2 = i + 1;
            try {
                this.f3691b[i] = b;
                this.f3693d = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new b10(i, this.f3692c, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: m */
    public final void mo3095m(int i) throws b10 {
        int i2 = this.f3693d;
        try {
            byte[] bArr = this.f3691b;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = i >> 24;
            this.f3693d = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new b10(i2, this.f3692c, 4, e);
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: n */
    public final void mo3096n(int i, int i2) throws b10 {
        mo3091E(i, 5);
        mo3095m(i2);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: o */
    public final void mo3097o(int i, long j) throws b10 {
        mo3091E(i, 1);
        mo3101s(j);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: p */
    public final void mo3098p(int i, String str) throws b10 {
        mo3091E(i, 2);
        int i2 = this.f3693d;
        try {
            int iM11316H = xj0.m11316H(str.length() * 3);
            int iM11316H2 = xj0.m11316H(str.length());
            byte[] bArr = this.f3691b;
            if (iM11316H2 != iM11316H) {
                mo3090D(gk5.m4196K(str));
                int i3 = this.f3693d;
                this.f3693d = gk5.m4197L(str, bArr, i3, bArr.length - i3);
            } else {
                int i4 = i2 + iM11316H2;
                this.f3693d = i4;
                int iM4197L = gk5.m4197L(str, bArr, i4, bArr.length - i4);
                this.f3693d = i2;
                mo3090D((iM4197L - i2) - iM11316H2);
                this.f3693d = iM4197L;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new b10(e);
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: q */
    public final void mo3099q(int i, xg5 xg5Var) throws b10 {
        mo3091E(i, 2);
        mo3090D(xg5Var.mo372b());
        xg5Var.mo376j(this);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: r */
    public final void mo3100r(int i, boolean z) throws b10 {
        mo3091E(i, 0);
        mo3094l(z ? (byte) 1 : (byte) 0);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: s */
    public final void mo3101s(long j) throws b10 {
        int i = this.f3693d;
        try {
            byte[] bArr = this.f3691b;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f3693d = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new b10(i, this.f3692c, 8, e);
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: u */
    public final void mo3102u(byte[] bArr, int i, int i2) throws b10 {
        try {
            System.arraycopy(bArr, i, this.f3691b, this.f3693d, i2);
            this.f3693d += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new b10(this.f3693d, this.f3692c, i2, e);
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: w */
    public final void mo3103w(int i) throws b10 {
        if (i >= 0) {
            mo3090D(i);
            return;
        }
        long j = i;
        int i2 = this.f3693d;
        try {
            byte[] bArr = this.f3691b;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i2 + 2;
                try {
                    bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                    int i5 = i2 + 3;
                    bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                    i4 = i2 + 4;
                    bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                    int i6 = i2 + 5;
                    bArr[i4] = (byte) (((int) (j >>> 28)) | 128);
                    int i7 = i2 + 6;
                    try {
                        bArr[i6] = -1;
                        int i8 = i2 + 7;
                        bArr[i7] = -1;
                        i7 = i2 + 8;
                        bArr[i8] = -1;
                        i3 = i2 + 9;
                        bArr[i7] = -1;
                        i2 += 10;
                        bArr[i3] = 1;
                        this.f3693d = i2;
                    } catch (IndexOutOfBoundsException e) {
                        int i9 = i7;
                        e = e;
                        i2 = i9;
                        throw new b10(i2, this.f3692c, 10, e);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                e = e3;
                i2 = i3;
            }
        } catch (IndexOutOfBoundsException e4) {
            e = e4;
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: x */
    public final void mo3104x(int i, int i2) throws b10 {
        mo3091E(i, 0);
        mo3103w(i2);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: y */
    public final void mo3105y(int i, long j) throws b10 {
        mo3091E(i, 0);
        mo3106z(j);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: z */
    public final void mo3106z(long j) throws b10 {
        int i = this.f3693d;
        long j2 = j & (-128);
        byte[] bArr = this.f3691b;
        try {
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.f3693d = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            long j3 = j >>> 7;
            if ((j3 & (-128)) == 0) {
                bArr[i + 1] = (byte) j3;
                this.f3693d = i + 2;
                return;
            }
            bArr[i + 1] = (byte) (((int) j3) | 128);
            long j4 = j >>> 14;
            if ((j4 & (-128)) == 0) {
                bArr[i + 2] = (byte) j4;
                this.f3693d = i + 3;
                return;
            }
            bArr[i + 2] = (byte) (((int) j4) | 128);
            long j5 = j >>> 21;
            if ((j5 & (-128)) == 0) {
                bArr[i + 3] = (byte) j5;
                this.f3693d = i + 4;
                return;
            }
            bArr[i + 3] = (byte) (((int) j5) | 128);
            long j6 = j >>> 28;
            if ((j6 & (-128)) == 0) {
                bArr[i + 4] = (byte) j6;
                this.f3693d = i + 5;
                return;
            }
            bArr[i + 4] = (byte) (((int) j6) | 128);
            long j7 = j >>> 35;
            if ((j7 & (-128)) == 0) {
                bArr[i + 5] = (byte) j7;
                this.f3693d = i + 6;
                return;
            }
            bArr[i + 5] = (byte) (((int) j7) | 128);
            long j8 = j >>> 42;
            if ((j8 & (-128)) == 0) {
                bArr[i + 6] = (byte) j8;
                this.f3693d = i + 7;
                return;
            }
            bArr[i + 6] = (byte) (((int) j8) | 128);
            long j9 = j >>> 49;
            if ((j9 & (-128)) == 0) {
                bArr[i + 7] = (byte) j9;
                this.f3693d = i + 8;
                return;
            }
            bArr[i + 7] = (byte) (((int) j9) | 128);
            long j10 = j >>> 56;
            if (((-128) & j10) == 0) {
                bArr[i + 8] = (byte) j10;
                this.f3693d = i + 9;
            } else {
                bArr[i + 8] = (byte) (((int) j10) | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.f3693d = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new b10(i, this.f3692c, 1, e);
        }
    }
}
