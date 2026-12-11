package p000;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c10 {

    /* JADX INFO: renamed from: f */
    public static final Logger f1936f = Logger.getLogger(c10.class.getName());

    /* JADX INFO: renamed from: g */
    public static final boolean f1937g = uo4.f17106e;

    /* JADX INFO: renamed from: a */
    public r55 f1938a;

    /* JADX INFO: renamed from: b */
    public final byte[] f1939b;

    /* JADX INFO: renamed from: c */
    public final int f1940c;

    /* JADX INFO: renamed from: d */
    public int f1941d;

    /* JADX INFO: renamed from: e */
    public final nk2 f1942e;

    public c10(nk2 nk2Var, int i) {
        if (i < 0) {
            C0522cg.m1952l("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.f1939b = new byte[iMax];
        this.f1940c = iMax;
        this.f1942e = nk2Var;
    }

    /* JADX INFO: renamed from: f */
    public static int m1735f(int i, C1454fu c1454fu) {
        int iM1737h = m1737h(i);
        int size = c1454fu.size();
        return m1738i(size) + size + iM1737h;
    }

    /* JADX INFO: renamed from: g */
    public static int m1736g(String str) {
        int length;
        try {
            length = cq4.m2762a(str);
        } catch (bq4 unused) {
            length = str.getBytes(ly1.f10266a).length;
        }
        return m1738i(length) + length;
    }

    /* JADX INFO: renamed from: h */
    public static int m1737h(int i) {
        return m1738i(i << 3);
    }

    /* JADX INFO: renamed from: i */
    public static int m1738i(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: j */
    public static int m1739j(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public final void m1740A(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iM1738i = m1738i(length);
            int i = iM1738i + length;
            int i2 = this.f1940c;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iMo1208j = cq4.f3208a.mo1208j(str, bArr, 0, length);
                m1743D(iMo1208j);
                m1754n(bArr, 0, iMo1208j);
                return;
            }
            if (i > i2 - this.f1941d) {
                m1751k();
            }
            int iM1738i2 = m1738i(str.length());
            int i3 = this.f1941d;
            byte[] bArr2 = this.f1939b;
            try {
                if (iM1738i2 == iM1738i) {
                    int i4 = i3 + iM1738i2;
                    this.f1941d = i4;
                    int iMo1208j2 = cq4.f3208a.mo1208j(str, bArr2, i4, i2 - i4);
                    this.f1941d = i3;
                    m1749d((iMo1208j2 - i3) - iM1738i2);
                    this.f1941d = iMo1208j2;
                } else {
                    int iM2762a = cq4.m2762a(str);
                    m1749d(iM2762a);
                    this.f1941d = cq4.f3208a.mo1208j(str, bArr2, this.f1941d, iM2762a);
                }
            } catch (bq4 e) {
                this.f1941d = i3;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new b10(e2);
            }
        } catch (bq4 e3) {
            f1936f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(ly1.f10266a);
            try {
                m1743D(bytes.length);
                m1764x(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e4) {
                throw new b10(e4);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m1741B(int i, int i2) {
        m1743D((i << 3) | i2);
    }

    /* JADX INFO: renamed from: C */
    public final void m1742C(int i, int i2) {
        m1752l(20);
        m1748c(i, 0);
        m1749d(i2);
    }

    /* JADX INFO: renamed from: D */
    public final void m1743D(int i) {
        m1752l(5);
        m1749d(i);
    }

    /* JADX INFO: renamed from: E */
    public final void m1744E(int i, long j) {
        m1752l(20);
        m1748c(i, 0);
        m1750e(j);
    }

    /* JADX INFO: renamed from: F */
    public final void m1745F(long j) {
        m1752l(10);
        m1750e(j);
    }

    /* JADX INFO: renamed from: a */
    public final void m1746a(int i) {
        int i2 = this.f1941d;
        int i3 = i2 + 1;
        this.f1941d = i3;
        byte[] bArr = this.f1939b;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f1941d = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f1941d = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f1941d = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    /* JADX INFO: renamed from: b */
    public final void m1747b(long j) {
        int i = this.f1941d;
        int i2 = i + 1;
        this.f1941d = i2;
        byte[] bArr = this.f1939b;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f1941d = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f1941d = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f1941d = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.f1941d = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.f1941d = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.f1941d = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f1941d = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    /* JADX INFO: renamed from: c */
    public final void m1748c(int i, int i2) {
        m1749d((i << 3) | i2);
    }

    /* JADX INFO: renamed from: d */
    public final void m1749d(int i) {
        boolean z = f1937g;
        byte[] bArr = this.f1939b;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f1941d;
                if (i2 == 0) {
                    this.f1941d = i3 + 1;
                    uo4.m10412j(bArr, i3, (byte) i);
                    return;
                } else {
                    this.f1941d = i3 + 1;
                    uo4.m10412j(bArr, i3, (byte) ((i | 128) & 255));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.f1941d;
                if (i4 == 0) {
                    this.f1941d = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.f1941d = i5 + 1;
                    bArr[i5] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1750e(long j) {
        boolean z = f1937g;
        byte[] bArr = this.f1939b;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.f1941d;
                if (j2 == 0) {
                    this.f1941d = i + 1;
                    uo4.m10412j(bArr, i, (byte) j);
                    return;
                } else {
                    this.f1941d = i + 1;
                    uo4.m10412j(bArr, i, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.f1941d;
                if (j3 == 0) {
                    this.f1941d = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.f1941d = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1751k() {
        this.f1942e.write(this.f1939b, 0, this.f1941d);
        this.f1941d = 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m1752l(int i) {
        if (this.f1940c - this.f1941d < i) {
            m1751k();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1753m(byte b) {
        if (this.f1941d == this.f1940c) {
            m1751k();
        }
        int i = this.f1941d;
        this.f1941d = i + 1;
        this.f1939b[i] = b;
    }

    /* JADX INFO: renamed from: n */
    public final void m1754n(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f1941d;
        int i4 = this.f1940c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f1939b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f1941d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f1941d = i4;
        m1751k();
        if (i7 > i4) {
            this.f1942e.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f1941d = i7;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1755o(int i, boolean z) {
        m1752l(11);
        m1748c(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f1941d;
        this.f1941d = i2 + 1;
        this.f1939b[i2] = b;
    }

    /* JADX INFO: renamed from: p */
    public final void m1756p(int i, C1454fu c1454fu) throws IOException {
        m1741B(i, 2);
        m1757q(c1454fu);
    }

    /* JADX INFO: renamed from: q */
    public final void m1757q(C1454fu c1454fu) throws IOException {
        m1743D(c1454fu.size());
        m1764x(c1454fu.f5404b, c1454fu.mo1648e(), c1454fu.size());
    }

    /* JADX INFO: renamed from: r */
    public final void m1758r(int i, int i2) {
        m1752l(14);
        m1748c(i, 5);
        m1746a(i2);
    }

    /* JADX INFO: renamed from: s */
    public final void m1759s(int i) {
        m1752l(4);
        m1746a(i);
    }

    /* JADX INFO: renamed from: t */
    public final void m1760t(int i, long j) {
        m1752l(18);
        m1748c(i, 1);
        m1747b(j);
    }

    /* JADX INFO: renamed from: u */
    public final void m1761u(long j) {
        m1752l(8);
        m1747b(j);
    }

    /* JADX INFO: renamed from: v */
    public final void m1762v(int i, int i2) {
        m1752l(20);
        m1748c(i, 0);
        if (i2 >= 0) {
            m1749d(i2);
        } else {
            m1750e(i2);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m1763w(int i) {
        if (i >= 0) {
            m1743D(i);
        } else {
            m1745F(i);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m1764x(byte[] bArr, int i, int i2) throws IOException {
        m1754n(bArr, i, i2);
    }

    /* JADX INFO: renamed from: y */
    public final void m1765y(int i, AbstractC2817t1 abstractC2817t1, wt3 wt3Var) {
        m1741B(i, 2);
        m1743D(abstractC2817t1.mo6711a(wt3Var));
        wt3Var.mo9545d(abstractC2817t1, this.f1938a);
    }

    /* JADX INFO: renamed from: z */
    public final void m1766z(int i, String str) throws IOException {
        m1741B(i, 2);
        m1740A(str);
    }
}
