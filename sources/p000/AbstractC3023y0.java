package p000;

/* JADX INFO: renamed from: y0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3023y0 {

    /* JADX INFO: renamed from: a */
    public int f19302a;

    /* JADX INFO: renamed from: b */
    public final C1474gb f19303b;

    /* JADX INFO: renamed from: c */
    public String f19304c;

    /* JADX INFO: renamed from: d */
    public final StringBuilder f19305d;

    public AbstractC3023y0() {
        C1474gb c1474gb = new C1474gb(3, (byte) 0);
        c1474gb.f5731c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        c1474gb.f5732d = iArr;
        c1474gb.f5730b = -1;
        this.f19303b = c1474gb;
        this.f19305d = new StringBuilder();
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m11430q(AbstractC3023y0 abstractC3023y0, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = abstractC3023y0.f19302a;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        abstractC3023y0.m11443p(i, str, str2);
        throw null;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m11431t(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m11432A() {
        int iMo1860y = mo1860y();
        CharSequence charSequenceMo1857s = mo1857s();
        if (iMo1860y >= charSequenceMo1857s.length() || iMo1860y == -1 || charSequenceMo1857s.charAt(iMo1860y) != ',') {
            return false;
        }
        this.f19302a++;
        return true;
    }

    /* JADX INFO: renamed from: B */
    public final void m11433B(char c) {
        int i = this.f19302a;
        if (i > 0 && c == '\"') {
            try {
                this.f19302a = i - 1;
                String strM11440l = m11440l();
                this.f19302a = i;
                if (nz1.m7903b(strM11440l, "null")) {
                    m11443p(this.f19302a - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f19302a = i;
                throw th;
            }
        }
        String strM9960D = t93.m9960D(t93.m9971f(c));
        int i2 = this.f19302a;
        int i3 = i2 - 1;
        m11430q(this, vc4.m10664q("Expected ", strM9960D, ", but had '", (i2 == mo1857s().length() || i3 < 0) ? "EOF" : String.valueOf(mo1857s().charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m11434a(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            this.f19305d.append((char) (m11444r(charSequence, i + 3) + (m11444r(charSequence, i) << 12) + (m11444r(charSequence, i + 1) << 8) + (m11444r(charSequence, i + 2) << 4)));
            return i2;
        }
        this.f19302a = i;
        mo4960n();
        if (this.f19302a + 4 < charSequence.length()) {
            return m11434a(charSequence, this.f19302a);
        }
        m11430q(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public void mo4959b(int i, int i2) {
        this.f19305d.append(mo1857s(), i, i2);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1853c();

    /* JADX INFO: renamed from: d */
    public final void m11435d(int i, String str) {
        if (mo1857s().length() - i < str.length()) {
            m11430q(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (mo1857s().charAt(i + i2) | ' ')) {
                m11430q(this, "Expected valid boolean literal prefix, but had '" + m11440l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f19302a = str.length() + i;
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo1854e();

    /* JADX INFO: renamed from: f */
    public abstract byte mo1855f();

    /* JADX INFO: renamed from: g */
    public final byte m11436g(byte b) {
        byte bMo1855f = mo1855f();
        if (bMo1855f == b) {
            return bMo1855f;
        }
        String strM9960D = t93.m9960D(b);
        int i = this.f19302a;
        int i2 = i - 1;
        m11430q(this, vc4.m10664q("Expected ", strM9960D, ", but had '", (i == mo1857s().length() || i2 < 0) ? "EOF" : String.valueOf(mo1857s().charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo1856h(char c);

    /* JADX INFO: renamed from: i */
    public final long m11437i() {
        boolean z;
        boolean z2;
        double dPow;
        int iMo1859x = mo1859x(mo1860y());
        int i = 0;
        if (iMo1859x >= mo1857s().length() || iMo1859x == -1) {
            m11430q(this, "EOF", 0, null, 6);
            throw null;
        }
        if (mo1857s().charAt(iMo1859x) == '\"') {
            iMo1859x++;
            if (iMo1859x == mo1857s().length()) {
                m11430q(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i2 = iMo1859x;
        int i3 = 0;
        boolean z3 = false;
        boolean z4 = false;
        long j = 0;
        long j2 = 0;
        while (true) {
            if (i2 == mo1857s().length()) {
                z = z;
                z2 = z3;
                break;
            }
            char cCharAt = mo1857s().charAt(i2);
            if ((cCharAt != 'e' && cCharAt != 'E') || z3) {
                z = z;
                if (cCharAt == '-' && z3) {
                    if (i2 == iMo1859x) {
                        m11430q(this, "Unexpected symbol '-' in numeric literal", i, null, 6);
                        throw null;
                    }
                    i2++;
                    i3 = i;
                } else if (cCharAt != '+' || !z3) {
                    z2 = z3;
                    if (cCharAt != '-') {
                        if (t93.m9971f(cCharAt) != 0) {
                            break;
                        }
                        i2++;
                        int i4 = cCharAt - '0';
                        if (i4 < 0 || i4 >= 10) {
                            m11430q(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 6);
                            throw null;
                        }
                        if (z2) {
                            j = (j * 10) + ((long) i4);
                            z3 = z2;
                        } else {
                            j2 = (j2 * 10) - ((long) i4);
                            if (j2 > 0) {
                                m11430q(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                            z = z;
                            z3 = z2;
                            i = 0;
                        }
                    } else {
                        if (i2 != iMo1859x) {
                            m11430q(this, "Unexpected symbol '-' in numeric literal", i, null, 6);
                            throw null;
                        }
                        i2++;
                        z = z;
                        z3 = z2;
                        z4 = true;
                    }
                } else {
                    if (i2 == iMo1859x) {
                        m11430q(this, "Unexpected symbol '+' in numeric literal", i, null, 6);
                        throw null;
                    }
                    i2++;
                    z = z;
                    i3 = 1;
                }
            } else {
                if (i2 == iMo1859x) {
                    m11430q(this, "Unexpected symbol " + cCharAt + " in numeric literal", i, null, 6);
                    throw null;
                }
                i2++;
                i3 = 1;
                z3 = true;
            }
        }
        boolean z5 = i2 != iMo1859x;
        if (iMo1859x == i2 || (z4 && iMo1859x == i2 - 1)) {
            m11430q(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z) {
            if (!z5) {
                m11430q(this, "EOF", 0, null, 6);
                throw null;
            }
            if (mo1857s().charAt(i2) != '\"') {
                m11430q(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i2++;
        }
        this.f19302a = i2;
        if (z2) {
            double d = j2;
            if (i3 == 0) {
                dPow = Math.pow(10.0d, -j);
            } else {
                if (i3 != 1) {
                    C0522cg.m1945e();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                m11430q(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                m11430q(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j2 = (long) d2;
        }
        if (z4) {
            return j2;
        }
        if (j2 != Long.MIN_VALUE) {
            return -j2;
        }
        m11430q(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final String m11438j() {
        String str = this.f19304c;
        if (str == null) {
            return mo1854e();
        }
        str.getClass();
        this.f19304c = null;
        return str;
    }

    /* JADX INFO: renamed from: k */
    public final String m11439k(CharSequence charSequence, int i, int i2) {
        String string;
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (true) {
            StringBuilder sb = this.f19305d;
            if (cCharAt == '\"') {
                if (z) {
                    mo4959b(i, i2);
                    string = sb.toString();
                    sb.setLength(0);
                } else {
                    string = mo4961z(i, i2);
                }
                this.f19302a = i2 + 1;
                return string;
            }
            if (cCharAt == '\\') {
                mo4959b(i, i2);
                int iMo1859x = mo1859x(i2 + 1);
                if (iMo1859x == -1) {
                    m11430q(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int iM11434a = iMo1859x + 1;
                char cCharAt2 = mo1857s().charAt(iMo1859x);
                if (cCharAt2 == 'u') {
                    iM11434a = m11434a(mo1857s(), iM11434a);
                } else {
                    char c = cCharAt2 < 'u' ? C2720qx.f14429a[cCharAt2] : (char) 0;
                    if (c == 0) {
                        m11430q(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    sb.append(c);
                }
                i = mo1859x(iM11434a);
                if (i == -1) {
                    m11430q(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    mo4959b(i, i2);
                    i = mo1859x(i2);
                    if (i == -1) {
                        m11430q(this, "Unexpected EOF", i, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i2);
            }
            i2 = i;
            z = true;
            cCharAt = charSequence.charAt(i2);
        }
    }

    /* JADX INFO: renamed from: l */
    public final String m11440l() {
        String string;
        String str = this.f19304c;
        if (str != null) {
            str.getClass();
            this.f19304c = null;
            return str;
        }
        int iMo1860y = mo1860y();
        if (iMo1860y >= mo1857s().length() || iMo1860y == -1) {
            m11430q(this, "EOF", iMo1860y, null, 4);
            throw null;
        }
        byte bM9971f = t93.m9971f(mo1857s().charAt(iMo1860y));
        if (bM9971f == 1) {
            return m11438j();
        }
        if (bM9971f != 0) {
            m11430q(this, "Expected beginning of the string, but got " + mo1857s().charAt(iMo1860y), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (true) {
            byte bM9971f2 = t93.m9971f(mo1857s().charAt(iMo1860y));
            StringBuilder sb = this.f19305d;
            if (bM9971f2 != 0) {
                int i = this.f19302a;
                if (z) {
                    mo4959b(i, iMo1860y);
                    string = sb.toString();
                    sb.setLength(0);
                } else {
                    string = mo4961z(i, iMo1860y);
                }
                this.f19302a = iMo1860y;
                return string;
            }
            iMo1860y++;
            if (iMo1860y >= mo1857s().length()) {
                mo4959b(this.f19302a, iMo1860y);
                int iMo1859x = mo1859x(iMo1860y);
                if (iMo1859x == -1) {
                    this.f19302a = iMo1860y;
                    mo4959b(0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iMo1860y = iMo1859x;
                z = true;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final String m11441m() {
        String strM11440l = m11440l();
        if (!nz1.m7903b(strM11440l, "null") || mo1857s().charAt(this.f19302a - 1) == '\"') {
            return strM11440l;
        }
        m11430q(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final void m11442o() {
        if (mo1855f() == 10) {
            return;
        }
        m11430q(this, "Expected EOF after parsing, but had " + mo1857s().charAt(this.f19302a - 1) + " instead", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public final void m11443p(int i, String str, String str2) {
        str2.getClass();
        String strConcat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder sbM7641q = n32.m7641q(str, " at path: ");
        sbM7641q.append(this.f19303b.m4101f());
        sbM7641q.append(strConcat);
        throw u30.m10276f(sbM7641q.toString(), mo1857s(), i);
    }

    /* JADX INFO: renamed from: r */
    public final int m11444r(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m11430q(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: s */
    public abstract CharSequence mo1857s();

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(source='");
        sb.append((Object) mo1857s());
        sb.append("', currentPosition=");
        return ba0.m1378q(sb, this.f19302a, ')');
    }

    /* JADX INFO: renamed from: u */
    public abstract String mo1858u(String str, boolean z);

    /* JADX INFO: renamed from: v */
    public byte m11445v() {
        CharSequence charSequenceMo1857s = mo1857s();
        int i = this.f19302a;
        while (true) {
            int iMo1859x = mo1859x(i);
            if (iMo1859x == -1) {
                this.f19302a = iMo1859x;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo1857s.charAt(iMo1859x);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f19302a = iMo1859x;
                return t93.m9971f(cCharAt);
            }
            i = iMo1859x + 1;
        }
    }

    /* JADX INFO: renamed from: w */
    public final String m11446w(boolean z) {
        String strM11438j;
        byte bM11445v = m11445v();
        if (z) {
            if (bM11445v != 1 && bM11445v != 0) {
                return null;
            }
            strM11438j = m11440l();
        } else {
            if (bM11445v != 1) {
                return null;
            }
            strM11438j = m11438j();
        }
        this.f19304c = strM11438j;
        return strM11438j;
    }

    /* JADX INFO: renamed from: x */
    public abstract int mo1859x(int i);

    /* JADX INFO: renamed from: y */
    public abstract int mo1860y();

    /* JADX INFO: renamed from: z */
    public String mo4961z(int i, int i2) {
        return mo1857s().subSequence(i, i2).toString();
    }

    /* JADX INFO: renamed from: n */
    public void mo4960n() {
    }
}
