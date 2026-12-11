package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.extractor.p003ts.PsExtractor;
import io.flutter.embedding.android.KeyboardMap;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: qs */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2714qs implements InterfaceC0444at, InterfaceC3105zs, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a */
    public yv3 f14364a;

    /* JADX INFO: renamed from: b */
    public long f14365b;

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: A */
    public final C1545hu mo1218A(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount: "));
            return null;
        }
        if (this.f14365b < j) {
            throw new EOFException();
        }
        if (j < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new C1545hu(m9328T(j));
        }
        C1545hu c1545huM9334Z = m9334Z((int) j);
        skip(j);
        return c1545huM9334Z;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: E */
    public final void mo1219E(long j, C2714qs c2714qs) throws EOFException {
        long j2 = this.f14365b;
        if (j2 >= j) {
            c2714qs.mo3071v(j, this);
        } else {
            c2714qs.mo3071v(j2, this);
            throw new EOFException();
        }
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: I */
    public final String mo1220I(Charset charset) {
        charset.getClass();
        return m9331W(this.f14365b, charset);
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: K */
    public final /* bridge */ /* synthetic */ InterfaceC3105zs mo6857K(long j) {
        m9339e0(j);
        return this;
    }

    /* JADX INFO: renamed from: L */
    public final long m9325L(byte b, long j, long j2) {
        yv3 yv3Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.f14365b + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.f14365b;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (yv3Var = this.f14364a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                yv3Var = yv3Var.f20047g;
                yv3Var.getClass();
                j4 -= (long) (yv3Var.f20043c - yv3Var.f20042b);
            }
            while (j4 < j2) {
                byte[] bArr = yv3Var.f20041a;
                int iMin = (int) Math.min(yv3Var.f20043c, (((long) yv3Var.f20042b) + j2) - j4);
                for (int i = (int) ((((long) yv3Var.f20042b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - yv3Var.f20042b)) + j4;
                    }
                }
                j4 += (long) (yv3Var.f20043c - yv3Var.f20042b);
                yv3Var = yv3Var.f20046f;
                yv3Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (yv3Var.f20043c - yv3Var.f20042b)) + j3;
            if (j5 > j) {
                break;
            }
            yv3Var = yv3Var.f20046f;
            yv3Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = yv3Var.f20041a;
            int iMin2 = (int) Math.min(yv3Var.f20043c, (((long) yv3Var.f20042b) + j2) - j3);
            for (int i2 = (int) ((((long) yv3Var.f20042b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - yv3Var.f20042b)) + j3;
                }
            }
            j3 += (long) (yv3Var.f20043c - yv3Var.f20042b);
            yv3Var = yv3Var.f20046f;
            yv3Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: P */
    public final int mo1221P(x63 x63Var) {
        x63Var.getClass();
        int iM1302c = AbstractC0453b.m1302c(this, x63Var, false);
        if (iM1302c == -1) {
            return -1;
        }
        skip(x63Var.f18741a[iM1302c].mo3213d());
        return iM1302c;
    }

    /* JADX INFO: renamed from: Q */
    public final long m9326Q(C1545hu c1545hu, long j) {
        c1545hu.getClass();
        long j2 = 0;
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "fromIndex < 0: "));
            return 0L;
        }
        yv3 yv3Var = this.f14364a;
        if (yv3Var == null) {
            return -1L;
        }
        long j3 = this.f14365b;
        if (j3 - j < j) {
            while (j3 > j) {
                yv3Var = yv3Var.f20047g;
                yv3Var.getClass();
                j3 -= (long) (yv3Var.f20043c - yv3Var.f20042b);
            }
            if (c1545hu.mo3213d() == 2) {
                byte bMo3217i = c1545hu.mo3217i(0);
                byte bMo3217i2 = c1545hu.mo3217i(1);
                while (j3 < this.f14365b) {
                    byte[] bArr = yv3Var.f20041a;
                    int i = yv3Var.f20043c;
                    for (int i2 = (int) ((((long) yv3Var.f20042b) + j) - j3); i2 < i; i2++) {
                        byte b = bArr[i2];
                        if (b == bMo3217i || b == bMo3217i2) {
                            return ((long) (i2 - yv3Var.f20042b)) + j3;
                        }
                    }
                    j3 += (long) (yv3Var.f20043c - yv3Var.f20042b);
                    yv3Var = yv3Var.f20046f;
                    yv3Var.getClass();
                    j = j3;
                }
            } else {
                byte[] bArrMo3216h = c1545hu.mo3216h();
                while (j3 < this.f14365b) {
                    byte[] bArr2 = yv3Var.f20041a;
                    int i3 = yv3Var.f20043c;
                    for (int i4 = (int) ((((long) yv3Var.f20042b) + j) - j3); i4 < i3; i4++) {
                        byte b2 = bArr2[i4];
                        for (byte b3 : bArrMo3216h) {
                            if (b2 == b3) {
                                return ((long) (i4 - yv3Var.f20042b)) + j3;
                            }
                        }
                    }
                    j3 += (long) (yv3Var.f20043c - yv3Var.f20042b);
                    yv3Var = yv3Var.f20046f;
                    yv3Var.getClass();
                    j = j3;
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (yv3Var.f20043c - yv3Var.f20042b)) + j2;
            if (j4 > j) {
                break;
            }
            yv3Var = yv3Var.f20046f;
            yv3Var.getClass();
            j2 = j4;
        }
        if (c1545hu.mo3213d() == 2) {
            byte bMo3217i3 = c1545hu.mo3217i(0);
            byte bMo3217i4 = c1545hu.mo3217i(1);
            while (j2 < this.f14365b) {
                byte[] bArr3 = yv3Var.f20041a;
                int i5 = yv3Var.f20043c;
                for (int i6 = (int) ((((long) yv3Var.f20042b) + j) - j2); i6 < i5; i6++) {
                    byte b4 = bArr3[i6];
                    if (b4 == bMo3217i3 || b4 == bMo3217i4) {
                        return ((long) (i6 - yv3Var.f20042b)) + j2;
                    }
                }
                j2 += (long) (yv3Var.f20043c - yv3Var.f20042b);
                yv3Var = yv3Var.f20046f;
                yv3Var.getClass();
                j = j2;
            }
        } else {
            byte[] bArrMo3216h2 = c1545hu.mo3216h();
            while (j2 < this.f14365b) {
                byte[] bArr4 = yv3Var.f20041a;
                int i7 = yv3Var.f20043c;
                for (int i8 = (int) ((((long) yv3Var.f20042b) + j) - j2); i8 < i7; i8++) {
                    byte b5 = bArr4[i8];
                    for (byte b6 : bArrMo3216h2) {
                        if (b5 == b6) {
                            return ((long) (i8 - yv3Var.f20042b)) + j2;
                        }
                    }
                }
                j2 += (long) (yv3Var.f20043c - yv3Var.f20042b);
                yv3Var = yv3Var.f20046f;
                yv3Var.getClass();
                j = j2;
            }
        }
        return -1L;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: R */
    public final long mo1222R() throws EOFException {
        int i;
        if (this.f14365b == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            yv3 yv3Var = this.f14364a;
            yv3Var.getClass();
            byte[] bArr = yv3Var.f20041a;
            int i3 = yv3Var.f20042b;
            int i4 = yv3Var.f20043c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(AbstractC2606oe.m8071Z(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    C2714qs c2714qs = new C2714qs();
                    c2714qs.m9339e0(j);
                    c2714qs.m9337c0(b);
                    throw new NumberFormatException("Number too large: ".concat(c2714qs.m9332X()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.f14364a = yv3Var.m11762a();
                bw3.m1665a(yv3Var);
            } else {
                yv3Var.f20042b = i3;
            }
            if (z) {
                break;
            }
        } while (this.f14364a != null);
        this.f14365b -= (long) i2;
        return j;
    }

    /* JADX INFO: renamed from: S */
    public final C2626os m9327S(C2626os c2626os) {
        c2626os.getClass();
        byte[] bArr = AbstractC0453b.f1233a;
        if (c2626os == AbstractC2606oe.f11758a) {
            c2626os = new C2626os();
        }
        if (c2626os.f12876a != null) {
            C0522cg.m1953m("already attached to a buffer");
            return null;
        }
        c2626os.f12876a = this;
        c2626os.f12877b = true;
        return c2626os;
    }

    /* JADX INFO: renamed from: T */
    public final byte[] m9328T(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount: "));
            return null;
        }
        if (this.f14365b < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: U */
    public final long m9329U() throws EOFException {
        long j;
        byte b;
        long j2 = 0;
        if (this.f14365b == 0) {
            throw new EOFException();
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            yv3 yv3Var = this.f14364a;
            yv3Var.getClass();
            byte[] bArr = yv3Var.f20041a;
            int i2 = yv3Var.f20042b;
            int i3 = yv3Var.f20043c;
            while (true) {
                if (i2 >= i3) {
                    j = j2;
                    break;
                }
                b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j3 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == -922337203685477580L && i4 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + ((long) i4);
                } else {
                    j = j2;
                    if (b != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
                j2 = j;
            }
            if (i2 == i3) {
                this.f14364a = yv3Var.m11762a();
                bw3.m1665a(yv3Var);
            } else {
                yv3Var.f20042b = i2;
            }
            if (z2 || this.f14364a == null) {
                long j5 = this.f14365b - ((long) i);
                this.f14365b = j5;
                if (i >= (z ? 2 : 1)) {
                    return z ? j3 : -j3;
                }
                if (j5 == j) {
                    throw new EOFException();
                }
                StringBuilder sbM7641q = n32.m7641q(z ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                sbM7641q.append(AbstractC2606oe.m8071Z(m9347z(j)));
                throw new NumberFormatException(sbM7641q.toString());
            }
            j2 = j;
        }
        C2714qs c2714qs = new C2714qs();
        c2714qs.m9338d0(j3);
        c2714qs.m9337c0(b);
        if (!z) {
            c2714qs.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(c2714qs.m9332X()));
    }

    /* JADX INFO: renamed from: V */
    public final short m9330V() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    /* JADX INFO: renamed from: W */
    public final String m9331W(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount: "));
            return null;
        }
        if (this.f14365b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        int i = yv3Var.f20042b;
        if (((long) i) + j > yv3Var.f20043c) {
            return new String(m9328T(j), charset);
        }
        int i2 = (int) j;
        String str = new String(yv3Var.f20041a, i, i2, charset);
        int i3 = yv3Var.f20042b + i2;
        yv3Var.f20042b = i3;
        this.f14365b -= j;
        if (i3 == yv3Var.f20043c) {
            this.f14364a = yv3Var.m11762a();
            bw3.m1665a(yv3Var);
        }
        return str;
    }

    /* JADX INFO: renamed from: X */
    public final String m9332X() {
        return m9331W(this.f14365b, C2542my.f10865b);
    }

    /* JADX INFO: renamed from: Y */
    public final C1545hu m9333Y() {
        long j = this.f14365b;
        if (j <= 2147483647L) {
            return m9334Z((int) j);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f14365b).toString());
    }

    /* JADX INFO: renamed from: Z */
    public final C1545hu m9334Z(int i) {
        if (i == 0) {
            return C1545hu.f6799d;
        }
        AbstractC2606oe.m8082f(this.f14365b, 0L, i);
        yv3 yv3Var = this.f14364a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            yv3Var.getClass();
            int i5 = yv3Var.f20043c;
            int i6 = yv3Var.f20042b;
            if (i5 == i6) {
                C0522cg.m1948h("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            yv3Var = yv3Var.f20046f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        yv3 yv3Var2 = this.f14364a;
        int i7 = 0;
        while (i2 < i) {
            yv3Var2.getClass();
            bArr[i7] = yv3Var2.f20041a;
            i2 += yv3Var2.f20043c - yv3Var2.f20042b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = yv3Var2.f20042b;
            yv3Var2.f20044d = true;
            i7++;
            yv3Var2 = yv3Var2.f20046f;
        }
        return new dw3(bArr, iArr);
    }

    /* JADX INFO: renamed from: a0 */
    public final yv3 m9335a0(int i) {
        if (i < 1 || i > 8192) {
            C0522cg.m1952l("unexpected capacity");
            return null;
        }
        yv3 yv3Var = this.f14364a;
        if (yv3Var == null) {
            yv3 yv3VarM1666b = bw3.m1666b();
            this.f14364a = yv3VarM1666b;
            yv3VarM1666b.f20047g = yv3VarM1666b;
            yv3VarM1666b.f20046f = yv3VarM1666b;
            return yv3VarM1666b;
        }
        yv3 yv3Var2 = yv3Var.f20047g;
        yv3Var2.getClass();
        if (yv3Var2.f20043c + i <= 8192 && yv3Var2.f20045e) {
            return yv3Var2;
        }
        yv3 yv3VarM1666b2 = bw3.m1666b();
        yv3Var2.m11763b(yv3VarM1666b2);
        return yv3VarM1666b2;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m9336b0(C1545hu c1545hu) {
        c1545hu.getClass();
        c1545hu.mo3225t(this, c1545hu.mo3213d());
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: c */
    public final ze4 mo4418c() {
        return ze4.f20463d;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m9337c0(int i) {
        yv3 yv3VarM9335a0 = m9335a0(1);
        byte[] bArr = yv3VarM9335a0.f20041a;
        int i2 = yv3VarM9335a0.f20043c;
        yv3VarM9335a0.f20043c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f14365b++;
    }

    public final Object clone() {
        C2714qs c2714qs = new C2714qs();
        if (this.f14365b == 0) {
            return c2714qs;
        }
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        yv3 yv3VarM11764c = yv3Var.m11764c();
        c2714qs.f14364a = yv3VarM11764c;
        yv3VarM11764c.f20047g = yv3VarM11764c;
        yv3VarM11764c.f20046f = yv3VarM11764c;
        for (yv3 yv3Var2 = yv3Var.f20046f; yv3Var2 != yv3Var; yv3Var2 = yv3Var2.f20046f) {
            yv3 yv3Var3 = yv3VarM11764c.f20047g;
            yv3Var3.getClass();
            yv3Var2.getClass();
            yv3Var3.m11763b(yv3Var2.m11764c());
        }
        c2714qs.f14365b = this.f14365b;
        return c2714qs;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: d */
    public final void mo1223d(long j) throws EOFException {
        if (this.f14365b < j) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m9338d0(long j) {
        boolean z;
        if (j == 0) {
            m9337c0(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                m9342h0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = AbstractC0453b.f1233a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > AbstractC0453b.f1234b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        yv3 yv3VarM9335a0 = m9335a0(i);
        byte[] bArr2 = yv3VarM9335a0.f20041a;
        int i2 = yv3VarM9335a0.f20043c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = AbstractC0453b.f1233a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        yv3VarM9335a0.f20043c += i;
        this.f14365b += (long) i;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: e */
    public final boolean mo1224e() {
        return this.f14365b == 0;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m9339e0(long j) {
        if (j == 0) {
            m9337c0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        yv3 yv3VarM9335a0 = m9335a0(i);
        byte[] bArr = yv3VarM9335a0.f20041a;
        int i2 = yv3VarM9335a0.f20043c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = AbstractC0453b.f1233a[(int) (15 & j)];
            j >>>= 4;
        }
        yv3VarM9335a0.f20043c += i;
        this.f14365b += (long) i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2714qs)) {
            return false;
        }
        long j = this.f14365b;
        C2714qs c2714qs = (C2714qs) obj;
        if (j != c2714qs.f14365b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        yv3 yv3Var2 = c2714qs.f14364a;
        yv3Var2.getClass();
        int i = yv3Var.f20042b;
        int i2 = yv3Var2.f20042b;
        long j2 = 0;
        while (j2 < this.f14365b) {
            long jMin = Math.min(yv3Var.f20043c - i, yv3Var2.f20043c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (yv3Var.f20041a[i] != yv3Var2.f20041a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == yv3Var.f20043c) {
                yv3Var = yv3Var.f20046f;
                yv3Var.getClass();
                i = yv3Var.f20042b;
            }
            if (i2 == yv3Var2.f20043c) {
                yv3Var2 = yv3Var2.f20046f;
                yv3Var2.getClass();
                i2 = yv3Var2.f20042b;
            }
            j2 += jMin;
        }
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m9340f0(int i) {
        yv3 yv3VarM9335a0 = m9335a0(2);
        byte[] bArr = yv3VarM9335a0.f20041a;
        int i2 = yv3VarM9335a0.f20043c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        yv3VarM9335a0.f20043c = i2 + 2;
        this.f14365b += 2;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m9341g0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            C0522cg.m1951k(n32.m7629e(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            C0522cg.m1951k(n32.m7628d(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            C0522cg.m1947g(str.length(), n32.m7639o(i2, "endIndex > string.length: ", " > "));
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                yv3 yv3VarM9335a0 = m9335a0(1);
                byte[] bArr = yv3VarM9335a0.f20041a;
                int i3 = yv3VarM9335a0.f20043c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = yv3VarM9335a0.f20043c;
                int i6 = (i3 + i) - i5;
                yv3VarM9335a0.f20043c = i5 + i6;
                this.f14365b += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    yv3 yv3VarM9335a1 = m9335a0(2);
                    byte[] bArr2 = yv3VarM9335a1.f20041a;
                    int i7 = yv3VarM9335a1.f20043c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    yv3VarM9335a1.f20043c = i7 + 2;
                    this.f14365b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    yv3 yv3VarM9335a2 = m9335a0(3);
                    byte[] bArr3 = yv3VarM9335a2.f20041a;
                    int i8 = yv3VarM9335a2.f20043c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    yv3VarM9335a2.f20043c = i8 + 3;
                    this.f14365b += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m9337c0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        yv3 yv3VarM9335a3 = m9335a0(4);
                        byte[] bArr4 = yv3VarM9335a3.f20041a;
                        int i11 = yv3VarM9335a3.f20043c;
                        bArr4[i11] = (byte) ((i10 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        yv3VarM9335a3.f20043c = i11 + 4;
                        this.f14365b += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: h */
    public final long mo6861h(h44 h44Var) {
        h44Var.getClass();
        long j = 0;
        while (true) {
            long jMo4419u = h44Var.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_URI, this);
            if (jMo4419u == -1) {
                return j;
            }
            j += jMo4419u;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m9342h0(String str) {
        str.getClass();
        m9341g0(0, str.length(), str);
    }

    public final int hashCode() {
        yv3 yv3Var = this.f14364a;
        if (yv3Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = yv3Var.f20043c;
            for (int i3 = yv3Var.f20042b; i3 < i2; i3++) {
                i = (i * 31) + yv3Var.f20041a[i3];
            }
            yv3Var = yv3Var.f20046f;
            yv3Var.getClass();
        } while (yv3Var != this.f14364a);
        return i;
    }

    /* JADX INFO: renamed from: i */
    public final void m9343i() {
        skip(this.f14365b);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m9344i0(int i) {
        if (i < 128) {
            m9337c0(i);
            return;
        }
        if (i < 2048) {
            yv3 yv3VarM9335a0 = m9335a0(2);
            byte[] bArr = yv3VarM9335a0.f20041a;
            int i2 = yv3VarM9335a0.f20043c;
            bArr[i2] = (byte) ((i >> 6) | PsExtractor.AUDIO_STREAM);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            yv3VarM9335a0.f20043c = i2 + 2;
            this.f14365b += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            m9337c0(63);
            return;
        }
        if (i < 65536) {
            yv3 yv3VarM9335a1 = m9335a0(3);
            byte[] bArr2 = yv3VarM9335a1.f20041a;
            int i3 = yv3VarM9335a1.f20043c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            yv3VarM9335a1.f20043c = i3 + 3;
            this.f14365b += 3;
            return;
        }
        if (i > 1114111) {
            C0522cg.m1952l("Unexpected code point: 0x".concat(AbstractC2606oe.m8073a0(i)));
            return;
        }
        yv3 yv3VarM9335a2 = m9335a0(4);
        byte[] bArr3 = yv3VarM9335a2.f20041a;
        int i4 = yv3VarM9335a2.f20043c;
        bArr3[i4] = (byte) ((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        yv3VarM9335a2.f20043c = i4 + 4;
        this.f14365b += 4;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: j */
    public final String mo1225j(long j) throws EOFException {
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jM9325L = m9325L((byte) 10, 0L, j2);
        if (jM9325L != -1) {
            return AbstractC0453b.m1301b(jM9325L, this);
        }
        if (j2 < this.f14365b && m9347z(j2 - 1) == 13 && m9347z(j2) == 10) {
            return AbstractC0453b.m1301b(j2, this);
        }
        C2714qs c2714qs = new C2714qs();
        m9346p(c2714qs, 0L, Math.min(32L, this.f14365b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f14365b, j) + " content=" + c2714qs.mo1218A(c2714qs.f14365b).mo3214e() + (char) 8230);
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: m */
    public final /* bridge */ /* synthetic */ InterfaceC3105zs mo6862m(String str) {
        m9342h0(str);
        return this;
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: n */
    public final long mo1226n(C1545hu c1545hu) {
        c1545hu.getClass();
        return m9326Q(c1545hu, 0L);
    }

    /* JADX INFO: renamed from: o */
    public final long m9345o() {
        long j = this.f14365b;
        if (j == 0) {
            return 0L;
        }
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        yv3 yv3Var2 = yv3Var.f20047g;
        yv3Var2.getClass();
        int i = yv3Var2.f20043c;
        return (i >= 8192 || !yv3Var2.f20045e) ? j : j - ((long) (i - yv3Var2.f20042b));
    }

    /* JADX INFO: renamed from: p */
    public final void m9346p(C2714qs c2714qs, long j, long j2) {
        c2714qs.getClass();
        long j3 = j;
        AbstractC2606oe.m8082f(this.f14365b, j3, j2);
        if (j2 == 0) {
            return;
        }
        c2714qs.f14365b += j2;
        yv3 yv3Var = this.f14364a;
        while (true) {
            yv3Var.getClass();
            long j4 = yv3Var.f20043c - yv3Var.f20042b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            yv3Var = yv3Var.f20046f;
        }
        long j5 = j2;
        while (j5 > 0) {
            yv3Var.getClass();
            yv3 yv3VarM11764c = yv3Var.m11764c();
            int i = yv3VarM11764c.f20042b + ((int) j3);
            yv3VarM11764c.f20042b = i;
            yv3VarM11764c.f20043c = Math.min(i + ((int) j5), yv3VarM11764c.f20043c);
            yv3 yv3Var2 = c2714qs.f14364a;
            if (yv3Var2 == null) {
                yv3VarM11764c.f20047g = yv3VarM11764c;
                yv3VarM11764c.f20046f = yv3VarM11764c;
                c2714qs.f14364a = yv3VarM11764c;
            } else {
                yv3 yv3Var3 = yv3Var2.f20047g;
                yv3Var3.getClass();
                yv3Var3.m11763b(yv3VarM11764c);
            }
            j5 -= (long) (yv3VarM11764c.f20043c - yv3VarM11764c.f20042b);
            yv3Var = yv3Var.f20046f;
            j3 = 0;
        }
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        AbstractC2606oe.m8082f(bArr.length, i, i2);
        yv3 yv3Var = this.f14364a;
        if (yv3Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, yv3Var.f20043c - yv3Var.f20042b);
        byte[] bArr2 = yv3Var.f20041a;
        int i3 = yv3Var.f20042b;
        AbstractC2606oe.m8090j(bArr2, i, i3, bArr, i3 + iMin);
        int i4 = yv3Var.f20042b + iMin;
        yv3Var.f20042b = i4;
        this.f14365b -= (long) iMin;
        if (i4 == yv3Var.f20043c) {
            this.f14364a = yv3Var.m11762a();
            bw3.m1665a(yv3Var);
        }
        return iMin;
    }

    @Override // p000.InterfaceC0444at
    public final byte readByte() throws EOFException {
        if (this.f14365b == 0) {
            throw new EOFException();
        }
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        int i = yv3Var.f20042b;
        int i2 = yv3Var.f20043c;
        int i3 = i + 1;
        byte b = yv3Var.f20041a[i];
        this.f14365b--;
        if (i3 != i2) {
            yv3Var.f20042b = i3;
            return b;
        }
        this.f14364a = yv3Var.m11762a();
        bw3.m1665a(yv3Var);
        return b;
    }

    @Override // p000.InterfaceC0444at
    public final void readFully(byte[] bArr) throws EOFException {
        bArr.getClass();
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // p000.InterfaceC0444at
    public final int readInt() throws EOFException {
        if (this.f14365b < 4) {
            throw new EOFException();
        }
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        int i = yv3Var.f20042b;
        int i2 = yv3Var.f20043c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = yv3Var.f20041a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.f14365b -= 4;
        if (i5 != i2) {
            yv3Var.f20042b = i5;
            return i6;
        }
        this.f14364a = yv3Var.m11762a();
        bw3.m1665a(yv3Var);
        return i6;
    }

    @Override // p000.InterfaceC0444at
    public final long readLong() throws EOFException {
        if (this.f14365b < 8) {
            throw new EOFException();
        }
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        int i = yv3Var.f20042b;
        int i2 = yv3Var.f20043c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & ((long) readInt()));
        }
        byte[] bArr = yv3Var.f20041a;
        int i3 = i + 7;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (((long) bArr[i3]) & 255);
        this.f14365b -= 8;
        if (i4 != i2) {
            yv3Var.f20042b = i4;
            return j2;
        }
        this.f14364a = yv3Var.m11762a();
        bw3.m1665a(yv3Var);
        return j2;
    }

    @Override // p000.InterfaceC0444at
    public final short readShort() throws EOFException {
        if (this.f14365b < 2) {
            throw new EOFException();
        }
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        int i = yv3Var.f20042b;
        int i2 = yv3Var.f20043c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = yv3Var.f20041a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.f14365b -= 2;
        if (i5 == i2) {
            this.f14364a = yv3Var.m11762a();
            bw3.m1665a(yv3Var);
        } else {
            yv3Var.f20042b = i5;
        }
        return (short) i6;
    }

    @Override // p000.InterfaceC0444at
    public final void skip(long j) {
        while (j > 0) {
            yv3 yv3Var = this.f14364a;
            if (yv3Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, yv3Var.f20043c - yv3Var.f20042b);
            long j2 = iMin;
            this.f14365b -= j2;
            j -= j2;
            int i = yv3Var.f20042b + iMin;
            yv3Var.f20042b = i;
            if (i == yv3Var.f20043c) {
                this.f14364a = yv3Var.m11762a();
                bw3.m1665a(yv3Var);
            }
        }
    }

    @Override // p000.InterfaceC0444at
    /* JADX INFO: renamed from: t */
    public final String mo1227t() {
        return mo1225j(Long.MAX_VALUE);
    }

    public final String toString() {
        return m9333Y().toString();
    }

    @Override // p000.h44
    /* JADX INFO: renamed from: u */
    public final long mo4419u(long j, C2714qs c2714qs) {
        c2714qs.getClass();
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.f14365b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c2714qs.mo3071v(j, this);
        return j;
    }

    @Override // p000.x34
    /* JADX INFO: renamed from: v */
    public final void mo3071v(long j, C2714qs c2714qs) {
        yv3 yv3VarM1666b;
        c2714qs.getClass();
        if (c2714qs == this) {
            C0522cg.m1952l("source == this");
            return;
        }
        AbstractC2606oe.m8082f(c2714qs.f14365b, 0L, j);
        while (j > 0) {
            yv3 yv3Var = c2714qs.f14364a;
            yv3Var.getClass();
            int i = yv3Var.f20043c;
            yv3 yv3Var2 = c2714qs.f14364a;
            yv3Var2.getClass();
            long j2 = i - yv3Var2.f20042b;
            int i2 = 0;
            if (j < j2) {
                yv3 yv3Var3 = this.f14364a;
                yv3 yv3Var4 = yv3Var3 != null ? yv3Var3.f20047g : null;
                if (yv3Var4 != null && yv3Var4.f20045e) {
                    if ((((long) yv3Var4.f20043c) + j) - ((long) (yv3Var4.f20044d ? 0 : yv3Var4.f20042b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        yv3 yv3Var5 = c2714qs.f14364a;
                        yv3Var5.getClass();
                        yv3Var5.m11765d(yv3Var4, (int) j);
                        c2714qs.f14365b -= j;
                        this.f14365b += j;
                        return;
                    }
                }
                yv3 yv3Var6 = c2714qs.f14364a;
                yv3Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > yv3Var6.f20043c - yv3Var6.f20042b) {
                    C0522cg.m1952l("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    yv3VarM1666b = yv3Var6.m11764c();
                } else {
                    yv3VarM1666b = bw3.m1666b();
                    byte[] bArr = yv3Var6.f20041a;
                    byte[] bArr2 = yv3VarM1666b.f20041a;
                    int i4 = yv3Var6.f20042b;
                    AbstractC2606oe.m8096m(bArr, bArr2, 0, i4, i4 + i3, 2);
                }
                yv3VarM1666b.f20043c = yv3VarM1666b.f20042b + i3;
                yv3Var6.f20042b += i3;
                yv3 yv3Var7 = yv3Var6.f20047g;
                yv3Var7.getClass();
                yv3Var7.m11763b(yv3VarM1666b);
                c2714qs.f14364a = yv3VarM1666b;
            }
            yv3 yv3Var8 = c2714qs.f14364a;
            yv3Var8.getClass();
            long j3 = yv3Var8.f20043c - yv3Var8.f20042b;
            c2714qs.f14364a = yv3Var8.m11762a();
            yv3 yv3Var9 = this.f14364a;
            if (yv3Var9 == null) {
                this.f14364a = yv3Var8;
                yv3Var8.f20047g = yv3Var8;
                yv3Var8.f20046f = yv3Var8;
            } else {
                yv3 yv3Var10 = yv3Var9.f20047g;
                yv3Var10.getClass();
                yv3Var10.m11763b(yv3Var8);
                yv3 yv3Var11 = yv3Var8.f20047g;
                if (yv3Var11 == yv3Var8) {
                    C0522cg.m1953m("cannot compact");
                    return;
                }
                yv3Var11.getClass();
                if (yv3Var11.f20045e) {
                    int i5 = yv3Var8.f20043c - yv3Var8.f20042b;
                    yv3 yv3Var12 = yv3Var8.f20047g;
                    yv3Var12.getClass();
                    int i6 = 8192 - yv3Var12.f20043c;
                    yv3 yv3Var13 = yv3Var8.f20047g;
                    yv3Var13.getClass();
                    if (!yv3Var13.f20044d) {
                        yv3 yv3Var14 = yv3Var8.f20047g;
                        yv3Var14.getClass();
                        i2 = yv3Var14.f20042b;
                    }
                    if (i5 <= i6 + i2) {
                        yv3 yv3Var15 = yv3Var8.f20047g;
                        yv3Var15.getClass();
                        yv3Var8.m11765d(yv3Var15, i5);
                        yv3Var8.m11762a();
                        bw3.m1665a(yv3Var8);
                    }
                }
            }
            c2714qs.f14365b -= j3;
            this.f14365b += j3;
            j -= j3;
        }
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: w */
    public final /* bridge */ /* synthetic */ InterfaceC3105zs mo6863w(C1545hu c1545hu) {
        m9336b0(c1545hu);
        return this;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        AbstractC2606oe.m8082f(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            yv3 yv3VarM9335a0 = m9335a0(1);
            int iMin = Math.min(i3 - i, 8192 - yv3VarM9335a0.f20043c);
            int i4 = i + iMin;
            AbstractC2606oe.m8090j(bArr, yv3VarM9335a0.f20043c, i, yv3VarM9335a0.f20041a, i4);
            yv3VarM9335a0.f20043c += iMin;
            i = i4;
        }
        this.f14365b += j;
    }

    @Override // p000.InterfaceC3105zs
    public final /* bridge */ /* synthetic */ InterfaceC3105zs writeByte(int i) {
        m9337c0(i);
        return this;
    }

    /* JADX INFO: renamed from: writeInt, reason: collision with other method in class */
    public final void m12284writeInt(int i) {
        yv3 yv3VarM9335a0 = m9335a0(4);
        byte[] bArr = yv3VarM9335a0.f20041a;
        int i2 = yv3VarM9335a0.f20043c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        yv3VarM9335a0.f20043c = i2 + 4;
        this.f14365b += 4;
    }

    @Override // p000.InterfaceC3105zs
    public final /* bridge */ /* synthetic */ InterfaceC3105zs writeShort(int i) {
        m9340f0(i);
        return this;
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: y */
    public final /* bridge */ /* synthetic */ InterfaceC3105zs mo6864y(long j) {
        m9338d0(j);
        return this;
    }

    /* JADX INFO: renamed from: z */
    public final byte m9347z(long j) {
        AbstractC2606oe.m8082f(this.f14365b, j, 1L);
        yv3 yv3Var = this.f14364a;
        yv3Var.getClass();
        long j2 = this.f14365b;
        if (j2 - j < j) {
            while (j2 > j) {
                yv3Var = yv3Var.f20047g;
                yv3Var.getClass();
                j2 -= (long) (yv3Var.f20043c - yv3Var.f20042b);
            }
            return yv3Var.f20041a[(int) ((((long) yv3Var.f20042b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = yv3Var.f20043c;
            int i2 = yv3Var.f20042b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return yv3Var.f20041a[(int) ((((long) i2) + j) - j3)];
            }
            yv3Var = yv3Var.f20046f;
            yv3Var.getClass();
            j3 = j4;
        }
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: a */
    public final C2714qs mo6858a() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p000.x34
    public final void close() {
    }

    @Override // p000.InterfaceC3105zs
    /* JADX INFO: renamed from: f */
    public final InterfaceC3105zs mo6860f() {
        return this;
    }

    @Override // p000.InterfaceC3105zs, p000.x34, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            yv3 yv3VarM9335a0 = m9335a0(1);
            int iMin = Math.min(i, 8192 - yv3VarM9335a0.f20043c);
            byteBuffer.get(yv3VarM9335a0.f20041a, yv3VarM9335a0.f20043c, iMin);
            i -= iMin;
            yv3VarM9335a0.f20043c += iMin;
        }
        this.f14365b += (long) iRemaining;
        return iRemaining;
    }

    @Override // p000.InterfaceC3105zs
    public final /* bridge */ /* synthetic */ InterfaceC3105zs writeInt(int i) {
        m12284writeInt(i);
        return this;
    }

    @Override // p000.InterfaceC3105zs
    public final InterfaceC3105zs write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        yv3 yv3Var = this.f14364a;
        if (yv3Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), yv3Var.f20043c - yv3Var.f20042b);
        byteBuffer.put(yv3Var.f20041a, yv3Var.f20042b, iMin);
        int i = yv3Var.f20042b + iMin;
        yv3Var.f20042b = i;
        this.f14365b -= (long) iMin;
        if (i == yv3Var.f20043c) {
            this.f14364a = yv3Var.m11762a();
            bw3.m1665a(yv3Var);
        }
        return iMin;
    }
}
