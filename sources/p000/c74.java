package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class c74 extends AbstractC3023y0 {

    /* JADX INFO: renamed from: e */
    public final String f2085e;

    public c74(String str) {
        str.getClass();
        this.f2085e = str;
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: c */
    public boolean mo1853c() {
        int i = this.f19302a;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.f2085e;
            if (i >= str.length()) {
                this.f19302a = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f19302a = i;
                return AbstractC3023y0.m11431t(cCharAt);
            }
            i++;
        }
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: e */
    public final String mo1854e() {
        mo1856h('\"');
        int i = this.f19302a;
        String str = this.f2085e;
        int iM7983d1 = o74.m7983d1(str, '\"', i, 4);
        if (iM7983d1 == -1) {
            m11440l();
            int i2 = this.f19302a;
            AbstractC3023y0.m11430q(this, n32.m7633i("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        for (int i3 = i; i3 < iM7983d1; i3++) {
            if (str.charAt(i3) == '\\') {
                return m11439k(str, this.f19302a, i3);
            }
        }
        this.f19302a = iM7983d1 + 1;
        return str.substring(i, iM7983d1);
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: f */
    public byte mo1855f() {
        String str;
        int i = this.f19302a;
        while (true) {
            str = this.f2085e;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f19302a = i2;
                return t93.m9971f(cCharAt);
            }
            i = i2;
        }
        this.f19302a = str.length();
        return (byte) 10;
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: h */
    public void mo1856h(char c) {
        int i = this.f19302a;
        if (i == -1) {
            m11433B(c);
            throw null;
        }
        while (true) {
            String str = this.f2085e;
            if (i >= str.length()) {
                this.f19302a = -1;
                m11433B(c);
                throw null;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f19302a = i2;
                if (cCharAt == c) {
                    return;
                }
                m11433B(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: s */
    public final CharSequence mo1857s() {
        return this.f2085e;
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: u */
    public final String mo1858u(String str, boolean z) {
        str.getClass();
        int i = this.f19302a;
        try {
            if (mo1855f() == 6 && nz1.m7903b(m11446w(z), str)) {
                this.f19304c = null;
                if (mo1855f() == 5) {
                    return m11446w(z);
                }
            }
            return null;
        } finally {
            this.f19302a = i;
            this.f19304c = null;
        }
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: x */
    public final int mo1859x(int i) {
        if (i < this.f2085e.length()) {
            return i;
        }
        return -1;
    }

    @Override // p000.AbstractC3023y0
    /* JADX INFO: renamed from: y */
    public int mo1860y() {
        char cCharAt;
        int i = this.f19302a;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.f2085e;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.f19302a = i;
        return i;
    }
}
