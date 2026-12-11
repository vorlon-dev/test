package p000;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c95 extends j95 {

    /* JADX INFO: renamed from: c */
    public final byte[] f2129c;

    /* JADX INFO: renamed from: d */
    public final int f2130d;

    /* JADX INFO: renamed from: e */
    public int f2131e;

    /* JADX INFO: renamed from: f */
    public final OutputStream f2132f;

    public c95(OutputStream outputStream, int i) {
        if (outputStream == null) {
            C0522cg.m1954n("out");
            throw null;
        }
        this.f2132f = outputStream;
        if (i < 0) {
            C0522cg.m1952l("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.f2129c = bArr;
        this.f2130d = bArr.length;
    }

    /* JADX INFO: renamed from: A */
    public final void m1879A(int i) {
        if (this.f2130d - this.f2131e < i) {
            m1880B();
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m1880B() {
        this.f2132f.write(this.f2129c, 0, this.f2131e);
        this.f2131e = 0;
    }

    /* JADX INFO: renamed from: C */
    public final void m1881C(int i) {
        boolean z = j95.f8292b;
        byte[] bArr = this.f2129c;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f2131e;
                if (i2 == 0) {
                    this.f2131e = i3 + 1;
                    mc5.m7461k(bArr, i3, (byte) i);
                    return;
                } else {
                    this.f2131e = i3 + 1;
                    mc5.m7461k(bArr, i3, (byte) (i | 128));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.f2131e;
                if (i4 == 0) {
                    this.f2131e = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.f2131e = i5 + 1;
                    bArr[i5] = (byte) (i | 128);
                    i >>>= 7;
                }
            }
        }
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: c */
    public final void mo246c(byte[] bArr, int i, int i2) throws IOException {
        m1885z(bArr, i, i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: d */
    public final void mo247d(int i, int i2) {
        mo261r((i << 3) | i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: e */
    public final void mo248e(int i, int i2) {
        m1879A(20);
        m1881C(i << 3);
        if (i2 >= 0) {
            m1881C(i2);
        } else {
            m1882w(i2);
        }
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: f */
    public final void mo249f(int i, int i2) {
        m1879A(20);
        m1881C(i << 3);
        m1881C(i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: g */
    public final void mo250g(int i, int i2) {
        m1879A(14);
        m1881C((i << 3) | 5);
        m1883x(i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: h */
    public final void mo251h(int i, long j) {
        m1879A(20);
        m1881C(i << 3);
        m1882w(j);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: i */
    public final void mo252i(int i, long j) {
        m1879A(18);
        m1881C((i << 3) | 1);
        m1884y(j);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: j */
    public final void mo253j(int i, boolean z) {
        m1879A(11);
        m1881C(i << 3);
        int i2 = this.f2131e;
        this.f2129c[i2] = z ? (byte) 1 : (byte) 0;
        this.f2131e = i2 + 1;
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: k */
    public final void mo254k(int i, String str) throws IOException {
        mo261r((i << 3) | 2);
        mo265v(str);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: l */
    public final void mo255l(int i, v85 v85Var) {
        mo261r((i << 3) | 2);
        mo256m(v85Var);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: m */
    public final void mo256m(v85 v85Var) {
        mo261r(v85Var.mo9762b());
        v85Var.mo9765e(this);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: n */
    public final void mo257n(int i, byte[] bArr) throws IOException {
        mo261r(i);
        m1885z(bArr, 0, i);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: o */
    public final void mo258o(o85 o85Var) {
        aa5 aa5Var = (aa5) o85Var;
        mo261r(aa5Var.m284m());
        aa5Var.m277f(this);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: p */
    public final void mo259p(byte b) {
        if (this.f2131e == this.f2130d) {
            m1880B();
        }
        int i = this.f2131e;
        this.f2129c[i] = b;
        this.f2131e = i + 1;
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: q */
    public final void mo260q(int i) {
        if (i >= 0) {
            mo261r(i);
        } else {
            mo263t(i);
        }
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: r */
    public final void mo261r(int i) {
        m1879A(5);
        m1881C(i);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: s */
    public final void mo262s(int i) {
        m1879A(4);
        m1883x(i);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: t */
    public final void mo263t(long j) {
        m1879A(10);
        m1882w(j);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: u */
    public final void mo264u(long j) {
        m1879A(8);
        m1884y(j);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: v */
    public final void mo265v(String str) throws IOException {
        int length = str.length() * 3;
        int iM6370a = j95.m6370a(length);
        int i = iM6370a + length;
        int i2 = this.f2130d;
        if (i > i2) {
            byte[] bArr = new byte[length];
            int iM9496c = rc5.m9496c(str, bArr, 0, length);
            mo261r(iM9496c);
            m1885z(bArr, 0, iM9496c);
            return;
        }
        if (i > i2 - this.f2131e) {
            m1880B();
        }
        int iM6370a2 = j95.m6370a(str.length());
        int i3 = this.f2131e;
        byte[] bArr2 = this.f2129c;
        try {
            if (iM6370a2 == iM6370a) {
                int i4 = i3 + iM6370a2;
                this.f2131e = i4;
                int iM9496c2 = rc5.m9496c(str, bArr2, i4, i2 - i4);
                this.f2131e = i3;
                m1881C((iM9496c2 - i3) - iM6370a2);
                this.f2131e = iM9496c2;
            } else {
                int iM9495b = rc5.m9495b(str);
                m1881C(iM9495b);
                this.f2131e = rc5.m9496c(str, bArr2, this.f2131e, iM9495b);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new b10(e);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m1882w(long j) {
        boolean z = j95.f8292b;
        byte[] bArr = this.f2129c;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = (int) j;
                int i2 = this.f2131e;
                if (j2 == 0) {
                    this.f2131e = i2 + 1;
                    mc5.m7461k(bArr, i2, (byte) i);
                    return;
                } else {
                    this.f2131e = i2 + 1;
                    mc5.m7461k(bArr, i2, (byte) (i | 128));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i3 = (int) j;
                int i4 = this.f2131e;
                if (j3 == 0) {
                    this.f2131e = i4 + 1;
                    bArr[i4] = (byte) i3;
                    return;
                } else {
                    this.f2131e = i4 + 1;
                    bArr[i4] = (byte) (i3 | 128);
                    j >>>= 7;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m1883x(int i) {
        int i2 = this.f2131e;
        byte[] bArr = this.f2129c;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f2131e = i2 + 4;
    }

    /* JADX INFO: renamed from: y */
    public final void m1884y(long j) {
        int i = this.f2131e;
        byte[] bArr = this.f2129c;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.f2131e = i + 8;
    }

    /* JADX INFO: renamed from: z */
    public final void m1885z(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f2131e;
        int i4 = this.f2130d;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f2129c;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f2131e += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        this.f2131e = i4;
        m1880B();
        int i7 = i2 - i5;
        if (i7 > i4) {
            this.f2132f.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f2131e = i7;
        }
    }
}
