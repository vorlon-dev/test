package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a95 extends j95 {

    /* JADX INFO: renamed from: c */
    public final byte[] f170c;

    /* JADX INFO: renamed from: d */
    public final int f171d;

    /* JADX INFO: renamed from: e */
    public int f172e;

    public a95(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            C0522cg.m1952l(n32.m7628d(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.f170c = bArr;
        this.f172e = 0;
        this.f171d = i;
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: c */
    public final void mo246c(byte[] bArr, int i, int i2) throws b10 {
        m266w(bArr, i, i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: d */
    public final void mo247d(int i, int i2) throws b10 {
        mo261r((i << 3) | i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: e */
    public final void mo248e(int i, int i2) throws b10 {
        mo261r(i << 3);
        mo260q(i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: f */
    public final void mo249f(int i, int i2) throws b10 {
        mo261r(i << 3);
        mo261r(i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: g */
    public final void mo250g(int i, int i2) throws b10 {
        mo261r((i << 3) | 5);
        mo262s(i2);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: h */
    public final void mo251h(int i, long j) throws b10 {
        mo261r(i << 3);
        mo263t(j);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: i */
    public final void mo252i(int i, long j) throws b10 {
        mo261r((i << 3) | 1);
        mo264u(j);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: j */
    public final void mo253j(int i, boolean z) throws b10 {
        mo261r(i << 3);
        mo259p(z ? (byte) 1 : (byte) 0);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: k */
    public final void mo254k(int i, String str) throws b10 {
        mo261r((i << 3) | 2);
        mo265v(str);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: l */
    public final void mo255l(int i, v85 v85Var) throws b10 {
        mo261r((i << 3) | 2);
        mo256m(v85Var);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: m */
    public final void mo256m(v85 v85Var) throws b10 {
        mo261r(v85Var.mo9762b());
        v85Var.mo9765e(this);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: n */
    public final void mo257n(int i, byte[] bArr) throws b10 {
        mo261r(i);
        m266w(bArr, 0, i);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: o */
    public final void mo258o(o85 o85Var) throws b10 {
        aa5 aa5Var = (aa5) o85Var;
        mo261r(aa5Var.m284m());
        aa5Var.m277f(this);
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: p */
    public final void mo259p(byte b) throws b10 {
        int i = this.f172e;
        try {
            int i2 = i + 1;
            try {
                this.f170c[i] = b;
                this.f172e = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new b10(i, this.f171d, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: q */
    public final void mo260q(int i) throws b10 {
        if (i >= 0) {
            mo261r(i);
        } else {
            mo263t(i);
        }
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: r */
    public final void mo261r(int i) throws b10 {
        int i2;
        int i3 = this.f172e;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.f170c;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.f172e = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new b10(i2, this.f171d, 1, e);
                }
            }
            throw new b10(i2, this.f171d, 1, e);
        }
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: s */
    public final void mo262s(int i) throws b10 {
        int i2 = this.f172e;
        try {
            byte[] bArr = this.f170c;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f172e = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new b10(i2, this.f171d, 4, e);
        }
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: t */
    public final void mo263t(long j) throws b10 {
        int i;
        int i2 = this.f172e;
        byte[] bArr = this.f170c;
        int i3 = this.f171d;
        if (!j95.f8292b || i3 - i2 < 10) {
            while ((j & (-128)) != 0) {
                int i4 = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j) | 128);
                    j >>>= 7;
                    i2 = i4;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i = i4;
                    throw new b10(i, i3, 1, e);
                }
            }
            i = i2 + 1;
            try {
                bArr[i2] = (byte) j;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
                throw new b10(i, i3, 1, e);
            }
        } else {
            while ((j & (-128)) != 0) {
                mc5.m7461k(bArr, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            mc5.m7461k(bArr, i2, (byte) j);
        }
        this.f172e = i;
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: u */
    public final void mo264u(long j) throws b10 {
        int i = this.f172e;
        try {
            byte[] bArr = this.f170c;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f172e = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new b10(i, this.f171d, 8, e);
        }
    }

    @Override // p000.j95
    /* JADX INFO: renamed from: v */
    public final void mo265v(String str) throws b10 {
        int i = this.f172e;
        try {
            int iM6370a = j95.m6370a(str.length() * 3);
            int iM6370a2 = j95.m6370a(str.length());
            byte[] bArr = this.f170c;
            if (iM6370a2 != iM6370a) {
                mo261r(rc5.m9495b(str));
                int i2 = this.f172e;
                this.f172e = rc5.m9496c(str, bArr, i2, bArr.length - i2);
            } else {
                int i3 = i + iM6370a2;
                this.f172e = i3;
                int iM9496c = rc5.m9496c(str, bArr, i3, bArr.length - i3);
                this.f172e = i;
                mo261r((iM9496c - i) - iM6370a2);
                this.f172e = iM9496c;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new b10(e);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m266w(byte[] bArr, int i, int i2) throws b10 {
        try {
            System.arraycopy(bArr, i, this.f170c, this.f172e, i2);
            this.f172e += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new b10(this.f172e, this.f171d, i2, e);
        }
    }

    /* JADX INFO: renamed from: x */
    public final int m267x() {
        return this.f171d - this.f172e;
    }
}
