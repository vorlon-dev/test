package p000;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z00 extends AbstractC2439kx {

    /* JADX INFO: renamed from: d */
    public final FileInputStream f20187d;

    /* JADX INFO: renamed from: e */
    public final byte[] f20188e;

    /* JADX INFO: renamed from: f */
    public int f20189f;

    /* JADX INFO: renamed from: g */
    public int f20190g;

    /* JADX INFO: renamed from: h */
    public int f20191h;

    /* JADX INFO: renamed from: i */
    public int f20192i;

    /* JADX INFO: renamed from: j */
    public int f20193j;

    /* JADX INFO: renamed from: k */
    public int f20194k;

    public z00(FileInputStream fileInputStream) {
        super(1);
        this.f20194k = Integer.MAX_VALUE;
        Charset charset = ly1.f10266a;
        this.f20187d = fileInputStream;
        this.f20188e = new byte[4096];
        this.f20189f = 0;
        this.f20191h = 0;
        this.f20193j = 0;
    }

    /* JADX INFO: renamed from: G */
    public final byte[] m11839G(int i) throws IOException {
        byte[] bArrM11840H = m11840H(i);
        if (bArrM11840H != null) {
            return bArrM11840H;
        }
        int i2 = this.f20191h;
        int i3 = this.f20189f;
        int length = i3 - i2;
        this.f20193j += i3;
        this.f20191h = 0;
        this.f20189f = 0;
        ArrayList<byte[]> arrayListM11841I = m11841I(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f20188e, i2, bArr, 0, length);
        for (byte[] bArr2 : arrayListM11841I) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: H */
    public final byte[] m11840H(int i) throws IOException {
        if (i == 0) {
            return ly1.f10267b;
        }
        if (i < 0) {
            throw yz1.m11818d();
        }
        int i2 = this.f20193j;
        int i3 = this.f20191h;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new yz1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.f20194k;
        if (i4 > i5) {
            m11849Q((i5 - i2) - i3);
            throw yz1.m11819e();
        }
        int i6 = this.f20189f - i3;
        int i7 = i - i6;
        FileInputStream fileInputStream = this.f20187d;
        if (i7 >= 4096) {
            try {
                if (i7 > fileInputStream.available()) {
                    return null;
                }
            } catch (yz1 e) {
                e.f20157a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f20188e, this.f20191h, bArr, 0, i6);
        this.f20193j += this.f20189f;
        this.f20191h = 0;
        this.f20189f = 0;
        while (i6 < i) {
            try {
                int i8 = fileInputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw yz1.m11819e();
                }
                this.f20193j += i8;
                i6 += i8;
            } catch (yz1 e2) {
                e2.f20157a = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: I */
    public final ArrayList m11841I(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.f20187d.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw yz1.m11819e();
                }
                this.f20193j += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public final int m11842J() throws yz1 {
        int i = this.f20191h;
        if (this.f20189f - i < 4) {
            m11848P(4);
            i = this.f20191h;
        }
        this.f20191h = i + 4;
        byte[] bArr = this.f20188e;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: K */
    public final long m11843K() throws yz1 {
        int i = this.f20191h;
        if (this.f20189f - i < 8) {
            m11848P(8);
            i = this.f20191h;
        }
        this.f20191h = i + 8;
        byte[] bArr = this.f20188e;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: L */
    public final int m11844L() {
        int i;
        int i2 = this.f20191h;
        int i3 = this.f20189f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f20188e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f20191h = i4;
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
                this.f20191h = i5;
                return i;
            }
        }
        return (int) m11846N();
    }

    /* JADX INFO: renamed from: M */
    public final long m11845M() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f20191h;
        int i2 = this.f20189f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f20188e;
            byte b = bArr[i];
            if (b >= 0) {
                this.f20191h = i3;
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
                this.f20191h = i4;
                return j;
            }
        }
        return m11846N();
    }

    /* JADX INFO: renamed from: N */
    public final long m11846N() throws yz1 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f20191h == this.f20189f) {
                m11848P(1);
            }
            int i2 = this.f20191h;
            this.f20191h = i2 + 1;
            byte b = this.f20188e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw yz1.m11817c();
    }

    /* JADX INFO: renamed from: O */
    public final void m11847O() {
        int i = this.f20189f + this.f20190g;
        this.f20189f = i;
        int i2 = this.f20193j + i;
        int i3 = this.f20194k;
        if (i2 <= i3) {
            this.f20190g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f20190g = i4;
        this.f20189f = i - i4;
    }

    /* JADX INFO: renamed from: P */
    public final void m11848P(int i) throws yz1 {
        if (m11850R(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.f20193j) - this.f20191h) {
            throw yz1.m11819e();
        }
        throw new yz1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: Q */
    public final void m11849Q(int i) throws yz1 {
        int i2 = this.f20189f;
        int i3 = this.f20191h;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.f20191h = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.f20187d;
        if (i < 0) {
            throw yz1.m11818d();
        }
        int i5 = this.f20193j;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int i8 = this.f20194k;
        if (i7 > i8) {
            m11849Q((i8 - i5) - i3);
            throw yz1.m11819e();
        }
        this.f20193j = i6;
        this.f20189f = 0;
        this.f20191h = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = fileInputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (yz1 e) {
                    e.f20157a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f20193j += i4;
                m11847O();
                throw th;
            }
        }
        this.f20193j += i4;
        m11847O();
        if (i4 >= i) {
            return;
        }
        int i9 = this.f20189f;
        int i10 = i9 - this.f20191h;
        this.f20191h = i9;
        m11848P(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f20189f;
            if (i11 <= i12) {
                this.f20191h = i11;
                return;
            } else {
                i10 += i12;
                this.f20191h = i12;
                m11848P(1);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final boolean m11850R(int i) throws IOException {
        FileInputStream fileInputStream = this.f20187d;
        int i2 = this.f20191h;
        int i3 = i2 + i;
        int i4 = this.f20189f;
        if (i3 <= i4) {
            C0522cg.m1953m(vc4.m10662o(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.f20193j;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.f20194k) {
            byte[] bArr = this.f20188e;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.f20193j += i2;
                this.f20189f -= i2;
                this.f20191h = 0;
            }
            int i6 = this.f20189f;
            try {
                int i7 = fileInputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.f20193j) - i6));
                if (i7 == 0 || i7 < -1 || i7 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
                }
                if (i7 > 0) {
                    this.f20189f += i7;
                    m11847O();
                    if (this.f20189f >= i) {
                        return true;
                    }
                    return m11850R(i);
                }
            } catch (yz1 e) {
                e.f20157a = true;
                throw e;
            }
        }
        return false;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: a */
    public final void mo6947a(int i) throws yz1 {
        if (this.f20192i != i) {
            throw new yz1("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: b */
    public final int mo6948b() {
        return this.f20193j + this.f20191h;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: c */
    public final boolean mo6949c() {
        return this.f20191h == this.f20189f && !m11850R(1);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: d */
    public final void mo6950d(int i) {
        this.f20194k = i;
        m11847O();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: e */
    public final int mo6951e(int i) throws yz1 {
        if (i < 0) {
            throw yz1.m11818d();
        }
        int i2 = this.f20193j + this.f20191h + i;
        if (i2 < 0) {
            throw new yz1("Failed to parse the message.");
        }
        int i3 = this.f20194k;
        if (i2 > i3) {
            throw yz1.m11819e();
        }
        this.f20194k = i2;
        m11847O();
        return i3;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: f */
    public final boolean mo6952f() {
        return m11845M() != 0;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: g */
    public final C1454fu mo6953g() throws IOException {
        int iM11844L = m11844L();
        int i = this.f20189f;
        int i2 = this.f20191h;
        int i3 = i - i2;
        byte[] bArr = this.f20188e;
        if (iM11844L <= i3 && iM11844L > 0) {
            C1454fu c1454fuM3894c = C1454fu.m3894c(bArr, i2, iM11844L);
            this.f20191h += iM11844L;
            return c1454fuM3894c;
        }
        if (iM11844L == 0) {
            return C1454fu.f5401c;
        }
        if (iM11844L < 0) {
            throw yz1.m11818d();
        }
        byte[] bArrM11840H = m11840H(iM11844L);
        if (bArrM11840H != null) {
            return C1454fu.m3894c(bArrM11840H, 0, bArrM11840H.length);
        }
        int i4 = this.f20191h;
        int i5 = this.f20189f;
        int length = i5 - i4;
        this.f20193j += i5;
        this.f20191h = 0;
        this.f20189f = 0;
        ArrayList<byte[]> arrayListM11841I = m11841I(iM11844L - length);
        byte[] bArr2 = new byte[iM11844L];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        for (byte[] bArr3 : arrayListM11841I) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C1454fu c1454fu = C1454fu.f5401c;
        return new C1454fu(bArr2);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: h */
    public final double mo6954h() {
        return Double.longBitsToDouble(m11843K());
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: i */
    public final int mo6955i() {
        return m11844L();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: j */
    public final int mo6956j() {
        return m11842J();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: k */
    public final long mo6957k() {
        return m11843K();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: l */
    public final float mo6958l() {
        return Float.intBitsToFloat(m11842J());
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: m */
    public final int mo6959m() {
        return m11844L();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: n */
    public final long mo6960n() {
        return m11845M();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: o */
    public final int mo6961o() {
        return m11842J();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: p */
    public final long mo6962p() {
        return m11843K();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: q */
    public final int mo6963q() {
        int iM11844L = m11844L();
        return (-(iM11844L & 1)) ^ (iM11844L >>> 1);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: r */
    public final long mo6964r() {
        long jM11845M = m11845M();
        return (-(jM11845M & 1)) ^ (jM11845M >>> 1);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: s */
    public final String mo6965s() throws yz1 {
        int iM11844L = m11844L();
        byte[] bArr = this.f20188e;
        if (iM11844L > 0) {
            int i = this.f20189f;
            int i2 = this.f20191h;
            if (iM11844L <= i - i2) {
                String str = new String(bArr, i2, iM11844L, ly1.f10266a);
                this.f20191h += iM11844L;
                return str;
            }
        }
        if (iM11844L == 0) {
            return "";
        }
        if (iM11844L < 0) {
            throw yz1.m11818d();
        }
        if (iM11844L > this.f20189f) {
            return new String(m11839G(iM11844L), ly1.f10266a);
        }
        m11848P(iM11844L);
        String str2 = new String(bArr, this.f20191h, iM11844L, ly1.f10266a);
        this.f20191h += iM11844L;
        return str2;
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: t */
    public final String mo6966t() throws IOException {
        int iM11844L = m11844L();
        int i = this.f20191h;
        int i2 = this.f20189f;
        int i3 = i2 - i;
        byte[] bArrM11839G = this.f20188e;
        if (iM11844L <= i3 && iM11844L > 0) {
            this.f20191h = i + iM11844L;
        } else {
            if (iM11844L == 0) {
                return "";
            }
            if (iM11844L < 0) {
                throw yz1.m11818d();
            }
            i = 0;
            if (iM11844L <= i2) {
                m11848P(iM11844L);
                this.f20191h = iM11844L;
            } else {
                bArrM11839G = m11839G(iM11844L);
            }
        }
        return cq4.f3208a.mo1207i(bArrM11839G, i, iM11844L);
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: u */
    public final int mo6967u() throws yz1 {
        if (mo6949c()) {
            this.f20192i = 0;
            return 0;
        }
        int iM11844L = m11844L();
        this.f20192i = iM11844L;
        if ((iM11844L >>> 3) != 0) {
            return iM11844L;
        }
        throw new yz1("Protocol message contained an invalid tag (zero).");
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: v */
    public final int mo6968v() {
        return m11844L();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: w */
    public final long mo6969w() {
        return m11845M();
    }

    @Override // p000.AbstractC2439kx
    /* JADX INFO: renamed from: y */
    public final boolean mo6971y(int i) throws yz1 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                m11849Q(8);
                return true;
            }
            if (i2 == 2) {
                m11849Q(m11844L());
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
            m11849Q(4);
            return true;
        }
        int i4 = this.f20189f - this.f20191h;
        byte[] bArr = this.f20188e;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.f20191h;
                this.f20191h = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw yz1.m11817c();
        }
        while (i3 < 10) {
            if (this.f20191h == this.f20189f) {
                m11848P(1);
            }
            int i6 = this.f20191h;
            this.f20191h = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw yz1.m11817c();
        return true;
    }
}
