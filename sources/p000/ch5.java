package p000;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ch5 extends y85 {

    /* JADX INFO: renamed from: d */
    public final ByteArrayInputStream f2253d;

    /* JADX INFO: renamed from: e */
    public final byte[] f2254e;

    /* JADX INFO: renamed from: f */
    public int f2255f;

    /* JADX INFO: renamed from: g */
    public int f2256g;

    /* JADX INFO: renamed from: h */
    public int f2257h;

    /* JADX INFO: renamed from: i */
    public int f2258i;

    /* JADX INFO: renamed from: j */
    public int f2259j;

    /* JADX INFO: renamed from: k */
    public int f2260k = Integer.MAX_VALUE;

    public ch5(ByteArrayInputStream byteArrayInputStream) {
        byte[] bArr = oh5.f11836a;
        this.f2253d = byteArrayInputStream;
        this.f2254e = new byte[4096];
        this.f2255f = 0;
        this.f2257h = 0;
        this.f2259j = 0;
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m1957f0(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: A */
    public final int mo1466A() {
        return m1959h0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: C */
    public final int mo1467C() {
        return m1969r0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: E */
    public final int mo1468E() {
        int iM1959h0 = m1959h0();
        return (-(iM1959h0 & 1)) ^ (iM1959h0 >>> 1);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: F */
    public final int mo1469F() throws th5 {
        if (mo1479b0()) {
            this.f2258i = 0;
            return 0;
        }
        int iM1959h0 = m1959h0();
        this.f2258i = iM1959h0;
        if ((iM1959h0 >>> 3) != 0) {
            return iM1959h0;
        }
        throw th5.m10041b();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: H */
    public final int mo1470H() {
        return m1959h0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: I */
    public final long mo1471I() {
        return m1960i0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: K */
    public final long mo1472K() {
        return m1961j0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: N */
    public final long mo1473N() {
        return m1960i0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: P */
    public final long mo1474P() {
        return y85.m11537n(m1961j0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: S */
    public final long mo1475S() {
        return m1961j0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: U */
    public final ah5 mo1476U() throws IOException {
        int iM1959h0 = m1959h0();
        int i = this.f2255f;
        int i2 = this.f2257h;
        int i3 = i - i2;
        byte[] bArr = this.f2254e;
        if (iM1959h0 <= i3 && iM1959h0 > 0) {
            ah5 ah5VarM11295i = xg5.m11295i(bArr, i2, iM1959h0);
            this.f2257h += iM1959h0;
            return ah5VarM11295i;
        }
        if (iM1959h0 == 0) {
            return xg5.f18961b;
        }
        if (iM1959h0 < 0) {
            throw th5.m10044e();
        }
        byte[] bArrM1967p0 = m1967p0(iM1959h0);
        if (bArrM1967p0 != null) {
            return xg5.m11295i(bArrM1967p0, 0, bArrM1967p0.length);
        }
        int i4 = this.f2257h;
        int i5 = this.f2255f;
        int length = i5 - i4;
        this.f2259j += i5;
        this.f2257h = 0;
        this.f2255f = 0;
        ArrayList<byte[]> arrayListM1963l0 = m1963l0(iM1959h0 - length);
        byte[] bArr2 = new byte[iM1959h0];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        for (byte[] bArr3 : arrayListM1963l0) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        try {
            ah5 ah5Var = xg5.f18961b;
            return iM1959h0 == 0 ? xg5.f18961b : new ah5(bArr2);
        } catch (th5 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: W */
    public final String mo1477W() throws th5 {
        int iM1959h0 = m1959h0();
        byte[] bArr = this.f2254e;
        if (iM1959h0 > 0) {
            int i = this.f2255f;
            int i2 = this.f2257h;
            if (iM1959h0 <= i - i2) {
                String str = new String(bArr, i2, iM1959h0, StandardCharsets.UTF_8);
                this.f2257h += iM1959h0;
                return str;
            }
        }
        if (iM1959h0 == 0) {
            return "";
        }
        if (iM1959h0 < 0) {
            throw th5.m10044e();
        }
        if (iM1959h0 > this.f2255f) {
            return new String(m1958g0(iM1959h0), StandardCharsets.UTF_8);
        }
        m1964m0(iM1959h0);
        String str2 = new String(bArr, this.f2257h, iM1959h0, StandardCharsets.UTF_8);
        this.f2257h += iM1959h0;
        return str2;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: Y */
    public final String mo1478Y() throws IOException {
        int iM1959h0 = m1959h0();
        int i = this.f2257h;
        int i2 = this.f2255f;
        int i3 = i2 - i;
        byte[] bArrM1958g0 = this.f2254e;
        if (iM1959h0 <= i3 && iM1959h0 > 0) {
            this.f2257h = i + iM1959h0;
        } else {
            if (iM1959h0 == 0) {
                return "";
            }
            if (iM1959h0 < 0) {
                throw th5.m10044e();
            }
            i = 0;
            if (iM1959h0 <= i2) {
                m1964m0(iM1959h0);
                this.f2257h = iM1959h0;
            } else {
                bArrM1958g0 = m1958g0(iM1959h0);
            }
        }
        return gk5.m4201P(bArrM1958g0, i, iM1959h0);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: b0 */
    public final boolean mo1479b0() {
        return this.f2257h == this.f2255f && !m1966o0(1);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: d0 */
    public final boolean mo1480d0() {
        return m1961j0() != 0;
    }

    /* JADX INFO: renamed from: g0 */
    public final byte[] m1958g0(int i) throws IOException {
        byte[] bArrM1967p0 = m1967p0(i);
        if (bArrM1967p0 != null) {
            return bArrM1967p0;
        }
        int i2 = this.f2257h;
        int i3 = this.f2255f;
        int length = i3 - i2;
        this.f2259j += i3;
        this.f2257h = 0;
        this.f2255f = 0;
        ArrayList<byte[]> arrayListM1963l0 = m1963l0(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f2254e, i2, bArr, 0, length);
        for (byte[] bArr2 : arrayListM1963l0) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: h0 */
    public final int m1959h0() {
        int i;
        int i2 = this.f2257h;
        int i3 = this.f2255f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f2254e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f2257h = i4;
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
                this.f2257h = i5;
                return i;
            }
        }
        return (int) m1968q0();
    }

    /* JADX INFO: renamed from: i0 */
    public final long m1960i0() throws th5 {
        int i = this.f2257h;
        if (this.f2255f - i < 8) {
            m1964m0(8);
            i = this.f2257h;
        }
        this.f2257h = i + 8;
        byte[] bArr = this.f2254e;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: j0 */
    public final long m1961j0() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f2257h;
        int i2 = this.f2255f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f2254e;
            byte b = bArr[i];
            if (b >= 0) {
                this.f2257h = i3;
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
                this.f2257h = i4;
                return j;
            }
        }
        return m1968q0();
    }

    /* JADX INFO: renamed from: k0 */
    public final void m1962k0() {
        int i = this.f2255f + this.f2256g;
        this.f2255f = i;
        int i2 = this.f2259j + i;
        int i3 = this.f2260k;
        if (i2 <= i3) {
            this.f2256g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f2256g = i4;
        this.f2255f = i - i4;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: l */
    public final double mo1487l() {
        return Double.longBitsToDouble(m1960i0());
    }

    /* JADX INFO: renamed from: l0 */
    public final ArrayList m1963l0(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.f2253d.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw th5.m10046g();
                    }
                    this.f2259j += i3;
                    i2 += i3;
                } catch (th5 e) {
                    e.f16119a = true;
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m1964m0(int i) throws th5 {
        if (m1966o0(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f2259j) - this.f2257h) {
            throw th5.m10046g();
        }
        throw new th5("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    /* JADX INFO: renamed from: n0 */
    public final void m1965n0(int i) throws th5 {
        ByteArrayInputStream byteArrayInputStream = this.f2253d;
        int i2 = this.f2255f;
        int i3 = this.f2257h;
        if (i <= i2 - i3 && i >= 0) {
            this.f2257h = i3 + i;
            return;
        }
        if (i < 0) {
            throw th5.m10044e();
        }
        int i4 = this.f2259j + i3;
        if (m1957f0(i4, i, Integer.MAX_VALUE)) {
            throw new th5("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m1957f0(i4, i, this.f2260k)) {
            int i5 = this.f2260k;
            if (i5 >= i4) {
                m1965n0(i5 - i4);
            }
            throw th5.m10046g();
        }
        int i6 = this.f2259j;
        int i7 = this.f2257h;
        this.f2259j = i6 + i7;
        int i8 = this.f2255f - i7;
        this.f2255f = 0;
        this.f2257h = 0;
        while (i8 < i) {
            long j = i - i8;
            try {
                try {
                    long jSkip = byteArrayInputStream.skip(j);
                    if (jSkip >= 0 && jSkip <= j) {
                        if (jSkip == 0) {
                            break;
                        } else {
                            i8 += (int) jSkip;
                        }
                    } else {
                        throw new IllegalStateException(String.valueOf(byteArrayInputStream.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                } catch (th5 e) {
                    e.f16119a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f2259j += i8;
                m1962k0();
                throw th;
            }
        }
        this.f2259j += i8;
        m1962k0();
        if (i8 >= i) {
            return;
        }
        int i9 = this.f2255f;
        int i10 = i9 - this.f2257h;
        this.f2257h = i9;
        m1964m0(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f2255f;
            if (i11 <= i12) {
                this.f2257h = i11;
                return;
            } else {
                i10 += i12;
                this.f2257h = i12;
                m1964m0(1);
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m1966o0(int i) throws IOException {
        ByteArrayInputStream byteArrayInputStream = this.f2253d;
        int i2 = this.f2257h;
        if (i2 + i <= this.f2255f) {
            C0522cg.m1953m(vc4.m10662o(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i3 = this.f2259j + i2;
        if (!m1957f0(i3, i, Integer.MAX_VALUE) && !m1957f0(i3, i, this.f2260k)) {
            int i4 = this.f2257h;
            byte[] bArr = this.f2254e;
            if (i4 > 0) {
                int i5 = this.f2255f;
                if (i5 > i4) {
                    System.arraycopy(bArr, i4, bArr, 0, i5 - i4);
                }
                this.f2259j += i4;
                this.f2255f -= i4;
                this.f2257h = 0;
            }
            int i6 = this.f2255f;
            try {
                int i7 = byteArrayInputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.f2259j) - i6));
                if (i7 == 0 || i7 < -1 || i7 > bArr.length) {
                    throw new IllegalStateException(String.valueOf(byteArrayInputStream.getClass()) + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
                }
                if (i7 > 0) {
                    this.f2255f += i7;
                    m1962k0();
                    if (this.f2255f >= i || m1966o0(i)) {
                        return true;
                    }
                }
            } catch (th5 e) {
                e.f16119a = true;
                throw e;
            }
        }
        return false;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: p */
    public final float mo1489p() {
        return Float.intBitsToFloat(m1969r0());
    }

    /* JADX INFO: renamed from: p0 */
    public final byte[] m1967p0(int i) throws IOException {
        if (i == 0) {
            return oh5.f11836a;
        }
        if (i < 0) {
            throw th5.m10044e();
        }
        int i2 = this.f2259j + this.f2257h;
        if (m1957f0(i2, i, Integer.MAX_VALUE)) {
            throw new th5("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m1957f0(i2, i, this.f2260k)) {
            int i3 = this.f2260k;
            if (i3 >= i2) {
                m1965n0(i3 - i2);
            }
            throw th5.m10046g();
        }
        int i4 = this.f2255f - this.f2257h;
        int i5 = i - i4;
        ByteArrayInputStream byteArrayInputStream = this.f2253d;
        if (i5 >= 4096) {
            try {
                if (i5 > byteArrayInputStream.available()) {
                    return null;
                }
            } catch (th5 e) {
                e.f16119a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f2254e, this.f2257h, bArr, 0, i4);
        this.f2259j += this.f2255f;
        this.f2257h = 0;
        this.f2255f = 0;
        while (i4 < i) {
            try {
                int i6 = byteArrayInputStream.read(bArr, i4, i - i4);
                if (i6 == -1) {
                    throw th5.m10046g();
                }
                this.f2259j += i6;
                i4 += i6;
            } catch (th5 e2) {
                e2.f16119a = true;
                throw e2;
            }
        }
        return bArr;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: q */
    public final int mo1490q(int i) throws th5 {
        if (i < 0) {
            throw th5.m10044e();
        }
        int i2 = this.f2259j + this.f2257h;
        if (i > Integer.MAX_VALUE - i2) {
            throw new th5("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (m1957f0(i2, i, this.f2260k)) {
            throw th5.m10046g();
        }
        int i3 = this.f2260k;
        this.f2260k = i2 + i;
        m1962k0();
        return i3;
    }

    /* JADX INFO: renamed from: q0 */
    public final long m1968q0() throws th5 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f2257h == this.f2255f) {
                m1964m0(1);
            }
            int i2 = this.f2257h;
            this.f2257h = i2 + 1;
            byte b = this.f2254e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw th5.m10043d();
    }

    /* JADX INFO: renamed from: r0 */
    public final int m1969r0() throws th5 {
        int i = this.f2257h;
        if (this.f2255f - i < 4) {
            m1964m0(4);
            i = this.f2257h;
        }
        this.f2257h = i + 4;
        byte[] bArr = this.f2254e;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: s */
    public final int mo1491s() {
        return this.f2259j + this.f2257h;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: t */
    public final void mo1492t(int i) throws th5 {
        if (this.f2258i != i) {
            throw new th5("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: w */
    public final int mo1493w() {
        return m1959h0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: x */
    public final void mo1494x(int i) {
        this.f2260k = i;
        m1962k0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: z */
    public final int mo1495z() {
        return m1969r0();
    }
}
