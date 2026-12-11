package p000;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bh5 extends y85 {

    /* JADX INFO: renamed from: d */
    public final byte[] f1544d;

    /* JADX INFO: renamed from: e */
    public final int f1545e;

    /* JADX INFO: renamed from: f */
    public int f1546f;

    /* JADX INFO: renamed from: g */
    public int f1547g;

    /* JADX INFO: renamed from: h */
    public final int f1548h;

    /* JADX INFO: renamed from: i */
    public int f1549i;

    /* JADX INFO: renamed from: j */
    public int f1550j = Integer.MAX_VALUE;

    public bh5(byte[] bArr, int i, int i2) {
        this.f1544d = bArr;
        int i3 = i2 + i;
        this.f1545e = i3;
        this.f1546f = i3;
        this.f1547g = i;
        this.f1548h = i;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: A */
    public final int mo1466A() {
        return m1486k0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: C */
    public final int mo1467C() {
        return m1482g0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: E */
    public final int mo1468E() {
        int iM1488l0 = m1488l0();
        return (-(iM1488l0 & 1)) ^ (iM1488l0 >>> 1);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: F */
    public final int mo1469F() throws th5 {
        if (mo1479b0()) {
            this.f1549i = 0;
            return 0;
        }
        int iM1488l0 = m1488l0();
        this.f1549i = iM1488l0;
        if ((iM1488l0 >>> 3) != 0) {
            return iM1488l0;
        }
        throw th5.m10041b();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: H */
    public final int mo1470H() {
        return m1488l0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: I */
    public final long mo1471I() {
        return m1483h0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: K */
    public final long mo1472K() {
        return m1484i0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: N */
    public final long mo1473N() {
        return m1483h0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: P */
    public final long mo1474P() {
        return y85.m11537n(m1484i0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: S */
    public final long mo1475S() {
        return m1484i0();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    @Override // p000.y85
    /* JADX INFO: renamed from: U */
    public final ah5 mo1476U() throws th5 {
        byte[] bArrCopyOfRange;
        int iM1488l0 = m1488l0();
        byte[] bArr = this.f1544d;
        if (iM1488l0 > 0) {
            int i = this.f1546f;
            int i2 = this.f1547g;
            if (iM1488l0 <= i - i2) {
                ah5 ah5VarM11295i = xg5.m11295i(bArr, i2, iM1488l0);
                this.f1547g += iM1488l0;
                return ah5VarM11295i;
            }
        }
        if (iM1488l0 == 0) {
            return xg5.f18961b;
        }
        if (iM1488l0 > 0) {
            int i3 = this.f1546f;
            int i4 = this.f1547g;
            if (iM1488l0 <= i3 - i4) {
                int i5 = iM1488l0 + i4;
                this.f1547g = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iM1488l0 <= 0) {
                    throw th5.m10046g();
                }
                if (iM1488l0 == 0) {
                    throw th5.m10044e();
                }
                bArrCopyOfRange = oh5.f11836a;
            }
        } else {
            if (iM1488l0 <= 0) {
                throw th5.m10046g();
            }
            if (iM1488l0 == 0) {
                throw th5.m10044e();
            }
            bArrCopyOfRange = oh5.f11836a;
        }
        ah5 ah5Var = xg5.f18961b;
        return bArrCopyOfRange.length == 0 ? xg5.f18961b : new ah5(bArrCopyOfRange);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: W */
    public final String mo1477W() throws th5 {
        int iM1488l0 = m1488l0();
        if (iM1488l0 > 0) {
            int i = this.f1546f;
            int i2 = this.f1547g;
            if (iM1488l0 <= i - i2) {
                String str = new String(this.f1544d, i2, iM1488l0, StandardCharsets.UTF_8);
                this.f1547g += iM1488l0;
                return str;
            }
        }
        if (iM1488l0 == 0) {
            return "";
        }
        if (iM1488l0 < 0) {
            throw th5.m10044e();
        }
        throw th5.m10046g();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: Y */
    public final String mo1478Y() throws th5 {
        int iM1488l0 = m1488l0();
        if (iM1488l0 > 0) {
            int i = this.f1546f;
            int i2 = this.f1547g;
            if (iM1488l0 <= i - i2) {
                String strM4201P = gk5.m4201P(this.f1544d, i2, iM1488l0);
                this.f1547g += iM1488l0;
                return strM4201P;
            }
        }
        if (iM1488l0 == 0) {
            return "";
        }
        if (iM1488l0 <= 0) {
            throw th5.m10044e();
        }
        throw th5.m10046g();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: b0 */
    public final boolean mo1479b0() {
        return this.f1547g == this.f1546f;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: d0 */
    public final boolean mo1480d0() {
        return m1484i0() != 0;
    }

    /* JADX INFO: renamed from: f0 */
    public final int m1481f0() {
        int i;
        int i2 = this.f1547g;
        int i3 = this.f1546f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f1544d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f1547g = i4;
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
                this.f1547g = i5;
                return i;
            }
        }
        return (int) m1485j0();
    }

    /* JADX INFO: renamed from: g0 */
    public final int m1482g0() throws th5 {
        int i = this.f1547g;
        if (this.f1546f - i < 4) {
            throw th5.m10046g();
        }
        this.f1547g = i + 4;
        byte[] bArr = this.f1544d;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: h0 */
    public final long m1483h0() throws th5 {
        int i = this.f1547g;
        if (this.f1546f - i < 8) {
            throw th5.m10046g();
        }
        this.f1547g = i + 8;
        byte[] bArr = this.f1544d;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: i0 */
    public final long m1484i0() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f1547g;
        int i2 = this.f1546f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f1544d;
            byte b = bArr[i];
            if (b >= 0) {
                this.f1547g = i3;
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
                                j2 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            j6 = j7 ^ (((long) bArr[i8]) << 56);
                                            if (j6 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                int i10 = i + 10;
                                                long j8 = (((long) bArr[i4]) << 63) ^ j6;
                                                if (j8 >= 0) {
                                                    j = j8 ^ (-9151873028817141888L);
                                                    i4 = i10;
                                                }
                                            }
                                        }
                                    }
                                }
                                j4 = j3 ^ j7;
                            }
                            j = j2 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.f1547g = i4;
                return j;
            }
        }
        return m1485j0();
    }

    /* JADX INFO: renamed from: j0 */
    public final long m1485j0() throws th5 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f1547g;
            if (i2 == this.f1546f) {
                throw th5.m10046g();
            }
            this.f1547g = i2 + 1;
            byte b = this.f1544d[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw th5.m10043d();
    }

    /* JADX INFO: renamed from: k0 */
    public final int m1486k0() {
        return m1481f0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: l */
    public final double mo1487l() {
        return Double.longBitsToDouble(m1483h0());
    }

    /* JADX INFO: renamed from: l0 */
    public final int m1488l0() {
        return m1481f0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: p */
    public final float mo1489p() {
        return Float.intBitsToFloat(m1482g0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: q */
    public final int mo1490q(int i) throws th5 {
        if (i < 0) {
            throw th5.m10044e();
        }
        int i2 = this.f1547g;
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
            if (i > Integer.MAX_VALUE - (i2 - this.f1548h)) {
                throw new th5("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
        }
        int i4 = this.f1550j;
        if (i3 > i4) {
            throw th5.m10046g();
        }
        this.f1550j = i3;
        int i5 = this.f1545e;
        if (i3 <= i5) {
            this.f1546f = i3;
            return i4;
        }
        this.f1546f = i5;
        return i4;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: s */
    public final int mo1491s() {
        return this.f1547g - this.f1548h;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: t */
    public final void mo1492t(int i) throws th5 {
        if (this.f1549i != i) {
            throw new th5("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: w */
    public final int mo1493w() {
        return m1486k0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: x */
    public final void mo1494x(int i) {
        this.f1550j = i;
        int i2 = this.f1545e;
        if (i <= i2) {
            this.f1546f = i;
        } else {
            this.f1546f = i2;
        }
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: z */
    public final int mo1495z() {
        return m1482g0();
    }
}
