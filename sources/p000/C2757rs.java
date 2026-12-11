package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import io.flutter.embedding.android.KeyboardMap;
import java.io.EOFException;

/* JADX INFO: renamed from: rs */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2757rs implements i44, y34 {

    /* JADX INFO: renamed from: a */
    public xv3 f14973a;

    /* JADX INFO: renamed from: b */
    public xv3 f14974b;

    /* JADX INFO: renamed from: c */
    public long f14975c;

    @Override // p000.y34
    /* JADX INFO: renamed from: C */
    public final void mo7525C(short s) {
        xv3 xv3VarM9637L = m9637L(2);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i = xv3VarM9637L.f19218c;
        bArr[i] = (byte) ((s >>> 8) & 255);
        bArr[i + 1] = (byte) (s & 255);
        xv3VarM9637L.f19218c = i + 2;
        this.f14975c += 2;
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: D */
    public final int mo4806D(byte[] bArr, int i, int i2) {
        bArr.getClass();
        nz1.m7906e(bArr.length, i, i2);
        xv3 xv3Var = this.f14973a;
        if (xv3Var == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, xv3Var.m11419b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = xv3Var.f19216a;
        int i4 = xv3Var.f19217b;
        AbstractC2606oe.m8090j(bArr2, i, i4, bArr, i4 + i3);
        xv3Var.f19217b += i3;
        this.f14975c -= (long) iMin;
        if (lh0.m7206E(xv3Var)) {
            m9640o();
        }
        return iMin;
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: F */
    public final void mo7526F(byte b) {
        xv3 xv3VarM9637L = m9637L(1);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i = xv3VarM9637L.f19218c;
        xv3VarM9637L.f19218c = i + 1;
        bArr[i] = b;
        this.f14975c++;
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: J */
    public final void mo4807J(uk3 uk3Var, long j) {
        uk3Var.getClass();
        if (j < 0) {
            C0522cg.m1951k(n32.m7631g(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.f14975c;
        if (j2 >= j) {
            uk3Var.write(this, j);
        } else {
            uk3Var.write(this, j2);
            throw new EOFException(n32.m7635k(n32.m7640p(j, "Buffer exhausted before writing ", " bytes. Only "), this.f14975c, " bytes were written."));
        }
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ xv3 m9637L(int i) {
        if (i < 1 || i > 8192) {
            C0522cg.m1951k(vc4.m10662o(i, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        xv3 xv3Var = this.f14974b;
        if (xv3Var == null) {
            xv3 xv3VarM2803b = cw3.m2803b();
            this.f14973a = xv3VarM2803b;
            this.f14974b = xv3VarM2803b;
            return xv3VarM2803b;
        }
        if (xv3Var.f19218c + i <= 8192 && xv3Var.f19220e) {
            return xv3Var;
        }
        xv3 xv3VarM2803b2 = cw3.m2803b();
        xv3Var.m11422e(xv3VarM2803b2);
        this.f14974b = xv3VarM2803b2;
        return xv3VarM2803b2;
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: M */
    public final void mo7527M(i44 i44Var, long j) throws EOFException {
        if (j < 0) {
            C0522cg.m1951k(n32.m7631g(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            long atMostTo = i44Var.readAtMostTo(this, j2);
            if (atMostTo == -1) {
                throw new EOFException(n32.m7635k(n32.m7640p(j, "Source exhausted before reading ", " bytes. Only "), j - j2, " were read."));
            }
            j2 -= atMostTo;
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m9638b() {
        long j = this.f14975c;
        if (j == 0) {
            return 0L;
        }
        xv3 xv3Var = this.f14974b;
        xv3Var.getClass();
        int i = xv3Var.f19218c;
        return (i >= 8192 || !xv3Var.f19220e) ? j : j - ((long) (i - xv3Var.f19217b));
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: d */
    public final void mo4809d(long j) {
        if (j < 0) {
            C0522cg.m1951k(ba0.m1372k(j, "byteCount: "));
            return;
        }
        if (this.f14975c >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.f14975c + ", required: " + j + ')');
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: e */
    public final boolean mo4810e() {
        return this.f14975c == 0;
    }

    /* JADX INFO: renamed from: i */
    public final byte m9639i(long j) {
        long j2 = 0;
        if (j < 0 || j >= this.f14975c) {
            C0522cg.m1949i(n32.m7635k(n32.m7640p(j, "position (", ") is not within the range [0..size("), this.f14975c, "))"));
            return (byte) 0;
        }
        xv3 xv3Var = this.f14973a;
        if (j == 0) {
            xv3Var.getClass();
            return xv3Var.m11420c(0);
        }
        xv3Var.getClass();
        long j3 = this.f14975c;
        if (j3 - j < j) {
            xv3 xv3Var2 = this.f14974b;
            while (xv3Var2 != null && j3 > j) {
                j3 -= (long) (xv3Var2.f19218c - xv3Var2.f19217b);
                if (j3 <= j) {
                    break;
                }
                xv3Var2 = xv3Var2.f19222g;
            }
            xv3Var2.getClass();
            return xv3Var2.m11420c((int) (j - j3));
        }
        xv3 xv3Var3 = this.f14973a;
        while (xv3Var3 != null) {
            long j4 = ((long) (xv3Var3.f19218c - xv3Var3.f19217b)) + j2;
            if (j4 > j) {
                break;
            }
            xv3Var3 = xv3Var3.f19221f;
            j2 = j4;
        }
        xv3Var3.getClass();
        return xv3Var3.m11420c((int) (j - j2));
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: k */
    public final long mo4811k(uk3 uk3Var) {
        uk3Var.getClass();
        long j = this.f14975c;
        if (j > 0) {
            uk3Var.write(this, j);
        }
        return j;
    }

    /* JADX INFO: renamed from: o */
    public final void m9640o() {
        xv3 xv3Var = this.f14973a;
        xv3Var.getClass();
        xv3 xv3Var2 = xv3Var.f19221f;
        this.f14973a = xv3Var2;
        if (xv3Var2 == null) {
            this.f14974b = null;
        } else {
            xv3Var2.f19222g = null;
        }
        xv3Var.f19221f = null;
        cw3.m2802a(xv3Var);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m9641p() {
        xv3 xv3Var = this.f14974b;
        xv3Var.getClass();
        xv3 xv3Var2 = xv3Var.f19222g;
        this.f14974b = xv3Var2;
        if (xv3Var2 == null) {
            this.f14973a = null;
        } else {
            xv3Var2.f19221f = null;
        }
        xv3Var.f19222g = null;
        cw3.m2802a(xv3Var);
    }

    @Override // p000.i44
    public final nl3 peek() {
        return new nl3(new ga3(this));
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: r */
    public final long mo7530r(vk3 vk3Var) {
        vk3Var.getClass();
        long j = 0;
        while (true) {
            long atMostTo = vk3Var.readAtMostTo(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (atMostTo == -1) {
                return j;
            }
            j += atMostTo;
        }
    }

    @Override // p000.vk3
    public final long readAtMostTo(C2757rs c2757rs, long j) {
        c2757rs.getClass();
        if (j < 0) {
            C0522cg.m1951k(n32.m7631g(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.f14975c;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c2757rs.write(this, j);
        return j;
    }

    @Override // p000.i44
    public final byte readByte() throws EOFException {
        xv3 xv3Var = this.f14973a;
        if (xv3Var == null) {
            m9642z(1L);
            throw null;
        }
        int iM11419b = xv3Var.m11419b();
        if (iM11419b == 0) {
            m9640o();
            return readByte();
        }
        byte[] bArr = xv3Var.f19216a;
        int i = xv3Var.f19217b;
        xv3Var.f19217b = i + 1;
        byte b = bArr[i];
        this.f14975c--;
        if (iM11419b == 1) {
            m9640o();
        }
        return b;
    }

    @Override // p000.i44
    public final int readInt() throws EOFException {
        xv3 xv3Var = this.f14973a;
        if (xv3Var == null) {
            m9642z(4L);
            throw null;
        }
        int iM11419b = xv3Var.m11419b();
        if (iM11419b < 4) {
            mo4809d(4L);
            if (iM11419b == 0) {
                m9640o();
                return readInt();
            }
            return (readShort() & 65535) | (readShort() << 16);
        }
        byte[] bArr = xv3Var.f19216a;
        int i = xv3Var.f19217b;
        int i2 = (bArr[i + 3] & 255) | ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        xv3Var.f19217b = i + 4;
        this.f14975c -= 4;
        if (iM11419b == 4) {
            m9640o();
        }
        return i2;
    }

    @Override // p000.i44
    public final long readLong() throws EOFException {
        xv3 xv3Var = this.f14973a;
        if (xv3Var == null) {
            m9642z(8L);
            throw null;
        }
        int iM11419b = xv3Var.m11419b();
        if (iM11419b < 8) {
            mo4809d(8L);
            if (iM11419b != 0) {
                return (((long) readInt()) << 32) | (((long) readInt()) & KeyboardMap.kValueMask);
            }
            m9640o();
            return readLong();
        }
        byte[] bArr = xv3Var.f19216a;
        int i = xv3Var.f19217b;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8) | (((long) bArr[i + 7]) & 255);
        xv3Var.f19217b = i + 8;
        this.f14975c -= 8;
        if (iM11419b == 8) {
            m9640o();
        }
        return j;
    }

    @Override // p000.i44
    public final short readShort() throws EOFException {
        xv3 xv3Var = this.f14973a;
        if (xv3Var == null) {
            m9642z(2L);
            throw null;
        }
        int iM11419b = xv3Var.m11419b();
        if (iM11419b < 2) {
            mo4809d(2L);
            if (iM11419b == 0) {
                m9640o();
                return readShort();
            }
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = xv3Var.f19216a;
        int i = xv3Var.f19217b;
        short s = (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
        xv3Var.f19217b = i + 2;
        this.f14975c -= 2;
        if (iM11419b == 2) {
            m9640o();
        }
        return s;
    }

    @Override // p000.i44
    public final boolean request(long j) {
        if (j >= 0) {
            return this.f14975c >= j;
        }
        C0522cg.m1951k(n32.m7631g(j, "byteCount: ", " < 0"));
        return false;
    }

    public final void skip(long j) {
        if (j < 0) {
            C0522cg.m1951k(n32.m7631g(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            xv3 xv3Var = this.f14973a;
            if (xv3Var == null) {
                throw new EOFException(n32.m7631g(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, xv3Var.f19218c - xv3Var.f19217b);
            long j3 = iMin;
            this.f14975c -= j3;
            j2 -= j3;
            int i = xv3Var.f19217b + iMin;
            xv3Var.f19217b = i;
            if (i == xv3Var.f19218c) {
                m9640o();
            }
        }
    }

    public final String toString() {
        long j = this.f14975c;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.f14975c > 64 ? 1 : 0));
        int i = 0;
        for (xv3 xv3Var = this.f14973a; xv3Var != null; xv3Var = xv3Var.f19221f) {
            int i2 = 0;
            while (i < iMin && i2 < xv3Var.m11419b()) {
                int i3 = i2 + 1;
                byte bM11420c = xv3Var.m11420c(i2);
                i++;
                char[] cArr = nz1.f11481d;
                sb.append(cArr[(bM11420c >> 4) & 15]);
                sb.append(cArr[bM11420c & 15]);
                i2 = i3;
            }
        }
        if (this.f14975c > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.f14975c + " hex=" + ((Object) sb) + ')';
    }

    @Override // p000.uk3
    public final void write(C2757rs c2757rs, long j) {
        xv3 xv3VarM2803b;
        c2757rs.getClass();
        if (c2757rs == this) {
            C0522cg.m1952l("source == this");
            return;
        }
        nz1.m7908g(c2757rs.f14975c, 0L, j);
        while (j > 0) {
            xv3 xv3Var = c2757rs.f14973a;
            xv3Var.getClass();
            int i = 0;
            if (j < xv3Var.m11419b()) {
                xv3 xv3Var2 = this.f14974b;
                if (xv3Var2 != null && xv3Var2.f19220e) {
                    long j2 = ((long) xv3Var2.f19218c) + j;
                    dm3 dm3Var = xv3Var2.f19219d;
                    if (j2 - ((long) ((dm3Var == null || dm3Var.f3812a <= 0) ? xv3Var2.f19217b : 0)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        xv3 xv3Var3 = c2757rs.f14973a;
                        xv3Var3.getClass();
                        xv3Var3.m11424g(xv3Var2, (int) j);
                        c2757rs.f14975c -= j;
                        this.f14975c += j;
                        return;
                    }
                }
                xv3 xv3Var4 = c2757rs.f14973a;
                xv3Var4.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > xv3Var4.f19218c - xv3Var4.f19217b) {
                    C0522cg.m1952l("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    xv3VarM2803b = xv3Var4.m11423f();
                } else {
                    xv3VarM2803b = cw3.m2803b();
                    byte[] bArr = xv3Var4.f19216a;
                    byte[] bArr2 = xv3VarM2803b.f19216a;
                    int i3 = xv3Var4.f19217b;
                    AbstractC2606oe.m8096m(bArr, bArr2, 0, i3, i3 + i2, 2);
                }
                xv3VarM2803b.f19218c = xv3VarM2803b.f19217b + i2;
                xv3Var4.f19217b += i2;
                xv3 xv3Var5 = xv3Var4.f19222g;
                if (xv3Var5 != null) {
                    xv3Var5.m11422e(xv3VarM2803b);
                } else {
                    xv3VarM2803b.f19221f = xv3Var4;
                    xv3Var4.f19222g = xv3VarM2803b;
                }
                c2757rs.f14973a = xv3VarM2803b;
            }
            xv3 xv3Var6 = c2757rs.f14973a;
            xv3Var6.getClass();
            long jM11419b = xv3Var6.m11419b();
            xv3 xv3VarM11421d = xv3Var6.m11421d();
            c2757rs.f14973a = xv3VarM11421d;
            if (xv3VarM11421d == null) {
                c2757rs.f14974b = null;
            }
            if (this.f14973a == null) {
                this.f14973a = xv3Var6;
                this.f14974b = xv3Var6;
            } else {
                xv3 xv3Var7 = this.f14974b;
                xv3Var7.getClass();
                xv3Var7.m11422e(xv3Var6);
                xv3 xv3Var8 = xv3Var6.f19222g;
                if (xv3Var8 == null) {
                    C0522cg.m1953m("cannot compact");
                    return;
                }
                if (xv3Var8.f19220e) {
                    int i4 = xv3Var6.f19218c - xv3Var6.f19217b;
                    int i5 = 8192 - xv3Var8.f19218c;
                    xv3Var8.getClass();
                    dm3 dm3Var2 = xv3Var8.f19219d;
                    if (dm3Var2 == null || dm3Var2.f3812a <= 0) {
                        xv3 xv3Var9 = xv3Var6.f19222g;
                        xv3Var9.getClass();
                        i = xv3Var9.f19217b;
                    }
                    if (i4 <= i5 + i) {
                        xv3 xv3Var10 = xv3Var6.f19222g;
                        xv3Var10.getClass();
                        xv3Var6.m11424g(xv3Var10, i4);
                        if (xv3Var6.m11421d() != null) {
                            C0522cg.m1953m("Check failed.");
                            return;
                        } else {
                            cw3.m2802a(xv3Var6);
                            xv3Var6 = xv3Var10;
                        }
                    }
                }
                this.f14974b = xv3Var6;
                if (xv3Var6.f19222g == null) {
                    this.f14973a = xv3Var6;
                }
            }
            c2757rs.f14975c -= jM11419b;
            this.f14975c += jM11419b;
            j -= jM11419b;
        }
    }

    @Override // p000.y34
    public final void writeInt(int i) {
        xv3 xv3VarM9637L = m9637L(4);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i2 = xv3VarM9637L.f19218c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        xv3VarM9637L.f19218c = i2 + 4;
        this.f14975c += 4;
    }

    @Override // p000.y34
    public final void writeLong(long j) {
        xv3 xv3VarM9637L = m9637L(8);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i = xv3VarM9637L.f19218c;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        xv3VarM9637L.f19218c = i + 8;
        this.f14975c += 8;
    }

    /* JADX INFO: renamed from: z */
    public final void m9642z(long j) throws EOFException {
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.f14975c + ", required: " + j + ')');
    }

    @Override // p000.i44
    /* JADX INFO: renamed from: a */
    public final C2757rs mo4808a() {
        return this;
    }

    @Override // java.lang.AutoCloseable, p000.uk3
    public final void close() {
    }

    @Override // p000.uk3, java.io.Flushable
    public final void flush() {
    }

    @Override // p000.y34
    /* JADX INFO: renamed from: q */
    public final void mo7529q() {
    }

    @Override // p000.y34
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        nz1.m7906e(bArr.length, i, i2);
        int i3 = i;
        while (i3 < i2) {
            xv3 xv3VarM9637L = m9637L(1);
            int iMin = Math.min(i2 - i3, xv3VarM9637L.m11418a()) + i3;
            AbstractC2606oe.m8090j(bArr, xv3VarM9637L.f19218c, i3, xv3VarM9637L.f19216a, iMin);
            xv3VarM9637L.f19218c = (iMin - i3) + xv3VarM9637L.f19218c;
            i3 = iMin;
        }
        this.f14975c += (long) (i2 - i);
    }
}
