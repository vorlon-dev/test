package p000;

import androidx.media3.common.C0104C;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x85 extends y85 {

    /* JADX INFO: renamed from: d */
    public final InputStream f18794d;

    /* JADX INFO: renamed from: e */
    public final byte[] f18795e;

    /* JADX INFO: renamed from: f */
    public int f18796f;

    /* JADX INFO: renamed from: g */
    public int f18797g;

    /* JADX INFO: renamed from: h */
    public int f18798h;

    /* JADX INFO: renamed from: i */
    public int f18799i;

    /* JADX INFO: renamed from: j */
    public int f18800j;

    /* JADX INFO: renamed from: k */
    public int f18801k = Integer.MAX_VALUE;

    public /* synthetic */ x85(InputStream inputStream, int i) {
        this.f18794d = inputStream;
        this.f18795e = new byte[i < 8 ? 8 : i];
        this.f18796f = 0;
        this.f18798h = 0;
        this.f18800j = 0;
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
        return mo10872c0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: G */
    public final long mo10857G() {
        return m11195n0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: H */
    public final int mo1470H() {
        return m11194m0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: J */
    public final boolean mo10858J() {
        return mo10875e0() != 0;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: L */
    public final String mo10859L() throws pa5 {
        int iMo10872c0 = mo10872c0();
        byte[] bArr = this.f18795e;
        if (iMo10872c0 > 0) {
            int i = this.f18796f;
            int i2 = this.f18798h;
            if (iMo10872c0 <= i - i2) {
                String str = new String(bArr, i2, iMo10872c0, StandardCharsets.UTF_8);
                this.f18798h += iMo10872c0;
                return str;
            }
        }
        if (iMo10872c0 == 0) {
            return "";
        }
        if (iMo10872c0 < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        if (iMo10872c0 > this.f18796f) {
            return new String(m11190i0(iMo10872c0), StandardCharsets.UTF_8);
        }
        m11188g0(iMo10872c0);
        String str2 = new String(bArr, this.f18798h, iMo10872c0, StandardCharsets.UTF_8);
        this.f18798h += iMo10872c0;
        return str2;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: M */
    public final String mo10860M() throws IOException {
        int iMo10872c0 = mo10872c0();
        int i = this.f18798h;
        int i2 = this.f18796f;
        int i3 = i2 - i;
        byte[] bArrM11190i0 = this.f18795e;
        if (iMo10872c0 <= i3 && iMo10872c0 > 0) {
            this.f18798h = i + iMo10872c0;
        } else {
            if (iMo10872c0 == 0) {
                return "";
            }
            if (iMo10872c0 < 0) {
                nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i = 0;
            if (iMo10872c0 <= i2) {
                m11188g0(iMo10872c0);
                this.f18798h = iMo10872c0;
            } else {
                bArrM11190i0 = m11190i0(iMo10872c0);
            }
        }
        return rc5.m9497d(bArrM11190i0, i, iMo10872c0);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: O */
    public final u85 mo10861O() throws IOException {
        int iMo10872c0 = mo10872c0();
        int i = this.f18796f;
        int i2 = this.f18798h;
        int i3 = i - i2;
        byte[] bArr = this.f18795e;
        if (iMo10872c0 <= i3 && iMo10872c0 > 0) {
            u85 u85VarM10619i = v85.m10619i(bArr, i2, iMo10872c0);
            this.f18798h += iMo10872c0;
            return u85VarM10619i;
        }
        if (iMo10872c0 == 0) {
            return v85.f17534b;
        }
        if (iMo10872c0 < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] bArrM11191j0 = m11191j0(iMo10872c0);
        if (bArrM11191j0 != null) {
            return v85.m10619i(bArrM11191j0, 0, bArrM11191j0.length);
        }
        int i4 = this.f18798h;
        int i5 = this.f18796f;
        int i6 = i5 - i4;
        this.f18800j += i5;
        this.f18798h = 0;
        this.f18796f = 0;
        ArrayList<byte[]> arrayListM11192k0 = m11192k0(iMo10872c0 - i6);
        byte[] bArr2 = new byte[iMo10872c0];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        for (byte[] bArr3 : arrayListM11192k0) {
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i6, length);
            i6 += length;
        }
        try {
            u85 u85Var = v85.f17534b;
            return iMo10872c0 == 0 ? v85.f17534b : new u85(bArr2);
        } catch (pa5 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: Q */
    public final byte[] mo10862Q() throws pa5 {
        int iMo10872c0 = mo10872c0();
        int i = this.f18796f;
        int i2 = this.f18798h;
        if (iMo10872c0 <= i - i2 && iMo10872c0 > 0) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f18795e, i2, i2 + iMo10872c0);
            this.f18798h += iMo10872c0;
            return bArrCopyOfRange;
        }
        if (iMo10872c0 >= 0) {
            return m11190i0(iMo10872c0);
        }
        nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return null;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: R */
    public final int mo10863R() {
        return mo10872c0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: T */
    public final int mo10864T() {
        return mo10872c0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: V */
    public final int mo10865V() {
        return m11194m0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: X */
    public final long mo10866X() {
        return m11195n0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: Z */
    public final int mo10867Z() {
        return y85.m11535j(mo10872c0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: a */
    public final int mo10868a(int i) throws pa5 {
        if (i < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.f18800j + this.f18798h + i;
        if (i2 < 0) {
            nl5.m7799g("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i3 = this.f18801k;
        if (i2 > i3) {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f18801k = i2;
        m11187f0();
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
        this.f18801k = i;
        m11187f0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: c */
    public final int mo10871c() {
        int i = this.f18801k;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.f18800j + this.f18798h);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: c0 */
    public final int mo10872c0() {
        int i;
        int i2 = this.f18798h;
        int i3 = this.f18796f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f18795e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f18798h = i4;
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
                this.f18798h = i5;
                return i;
            }
        }
        return (int) m11193l0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: d */
    public final boolean mo10873d() {
        return this.f18798h == this.f18796f && !m11189h0(1);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: e */
    public final int mo10874e() {
        return this.f18800j + this.f18798h;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: e0 */
    public final long mo10875e0() {
        long j;
        long j2;
        long j3;
        int i = this.f18798h;
        int i2 = this.f18796f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f18795e;
            byte b = bArr[i];
            if (b >= 0) {
                this.f18798h = i3;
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
                this.f18798h = i4;
                return j;
            }
        }
        return m11193l0();
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: f */
    public final int mo10876f(byte[] bArr, int i, int i2) throws IOException {
        if ((bArr.length - i) - i2 < 0 || (i | i2) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f18796f;
        int i4 = this.f18798h;
        int i5 = i3 - i4;
        if (i5 > 0) {
            int iMin = Math.min(i2, i5);
            System.arraycopy(this.f18795e, this.f18798h, bArr, i, iMin);
            this.f18798h += iMin;
            return iMin;
        }
        int iMin2 = Math.min(i2, (this.f18801k - this.f18800j) - i4);
        if (iMin2 <= 0) {
            return -1;
        }
        try {
            int i6 = this.f18794d.read(bArr, i, iMin2);
            if (i6 != -1) {
                this.f18800j += i6;
            }
            return i6;
        } catch (pa5 e) {
            e.f13290a = true;
            throw e;
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m11187f0() {
        int i = this.f18796f + this.f18797g;
        this.f18796f = i;
        int i2 = this.f18800j + i;
        int i3 = this.f18801k;
        if (i2 <= i3) {
            this.f18797g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f18797g = i4;
        this.f18796f = i - i4;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: g */
    public final void mo10878g(int i) throws pa5 {
        InputStream inputStream = this.f18794d;
        int i2 = this.f18796f;
        int i3 = this.f18798h;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.f18798h = i3 + i;
            return;
        }
        if (i < 0) {
            nl5.m7799g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i5 = this.f18800j;
        int i6 = i5 + i3;
        int i7 = this.f18801k;
        if (i6 + i > i7) {
            mo10878g((i7 - i5) - i3);
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.f18800j = i6;
        this.f18796f = 0;
        this.f18798h = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        String strValueOf = String.valueOf(inputStream.getClass());
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb.append(strValueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(jSkip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (pa5 e) {
                    e.f13290a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.f18800j += i4;
                m11187f0();
                throw th;
            }
        }
        this.f18800j += i4;
        m11187f0();
        if (i4 >= i) {
            return;
        }
        int i8 = this.f18796f;
        int i9 = i8 - this.f18798h;
        this.f18798h = i8;
        m11188g0(1);
        while (true) {
            int i10 = i - i9;
            int i11 = this.f18796f;
            if (i10 <= i11) {
                this.f18798h = i10;
                return;
            } else {
                i9 += i11;
                this.f18798h = i11;
                m11188g0(1);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m11188g0(int i) throws pa5 {
        if (m11189h0(i)) {
            return;
        }
        if (i > (Integer.MAX_VALUE - this.f18800j) - this.f18798h) {
            nl5.m7799g("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m11189h0(int i) throws IOException {
        InputStream inputStream = this.f18794d;
        int i2 = this.f18798h;
        int i3 = i2 + i;
        int i4 = this.f18796f;
        if (i3 <= i4) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 66);
            sb.append("refillBuffer() called when ");
            sb.append(i);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        int i5 = this.f18800j;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.f18801k) {
            byte[] bArr = this.f18795e;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.f18800j + i2;
                this.f18800j = i5;
                i4 = this.f18796f - i2;
                this.f18796f = i4;
                this.f18798h = 0;
            }
            try {
                int i6 = inputStream.read(bArr, i4, Math.min(bArr.length - i4, (Integer.MAX_VALUE - i5) - i4));
                if (i6 == 0 || i6 < -1 || i6 > bArr.length) {
                    String strValueOf = String.valueOf(inputStream.getClass());
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + strValueOf.length() + 39 + 41);
                    sb2.append(strValueOf);
                    sb2.append("#read(byte[]) returned invalid result: ");
                    sb2.append(i6);
                    sb2.append("\nThe InputStream implementation is buggy.");
                    throw new IllegalStateException(sb2.toString());
                }
                if (i6 > 0) {
                    this.f18796f += i6;
                    m11187f0();
                    if (this.f18796f >= i || m11189h0(i)) {
                        return true;
                    }
                }
            } catch (pa5 e) {
                e.f13290a = true;
                throw e;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i0 */
    public final byte[] m11190i0(int i) throws IOException {
        byte[] bArrM11191j0 = m11191j0(i);
        if (bArrM11191j0 != null) {
            return bArrM11191j0;
        }
        int i2 = this.f18798h;
        int i3 = this.f18796f;
        int i4 = i3 - i2;
        this.f18800j += i3;
        this.f18798h = 0;
        this.f18796f = 0;
        ArrayList<byte[]> arrayListM11192k0 = m11192k0(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f18795e, i2, bArr, 0, i4);
        for (byte[] bArr2 : arrayListM11192k0) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: j0 */
    public final byte[] m11191j0(int i) throws IOException {
        if (i == 0) {
            return ka5.f9056a;
        }
        int i2 = this.f18800j;
        int i3 = this.f18798h;
        int i4 = i2 + i3 + i;
        if (C0104C.RATE_UNSET_INT + i4 > 0) {
            nl5.m7799g("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i5 = this.f18801k;
        if (i4 > i5) {
            mo10878g((i5 - i2) - i3);
            nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i6 = this.f18796f - i3;
        int i7 = i - i6;
        InputStream inputStream = this.f18794d;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (pa5 e) {
                e.f13290a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f18795e, this.f18798h, bArr, 0, i6);
        this.f18800j += this.f18796f;
        this.f18798h = 0;
        this.f18796f = 0;
        while (i6 < i) {
            try {
                int i8 = inputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.f18800j += i8;
                i6 += i8;
            } catch (pa5 e2) {
                e2.f13290a = true;
                throw e2;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: k0 */
    public final ArrayList m11192k0(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.f18794d.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.f18800j += i3;
                    i2 += i3;
                } catch (pa5 e) {
                    e.f13290a = true;
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l0 */
    public final long m11193l0() throws pa5 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.f18798h == this.f18796f) {
                m11188g0(1);
            }
            int i2 = this.f18798h;
            this.f18798h = i2 + 1;
            byte b = this.f18795e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        nl5.m7799g("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: m */
    public final int mo10883m() throws pa5 {
        if (mo10873d()) {
            this.f18799i = 0;
            return 0;
        }
        int iMo10872c0 = mo10872c0();
        this.f18799i = iMo10872c0;
        if ((iMo10872c0 >>> 3) != 0) {
            return iMo10872c0;
        }
        nl5.m7799g("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    /* JADX INFO: renamed from: m0 */
    public final int m11194m0() throws pa5 {
        int i = this.f18798h;
        if (this.f18796f - i < 4) {
            m11188g0(4);
            i = this.f18798h;
        }
        this.f18798h = i + 4;
        byte[] bArr = this.f18795e;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    /* JADX INFO: renamed from: n0 */
    public final long m11195n0() throws pa5 {
        int i = this.f18798h;
        if (this.f18796f - i < 8) {
            m11188g0(8);
            i = this.f18798h;
        }
        this.f18798h = i + 8;
        byte[] bArr = this.f18795e;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        return ((((long) bArr[i + 7]) & 255) << 56) | j2 | (j & 255) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: r */
    public final void mo10884r(int i) throws pa5 {
        if (this.f18799i == i) {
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
                mo10878g(mo10872c0());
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
        int i3 = this.f18796f - this.f18798h;
        byte[] bArr = this.f18795e;
        if (i3 >= 10) {
            for (int i4 = 0; i4 < 10; i4++) {
                int i5 = this.f18798h;
                this.f18798h = i5 + 1;
                if (bArr[i5] < 0) {
                }
            }
            nl5.m7799g("CodedInputStream encountered a malformed varint.");
            return false;
        }
        for (int i6 = 0; i6 < 10; i6++) {
            if (this.f18798h == this.f18796f) {
                m11188g0(1);
            }
            int i7 = this.f18798h;
            this.f18798h = i7 + 1;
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
        return Double.longBitsToDouble(m11195n0());
    }

    @Override // p000.y85
    /* JADX INFO: renamed from: y */
    public final float mo10887y() {
        return Float.intBitsToFloat(m11194m0());
    }
}
