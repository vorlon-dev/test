package p000;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gh5 extends xj0 {

    /* JADX INFO: renamed from: b */
    public final byte[] f5918b;

    /* JADX INFO: renamed from: c */
    public final int f5919c;

    /* JADX INFO: renamed from: d */
    public int f5920d;

    /* JADX INFO: renamed from: e */
    public final ByteArrayOutputStream f5921e;

    public gh5(ByteArrayOutputStream byteArrayOutputStream, int i) {
        this.f5921e = byteArrayOutputStream;
        if (i < 0) {
            C0522cg.m1952l("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.f5918b = new byte[iMax];
        this.f5919c = iMax;
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: D */
    public final void mo3090D(int i) throws IOException {
        m4182V(5);
        m4181U(i);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: E */
    public final void mo3091E(int i, int i2) throws IOException {
        mo3090D((i << 3) | i2);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: J */
    public final void mo3092J(int i, int i2) throws IOException {
        m4182V(20);
        m4183W(i, 0);
        m4181U(i2);
    }

    /* JADX INFO: renamed from: P */
    public final void m4176P(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f5920d;
        int i4 = this.f5919c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.f5918b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f5920d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f5920d = i4;
        m4177Q();
        if (i7 > i4) {
            this.f5921e.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f5920d = i7;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m4177Q() throws IOException {
        this.f5921e.write(this.f5918b, 0, this.f5920d);
        this.f5920d = 0;
    }

    /* JADX INFO: renamed from: R */
    public final void m4178R(long j) {
        int i = this.f5920d;
        byte[] bArr = this.f5918b;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.f5920d = i + 8;
    }

    /* JADX INFO: renamed from: S */
    public final void m4179S(int i) {
        int i2 = this.f5920d;
        byte[] bArr = this.f5918b;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = i >> 24;
        this.f5920d = i2 + 4;
    }

    /* JADX INFO: renamed from: T */
    public final void m4180T(long j) {
        int i = this.f5920d;
        long j2 = j & (-128);
        byte[] bArr = this.f5918b;
        if (j2 == 0) {
            bArr[i] = (byte) j;
            this.f5920d = i + 1;
            return;
        }
        bArr[i] = (byte) (((int) j) | 128);
        long j3 = j >>> 7;
        if ((j3 & (-128)) == 0) {
            bArr[i + 1] = (byte) j3;
            this.f5920d = i + 2;
            return;
        }
        bArr[i + 1] = (byte) (((int) j3) | 128);
        long j4 = j >>> 14;
        if ((j4 & (-128)) == 0) {
            bArr[i + 2] = (byte) j4;
            this.f5920d = i + 3;
            return;
        }
        bArr[i + 2] = (byte) (((int) j4) | 128);
        long j5 = j >>> 21;
        if ((j5 & (-128)) == 0) {
            bArr[i + 3] = (byte) j5;
            this.f5920d = i + 4;
            return;
        }
        bArr[i + 3] = (byte) (((int) j5) | 128);
        long j6 = j >>> 28;
        if ((j6 & (-128)) == 0) {
            bArr[i + 4] = (byte) j6;
            this.f5920d = i + 5;
            return;
        }
        bArr[i + 4] = (byte) (((int) j6) | 128);
        long j7 = j >>> 35;
        if ((j7 & (-128)) == 0) {
            bArr[i + 5] = (byte) j7;
            this.f5920d = i + 6;
            return;
        }
        bArr[i + 5] = (byte) (((int) j7) | 128);
        long j8 = j >>> 42;
        if ((j8 & (-128)) == 0) {
            bArr[i + 6] = (byte) j8;
            this.f5920d = i + 7;
            return;
        }
        bArr[i + 6] = (byte) (((int) j8) | 128);
        long j9 = j >>> 49;
        if ((j9 & (-128)) == 0) {
            bArr[i + 7] = (byte) j9;
            this.f5920d = i + 8;
            return;
        }
        bArr[i + 7] = (byte) (((int) j9) | 128);
        long j10 = j >>> 56;
        if (((-128) & j10) == 0) {
            bArr[i + 8] = (byte) j10;
            this.f5920d = i + 9;
        } else {
            bArr[i + 8] = (byte) (((int) j10) | 128);
            bArr[i + 9] = (byte) (j >>> 63);
            this.f5920d = i + 10;
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m4181U(int i) {
        int i2 = this.f5920d;
        int i3 = i & (-128);
        byte[] bArr = this.f5918b;
        if (i3 == 0) {
            bArr[i2] = (byte) i;
            this.f5920d = i2 + 1;
            return;
        }
        bArr[i2] = (byte) (i | 128);
        int i4 = i >>> 7;
        if ((i4 & (-128)) == 0) {
            bArr[i2 + 1] = (byte) i4;
            this.f5920d = i2 + 2;
            return;
        }
        bArr[i2 + 1] = (byte) (i4 | 128);
        int i5 = i >>> 14;
        if ((i5 & (-128)) == 0) {
            bArr[i2 + 2] = (byte) i5;
            this.f5920d = i2 + 3;
            return;
        }
        bArr[i2 + 2] = (byte) (i5 | 128);
        int i6 = i >>> 21;
        if ((i6 & (-128)) == 0) {
            bArr[i2 + 3] = (byte) i6;
            this.f5920d = i2 + 4;
        } else {
            bArr[i2 + 3] = (byte) (i6 | 128);
            bArr[i2 + 4] = (byte) (i >>> 28);
            this.f5920d = i2 + 5;
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m4182V(int i) throws IOException {
        if (this.f5919c - this.f5920d < i) {
            m4177Q();
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m4183W(int i, int i2) {
        m4181U((i << 3) | i2);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: l */
    public final void mo3094l(byte b) throws IOException {
        if (this.f5920d == this.f5919c) {
            m4177Q();
        }
        int i = this.f5920d;
        this.f5918b[i] = b;
        this.f5920d = i + 1;
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: m */
    public final void mo3095m(int i) throws IOException {
        m4182V(4);
        m4179S(i);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: n */
    public final void mo3096n(int i, int i2) throws IOException {
        m4182V(14);
        m4183W(i, 5);
        m4179S(i2);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: o */
    public final void mo3097o(int i, long j) throws IOException {
        m4182V(18);
        m4183W(i, 1);
        m4178R(j);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: p */
    public final void mo3098p(int i, String str) throws IOException {
        mo3091E(i, 2);
        int length = str.length() * 3;
        int iM11316H = xj0.m11316H(length);
        int i2 = iM11316H + length;
        int i3 = this.f5919c;
        if (i2 > i3) {
            byte[] bArr = new byte[length];
            int iM4197L = gk5.m4197L(str, bArr, 0, length);
            mo3090D(iM4197L);
            m4176P(bArr, 0, iM4197L);
            return;
        }
        if (i2 > i3 - this.f5920d) {
            m4177Q();
        }
        int iM11316H2 = xj0.m11316H(str.length());
        int i4 = this.f5920d;
        byte[] bArr2 = this.f5918b;
        try {
            if (iM11316H2 != iM11316H) {
                int iM4196K = gk5.m4196K(str);
                m4181U(iM4196K);
                this.f5920d = gk5.m4197L(str, bArr2, this.f5920d, iM4196K);
            } else {
                int i5 = i4 + iM11316H2;
                this.f5920d = i5;
                int iM4197L2 = gk5.m4197L(str, bArr2, i5, i3 - i5);
                this.f5920d = i4;
                m4181U((iM4197L2 - i4) - iM11316H2);
                this.f5920d = iM4197L2;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new b10(e);
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: q */
    public final void mo3099q(int i, xg5 xg5Var) throws IOException {
        mo3091E(i, 2);
        mo3090D(xg5Var.mo372b());
        xg5Var.mo376j(this);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: r */
    public final void mo3100r(int i, boolean z) throws IOException {
        m4182V(11);
        m4183W(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f5920d;
        this.f5918b[i2] = b;
        this.f5920d = i2 + 1;
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: s */
    public final void mo3101s(long j) throws IOException {
        m4182V(8);
        m4178R(j);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: u */
    public final void mo3102u(byte[] bArr, int i, int i2) throws IOException {
        m4176P(bArr, i, i2);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: w */
    public final void mo3103w(int i) throws IOException {
        if (i >= 0) {
            mo3090D(i);
        } else {
            mo3106z(i);
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: x */
    public final void mo3104x(int i, int i2) throws IOException {
        m4182V(20);
        m4183W(i, 0);
        if (i2 >= 0) {
            m4181U(i2);
        } else {
            m4180T(i2);
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: y */
    public final void mo3105y(int i, long j) throws IOException {
        m4182V(20);
        m4183W(i, 0);
        m4180T(j);
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: z */
    public final void mo3106z(long j) throws IOException {
        m4182V(10);
        m4180T(j);
    }
}
