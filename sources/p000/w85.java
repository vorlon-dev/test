package p000;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w85 extends y85 {

    /* JADX INFO: renamed from: d */
    public final byte[] f18151d;

    /* JADX INFO: renamed from: f */
    public int f18153f;

    /* JADX INFO: renamed from: h */
    public int f18155h;

    /* JADX INFO: renamed from: i */
    public int f18156i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e */
    public int f18152e = 0;

    /* JADX INFO: renamed from: g */
    public int f18154g = 0;

    public /* synthetic */ w85(byte[] bArr) {
        this.f18151d = bArr;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: B */
    public final long mo10855B() {
        return mo10875e0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: D */
    public final long mo10856D() {
        return mo10875e0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: E */
    public final int mo1468E() {
        return m10882j0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: G */
    public final long mo10857G() {
        return m10880h0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: H */
    public final int mo1470H() {
        return m10879g0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: J */
    public final boolean mo10858J() {
        return mo10875e0() != 0;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: L */
    public final String mo10859L() throws pa5 {
        int iM10882j0 = m10882j0();
        if (iM10882j0 > 0) {
            int i = this.f18152e;
            int i2 = this.f18154g;
            if (iM10882j0 <= i - i2) {
                String str = new String(this.f18151d, i2, iM10882j0, StandardCharsets.UTF_8);
                this.f18154g += iM10882j0;
                return str;
            }
        }
        if (iM10882j0 == 0) {
            return "";
        }
        if (iM10882j0 < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: M */
    public final String mo10860M() throws pa5 {
        int iM10882j0 = m10882j0();
        if (iM10882j0 > 0) {
            int i = this.f18152e;
            int i2 = this.f18154g;
            if (iM10882j0 <= i - i2) {
                String strM9497d = rc5.m9497d(this.f18151d, i2, iM10882j0);
                this.f18154g += iM10882j0;
                return strM9497d;
            }
        }
        if (iM10882j0 == 0) {
            return "";
        }
        if (iM10882j0 <= 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: O */
    public final u85 mo10861O() throws pa5 {
        int iM10882j0 = m10882j0();
        if (iM10882j0 > 0) {
            int i = this.f18152e;
            int i2 = this.f18154g;
            if (iM10882j0 <= i - i2) {
                u85 u85VarM10619i = v85.m10619i(this.f18151d, i2, iM10882j0);
                this.f18154g += iM10882j0;
                return u85VarM10619i;
            }
        }
        if (iM10882j0 == 0) {
            return v85.f17534b;
        }
        byte[] bArrM10881i0 = m10881i0(iM10882j0);
        u85 u85Var = v85.f17534b;
        return bArrM10881i0.length == 0 ? v85.f17534b : new u85(bArrM10881i0);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: Q */
    public final byte[] mo10862Q() {
        return m10881i0(m10882j0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: R */
    public final int mo10863R() {
        return m10882j0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: T */
    public final int mo10864T() {
        return m10882j0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: V */
    public final int mo10865V() {
        return m10879g0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: X */
    public final long mo10866X() {
        return m10880h0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: Z */
    public final int mo10867Z() {
        return y85.m11535j(m10882j0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: a */
    public final int mo10868a(int i) {
        if (i < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = i + this.f18154g;
        if (i2 < 0) {
            nl5.m7799g("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i3 = this.f18156i;
        if (i2 > i3) {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f18156i = i2;
        int i4 = this.f18152e + this.f18153f;
        this.f18152e = i4;
        if (i4 <= i2) {
            this.f18153f = 0;
            return i3;
        }
        int i5 = i4 - i2;
        this.f18153f = i5;
        this.f18152e = i4 - i5;
        return i3;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: a0 */
    public final long mo10869a0() {
        return y85.m11536k(mo10875e0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: b */
    public final void mo10870b(int i) {
        this.f18156i = i;
        int i2 = this.f18152e + this.f18153f;
        this.f18152e = i2;
        if (i2 <= i) {
            this.f18153f = 0;
            return;
        }
        int i3 = i2 - i;
        this.f18153f = i3;
        this.f18152e = i2 - i3;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: c */
    public final int mo10871c() {
        int i = this.f18156i;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.f18154g;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: c0 */
    public final int mo10872c0() {
        return m10882j0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: d */
    public final boolean mo10873d() {
        return this.f18154g == this.f18152e;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: e */
    public final int mo10874e() {
        return this.f18154g;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: e0 */
    public final long mo10875e0() {
        long j;
        long j2;
        long j3;
        int i = this.f18154g;
        int i2 = this.f18152e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f18151d;
            byte b = bArr[i];
            if (b >= 0) {
                this.f18154g = i3;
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
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            long j4 = (-2080896) ^ i9;
                            i4 = i8;
                            j = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = ((long) i9) ^ (((long) bArr[i8]) << 28);
                            if (j5 >= 0) {
                                j2 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j6 = j5 ^ (((long) bArr[i6]) << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i6 = i + 7;
                                    j5 = j6 ^ (((long) bArr[i10]) << 42);
                                    if (j5 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j6 = j5 ^ (((long) bArr[i6]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i6 = i + 9;
                                            j5 = j6 ^ (((long) bArr[i10]) << 56);
                                            if (j5 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                int i11 = i + 10;
                                                long j7 = j5 ^ (((long) bArr[i6]) << 63);
                                                if (j7 >= 0) {
                                                    j = j7 ^ (-9151873028817141888L);
                                                    i4 = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                j = j6 ^ j3;
                                i4 = i10;
                            }
                            j = j5 ^ j2;
                        }
                    }
                    i4 = i6;
                }
                this.f18154g = i4;
                return j;
            }
        }
        return m10877f0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: f */
    public final int mo10876f(byte[] bArr, int i, int i2) {
        if ((bArr.length - i) - i2 < 0 || (i | i2) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int iMin = Math.min(i2, this.f18152e - this.f18154g);
        if (iMin == 0) {
            return -1;
        }
        System.arraycopy(this.f18151d, this.f18154g, bArr, i, iMin);
        this.f18154g += iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: f0 */
    public final long m10877f0() throws pa5 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f18154g;
            if (i2 == this.f18152e) {
                nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            this.f18154g = i2 + 1;
            byte b = this.f18151d[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        nl5.m7799g("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: g */
    public final void mo10878g(int i) throws pa5 {
        if (i >= 0) {
            int i2 = this.f18152e;
            int i3 = this.f18154g;
            if (i <= i2 - i3) {
                this.f18154g = i3 + i;
                return;
            }
        }
        if (i < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final int m10879g0() throws pa5 {
        int i = this.f18154g;
        if (this.f18152e - i < 4) {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f18154g = i + 4;
        byte[] bArr = this.f18151d;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: h0 */
    public final long m10880h0() throws pa5 {
        int i = this.f18154g;
        if (this.f18152e - i < 8) {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        this.f18154g = i + 8;
        byte[] bArr = this.f18151d;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        return ((((long) bArr[i + 7]) & 255) << 56) | j2 | (j & 255) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* JADX INFO: renamed from: i0 */
    public final byte[] m10881i0(int i) throws pa5 {
        if (i > 0) {
            int i2 = this.f18152e;
            int i3 = this.f18154g;
            if (i <= i2 - i3) {
                int i4 = i + i3;
                this.f18154g = i4;
                return Arrays.copyOfRange(this.f18151d, i3, i4);
            }
        }
        if (i > 0) {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        if (i == 0) {
            return ka5.f9056a;
        }
        nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final int m10882j0() {
        int i;
        int i2 = this.f18154g;
        int i3 = this.f18152e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f18151d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f18154g = i4;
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
                this.f18154g = i5;
                return i;
            }
        }
        return (int) m10877f0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: m */
    public final int mo10883m() throws pa5 {
        if (mo10873d()) {
            this.f18155h = 0;
            return 0;
        }
        int iM10882j0 = m10882j0();
        this.f18155h = iM10882j0;
        if ((iM10882j0 >>> 3) != 0) {
            return iM10882j0;
        }
        nl5.m7799g("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: r */
    public final void mo10884r(int i) throws pa5 {
        if (this.f18155h == i) {
            return;
        }
        nl5.m7799g("Protocol message end-group tag did not match expected tag.");
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: u */
    public final boolean mo10885u(int i) throws pa5 {
        int i2 = i & 7;
        if (i2 != 0) {
            if (i2 == 1) {
                mo10878g(8);
                return true;
            }
            if (i2 == 2) {
                mo10878g(m10882j0());
                return true;
            }
            if (i2 == 3) {
                m11539i();
                mo10884r(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.f19480b == 0) {
                    mo10884r(0);
                }
                return false;
            }
            if (i2 == 5) {
                mo10878g(4);
                return true;
            }
            a34.m130c();
            return false;
        }
        int i3 = this.f18152e - this.f18154g;
        byte[] bArr = this.f18151d;
        if (i3 >= 10) {
            for (int i4 = 0; i4 < 10; i4++) {
                int i5 = this.f18154g;
                this.f18154g = i5 + 1;
                if (bArr[i5] < 0) {
                }
            }
            nl5.m7799g("CodedInputStream encountered a malformed varint.");
            return false;
        }
        for (int i6 = 0; i6 < 10; i6++) {
            int i7 = this.f18154g;
            if (i7 == this.f18152e) {
                nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return false;
            }
            this.f18154g = i7 + 1;
            if (bArr[i7] < 0) {
            }
        }
        nl5.m7799g("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: v */
    public final double mo10886v() {
        return Double.longBitsToDouble(m10880h0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: y */
    public final float mo10887y() {
        return Float.intBitsToFloat(m10879g0());
    }
}
