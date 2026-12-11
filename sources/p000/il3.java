package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class il3 extends AbstractC3023y0 {

    /* JADX INFO: renamed from: e */
    public final sy1 f7292e;

    /* JADX INFO: renamed from: f */
    public final char[] f7293f;

    /* JADX INFO: renamed from: g */
    public int f7294g = 128;

    /* JADX INFO: renamed from: h */
    public final C2741rd f7295h;

    public il3(sy1 sy1Var, char[] cArr) {
        this.f7292e = sy1Var;
        this.f7293f = cArr;
        this.f7295h = new C2741rd(cArr);
        m4957C(0);
    }

    /* JADX INFO: renamed from: C */
    public final void m4957C(int i) {
        C2741rd c2741rd = this.f7295h;
        char[] cArr = c2741rd.f14696a;
        if (i != 0) {
            int i2 = this.f19302a;
            System.arraycopy(cArr, i2, cArr, 0, (i2 + i) - i2);
        }
        int i3 = c2741rd.f14697b;
        while (i != i3) {
            int iMo6737b = this.f7292e.mo6737b(cArr, i, i3 - i);
            if (iMo6737b == -1) {
                c2741rd.f14697b = Math.min(c2741rd.f14696a.length, i);
                this.f7294g = -1;
                break;
            }
            i += iMo6737b;
        }
        this.f19302a = 0;
    }

    /* JADX INFO: renamed from: D */
    public final void m4958D() {
        C2498lx c2498lx = C2498lx.f10237d;
        c2498lx.getClass();
        char[] cArr = this.f7293f;
        cArr.getClass();
        if (cArr.length == 16384) {
            c2498lx.m6970x(cArr);
            return;
        }
        throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + cArr.length).toString());
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: b */
    public final void mo4959b(int i, int i2) {
        this.f19305d.append(this.f7295h.f14696a, i, i2 - i);
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: c */
    public boolean mo1853c() {
        mo4960n();
        int i = this.f19302a;
        while (true) {
            int iMo1859x = mo1859x(i);
            if (iMo1859x == -1) {
                this.f19302a = iMo1859x;
                return false;
            }
            char c = this.f7295h.f14696a[iMo1859x];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.f19302a = iMo1859x;
                return AbstractC3023y0.m11431t(c);
            }
            i = iMo1859x + 1;
        }
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: e */
    public final String mo1854e() {
        mo1856h('\"');
        int i = this.f19302a;
        C2741rd c2741rd = this.f7295h;
        int i2 = c2741rd.f14697b;
        char[] cArr = c2741rd.f14696a;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int iMo1859x = mo1859x(i);
            int i4 = this.f19302a;
            if (iMo1859x != -1) {
                return m11439k(c2741rd, i4, iMo1859x);
            }
            int i5 = i4 - 1;
            AbstractC3023y0.m11430q(this, n32.m7633i("Expected quotation mark '\"', but had '", (i4 == c2741rd.f14697b || i5 < 0) ? "EOF" : String.valueOf(c2741rd.f14696a[i5]), "' instead"), i5, null, 4);
            throw null;
        }
        for (int i6 = i; i6 < i3; i6++) {
            if (cArr[i6] == '\\') {
                return m11439k(c2741rd, this.f19302a, i6);
            }
        }
        this.f19302a = i3 + 1;
        return v74.m10594H0(cArr, i, Math.min(i3, c2741rd.f14697b));
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: f */
    public byte mo1855f() {
        mo4960n();
        int i = this.f19302a;
        while (true) {
            int iMo1859x = mo1859x(i);
            if (iMo1859x == -1) {
                this.f19302a = iMo1859x;
                return (byte) 10;
            }
            int i2 = iMo1859x + 1;
            byte bM9971f = t93.m9971f(this.f7295h.f14696a[iMo1859x]);
            if (bM9971f != 3) {
                this.f19302a = i2;
                return bM9971f;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: h */
    public void mo1856h(char c) {
        mo4960n();
        int i = this.f19302a;
        while (true) {
            int iMo1859x = mo1859x(i);
            if (iMo1859x == -1) {
                this.f19302a = iMo1859x;
                m11433B(c);
                throw null;
            }
            int i2 = iMo1859x + 1;
            char c2 = this.f7295h.f14696a[iMo1859x];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.f19302a = i2;
                if (c2 == c) {
                    return;
                }
                m11433B(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: n */
    public final void mo4960n() {
        int i = this.f7295h.f14697b - this.f19302a;
        if (i > this.f7294g) {
            return;
        }
        m4957C(i);
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: s */
    public final CharSequence mo1857s() {
        return this.f7295h;
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: u */
    public final String mo1858u(String str, boolean z) {
        str.getClass();
        return null;
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: x */
    public final int mo1859x(int i) {
        C2741rd c2741rd = this.f7295h;
        if (i < c2741rd.f14697b) {
            return i;
        }
        this.f19302a = i;
        mo4960n();
        return (this.f19302a != 0 || c2741rd.length() == 0) ? -1 : 0;
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: y */
    public int mo1860y() {
        int iMo1859x;
        char c;
        int i = this.f19302a;
        while (true) {
            iMo1859x = mo1859x(i);
            if (iMo1859x == -1 || !((c = this.f7295h.f14696a[iMo1859x]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = iMo1859x + 1;
        }
        this.f19302a = iMo1859x;
        return iMo1859x;
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: z */
    public final String mo4961z(int i, int i2) {
        C2741rd c2741rd = this.f7295h;
        return v74.m10594H0(c2741rd.f14696a, i, Math.min(i2, c2741rd.f14697b));
    }
}
