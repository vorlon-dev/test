package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y00 extends AbstractC2439kx {

    /* JADX INFO: renamed from: d */
    public final byte[] f19306d;

    /* JADX INFO: renamed from: e */
    public int f19307e;

    /* JADX INFO: renamed from: f */
    public int f19308f;

    /* JADX INFO: renamed from: g */
    public int f19309g;

    /* JADX INFO: renamed from: h */
    public final int f19310h;

    /* JADX INFO: renamed from: i */
    public int f19311i;

    /* JADX INFO: renamed from: j */
    public int f19312j;

    public y00(byte[] bArr, int i, int i2, boolean z) {
        super(1);
        this.f19312j = Integer.MAX_VALUE;
        this.f19306d = bArr;
        this.f19307e = i2 + i;
        this.f19309g = i;
        this.f19310h = i;
    }

    /* JADX INFO: renamed from: G */
    public final int m11447G() throws yz1 {
        int i = this.f19309g;
        if (this.f19307e - i < 4) {
            throw yz1.m11819e();
        }
        this.f19309g = i + 4;
        byte[] bArr = this.f19306d;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: H */
    public final long m11448H() throws yz1 {
        int i = this.f19309g;
        if (this.f19307e - i < 8) {
            throw yz1.m11819e();
        }
        this.f19309g = i + 8;
        byte[] bArr = this.f19306d;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: I */
    public final int m11449I() {
        int i;
        int i2 = this.f19309g;
        int i3 = this.f19307e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f19306d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f19309g = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.f19309g = i5;
                return i;
            }
        }
        return (int) m11451K();
    }

    /* JADX INFO: renamed from: J */
    public final long m11450J() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f19309g;
        int i2 = this.f19307e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f19306d;
            byte b = bArr[i];
            if (b >= 0) {
                this.f19309g = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (((long) bArr[i8]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.f19309g = i4;
                return j;
            }
        }
        return m11451K();
    }

    /* JADX INFO: renamed from: K */
    public final long m11451K() throws yz1 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f19309g;
            if (i2 == this.f19307e) {
                throw yz1.m11819e();
            }
            this.f19309g = i2 + 1;
            byte b = this.f19306d[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw yz1.m11817c();
    }

    /* JADX INFO: renamed from: L */
    public final void m11452L() {
        int i = this.f19307e + this.f19308f;
        this.f19307e = i;
        int i2 = i - this.f19310h;
        int i3 = this.f19312j;
        if (i2 <= i3) {
            this.f19308f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f19308f = i4;
        this.f19307e = i - i4;
    }

    /* JADX INFO: renamed from: M */
    public final void m11453M(int i) throws yz1 {
        if (i >= 0) {
            int i2 = this.f19307e;
            int i3 = this.f19309g;
            if (i <= i2 - i3) {
                this.f19309g = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw yz1.m11819e();
        }
        throw yz1.m11818d();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: a */
    public final void mo6947a(int i) throws yz1 {
        if (this.f19311i != i) {
            throw new yz1("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: b */
    public final int mo6948b() {
        return this.f19309g - this.f19310h;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: c */
    public final boolean mo6949c() {
        return this.f19309g == this.f19307e;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: d */
    public final void mo6950d(int i) {
        this.f19312j = i;
        m11452L();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: e */
    public final int mo6951e(int i) {
        if (i < 0) {
            throw yz1.m11818d();
        }
        int iMo6948b = mo6948b() + i;
        if (iMo6948b < 0) {
            throw new yz1("Failed to parse the message.");
        }
        int i2 = this.f19312j;
        if (iMo6948b > i2) {
            throw yz1.m11819e();
        }
        this.f19312j = iMo6948b;
        m11452L();
        return i2;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: f */
    public final boolean mo6952f() {
        return m11450J() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: g */
    public final C1454fu mo6953g() throws yz1 {
        byte[] bArrCopyOfRange;
        int iM11449I = m11449I();
        byte[] bArr = this.f19306d;
        if (iM11449I > 0) {
            int i = this.f19307e;
            int i2 = this.f19309g;
            if (iM11449I <= i - i2) {
                C1454fu c1454fuM3894c = C1454fu.m3894c(bArr, i2, iM11449I);
                this.f19309g += iM11449I;
                return c1454fuM3894c;
            }
        }
        if (iM11449I == 0) {
            return C1454fu.f5401c;
        }
        if (iM11449I > 0) {
            int i3 = this.f19307e;
            int i4 = this.f19309g;
            if (iM11449I <= i3 - i4) {
                int i5 = iM11449I + i4;
                this.f19309g = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iM11449I <= 0) {
                    throw yz1.m11819e();
                }
                if (iM11449I == 0) {
                    throw yz1.m11818d();
                }
                bArrCopyOfRange = ly1.f10267b;
            }
        } else {
            if (iM11449I <= 0) {
                throw yz1.m11819e();
            }
            if (iM11449I == 0) {
                throw yz1.m11818d();
            }
            bArrCopyOfRange = ly1.f10267b;
        }
        C1454fu c1454fu = C1454fu.f5401c;
        return new C1454fu(bArrCopyOfRange);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: h */
    public final double mo6954h() {
        return Double.longBitsToDouble(m11448H());
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: i */
    public final int mo6955i() {
        return m11449I();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: j */
    public final int mo6956j() {
        return m11447G();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: k */
    public final long mo6957k() {
        return m11448H();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: l */
    public final float mo6958l() {
        return Float.intBitsToFloat(m11447G());
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: m */
    public final int mo6959m() {
        return m11449I();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: n */
    public final long mo6960n() {
        return m11450J();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: o */
    public final int mo6961o() {
        return m11447G();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: p */
    public final long mo6962p() {
        return m11448H();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: q */
    public final int mo6963q() {
        int iM11449I = m11449I();
        return (-(iM11449I & 1)) ^ (iM11449I >>> 1);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: r */
    public final long mo6964r() {
        long jM11450J = m11450J();
        return (-(jM11450J & 1)) ^ (jM11450J >>> 1);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: s */
    public final String mo6965s() throws yz1 {
        int iM11449I = m11449I();
        if (iM11449I > 0) {
            int i = this.f19307e;
            int i2 = this.f19309g;
            if (iM11449I <= i - i2) {
                String str = new String(this.f19306d, i2, iM11449I, ly1.f10266a);
                this.f19309g += iM11449I;
                return str;
            }
        }
        if (iM11449I == 0) {
            return "";
        }
        if (iM11449I < 0) {
            throw yz1.m11818d();
        }
        throw yz1.m11819e();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: t */
    public final String mo6966t() throws yz1 {
        int iM11449I = m11449I();
        if (iM11449I > 0) {
            int i = this.f19307e;
            int i2 = this.f19309g;
            if (iM11449I <= i - i2) {
                String strMo1207i = cq4.f3208a.mo1207i(this.f19306d, i2, iM11449I);
                this.f19309g += iM11449I;
                return strMo1207i;
            }
        }
        if (iM11449I == 0) {
            return "";
        }
        if (iM11449I <= 0) {
            throw yz1.m11818d();
        }
        throw yz1.m11819e();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: u */
    public final int mo6967u() throws yz1 {
        if (mo6949c()) {
            this.f19311i = 0;
            return 0;
        }
        int iM11449I = m11449I();
        this.f19311i = iM11449I;
        if ((iM11449I >>> 3) != 0) {
            return iM11449I;
        }
        throw new yz1("Protocol message contained an invalid tag (zero).");
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: v */
    public final int mo6968v() {
        return m11449I();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: w */
    public final long mo6969w() {
        return m11450J();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: y */
    public final boolean mo6971y(int i) throws yz1 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m11453M(8);
                return true;
            }
            if (i2 == 2) {
                m11453M(m11449I());
                return true;
            }
            if (i2 == 3) {
                m6972z();
                mo6947a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw yz1.m11816b();
            }
            m11453M(4);
            return true;
        }
        int i4 = this.f19307e - this.f19309g;
        byte[] bArr = this.f19306d;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f19309g;
                this.f19309g = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw yz1.m11817c();
        }
        while (i3 < 10) {
            int i6 = this.f19309g;
            if (i6 == this.f19307e) {
                throw yz1.m11819e();
            }
            this.f19309g = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw yz1.m11817c();
        return true;
    }
}
