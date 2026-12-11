package p000;

import io.ktor.util.date.GMTDateParser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class eg4 implements AutoCloseable {

    /* JADX INFO: renamed from: b */
    public static final char[] f4373b = {GMTDateParser.ANY, '|', '_', '-'};

    /* JADX INFO: renamed from: a */
    public final C2393jy f4374a;

    public eg4(String str) {
        this.f4374a = new C2393jy(str);
    }

    /* JADX INFO: renamed from: Q */
    public static String m3398Q(String str) {
        if (str.indexOf(92) == -1) {
            return str;
        }
        StringBuilder sbM6343b = j74.m6343b();
        char c = 0;
        for (char c2 : str.toCharArray()) {
            if (c2 == '\\') {
                if (c == '\\') {
                    sbM6343b.append(c2);
                    c = 0;
                }
            } else {
                sbM6343b.append(c2);
            }
            c = c2;
        }
        return j74.m6352k(sbM6343b);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m3399z(char c) {
        return c == '-' || j74.m6348g(c) || c == '_' || j74.m6346e(c) || c >= 128;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m3400L(char c) {
        C2393jy c2393jy = this.f4374a;
        if (!c2393jy.m6627b0(c)) {
            return false;
        }
        c2393jy.m6637p();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m3401b() {
        C2393jy c2393jy = this.f4374a;
        if (c2393jy.m6622X()) {
            return;
        }
        c2393jy.m6626b();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f4374a.close();
    }

    /* JADX INFO: renamed from: i */
    public final String m3402i(char c, char c2) {
        StringBuilder sbM6343b = j74.m6343b();
        C2393jy c2393jy = this.f4374a;
        if (c2393jy.f8789e - c2393jy.f8788d < 1024) {
            c2393jy.f8790f = 0;
        }
        c2393jy.m6634i();
        c2393jy.f8792w = c2393jy.f8788d;
        char c3 = 0;
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        boolean z3 = false;
        while (!c2393jy.m6622X()) {
            char cM6637p = c2393jy.m6637p();
            if (c3 == '\\') {
                if (cM6637p == 'Q') {
                    z3 = true;
                } else if (cM6637p == 'E') {
                    z3 = false;
                }
                sbM6343b.append(cM6637p);
            } else {
                if (cM6637p == '\'' && cM6637p != c && !z) {
                    z2 = !z2;
                } else if (cM6637p == '\"' && cM6637p != c && !z2) {
                    z = !z;
                }
                if (z2 || z || z3) {
                    sbM6343b.append(cM6637p);
                } else if (cM6637p == c) {
                    i++;
                    if (i > 1) {
                        sbM6343b.append(cM6637p);
                    }
                } else if (cM6637p != c2 || (i = i - 1) > 0) {
                    sbM6343b.append(cM6637p);
                }
            }
            if (i <= 0) {
                break;
            }
            c3 = cM6637p;
        }
        String strM6352k = j74.m6352k(sbM6343b);
        if (i <= 0) {
            return strM6352k;
        }
        c2393jy.m6635i0();
        throw new pq4("Did not find balanced marker at '" + strM6352k + "'");
    }

    /* JADX INFO: renamed from: o */
    public final String m3403o() {
        char cM6621W;
        C2393jy c2393jy = this.f4374a;
        if (c2393jy.m6622X()) {
            C0522cg.m1952l("CSS identifier expected, but end of input found");
            return null;
        }
        c2393jy.m6634i();
        int i = c2393jy.f8788d;
        int i2 = c2393jy.f8789e;
        char[] cArr = c2393jy.f8787c;
        int i3 = i;
        while (i3 < i2 && m3399z(cArr[i3])) {
            i3++;
        }
        c2393jy.f8788d = i3;
        String strM6614o = i3 > i ? C2393jy.m6614o(c2393jy.f8787c, c2393jy.f8785a, i, i3 - i) : "";
        char cM6621W2 = c2393jy.m6621W();
        if (cM6621W2 != '\\' && cM6621W2 != 0) {
            return strM6614o;
        }
        StringBuilder sbM6343b = j74.m6343b();
        if (!strM6614o.isEmpty()) {
            sbM6343b.append(strM6614o);
        }
        while (!c2393jy.m6622X()) {
            char cM6621W3 = c2393jy.m6621W();
            if (!m3399z(cM6621W3)) {
                if (cM6621W3 != 0) {
                    if (cM6621W3 != '\\') {
                        break;
                    }
                    m3401b();
                    if (!c2393jy.m6622X() && ((cM6621W = c2393jy.m6621W()) == '\n' || cM6621W == '\r' || cM6621W == '\f')) {
                        c2393jy.m6636j0();
                        break;
                    }
                    if (c2393jy.m6622X()) {
                        sbM6343b.append((char) 65533);
                    } else {
                        char cM6637p = c2393jy.m6637p();
                        if (j74.m6349h(cM6637p)) {
                            c2393jy.m6636j0();
                            c2393jy.m6634i();
                            int i4 = c2393jy.f8788d;
                            int i5 = c2393jy.f8789e;
                            char[] cArr2 = c2393jy.f8787c;
                            int i6 = i4;
                            while (i6 < i5 && i6 - i4 < 6 && j74.m6349h(cArr2[i6])) {
                                i6++;
                            }
                            c2393jy.f8788d = i6;
                            String strM6614o2 = i6 > i4 ? C2393jy.m6614o(c2393jy.f8787c, c2393jy.f8785a, i4, i6 - i4) : "";
                            try {
                                int i7 = Integer.parseInt(strM6614o2, 16);
                                if (i7 == 0 || !Character.isValidCodePoint(i7) || Character.isSurrogate((char) i7)) {
                                    sbM6343b.append((char) 65533);
                                } else {
                                    sbM6343b.appendCodePoint(i7);
                                }
                                if (!c2393jy.m6622X()) {
                                    char cM6621W4 = c2393jy.m6621W();
                                    if (cM6621W4 == '\r') {
                                        m3401b();
                                        if (!c2393jy.m6622X() && c2393jy.m6621W() == '\n') {
                                            m3401b();
                                        }
                                    } else if (cM6621W4 == ' ' || cM6621W4 == '\t' || cM6621W4 == '\n' || cM6621W4 == '\r' || cM6621W4 == '\f') {
                                        m3401b();
                                    }
                                }
                            } catch (NumberFormatException e) {
                                throw new IllegalArgumentException("Invalid escape sequence: ".concat(strM6614o2), e);
                            }
                        } else {
                            sbM6343b.append(cM6637p);
                        }
                    }
                } else {
                    m3401b();
                    sbM6343b.append((char) 65533);
                }
            } else {
                sbM6343b.append(c2393jy.m6637p());
            }
        }
        return j74.m6352k(sbM6343b);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m3404p() {
        boolean z = false;
        while (j74.m6350i(this.f4374a.m6621W())) {
            m3401b();
            z = true;
        }
        return z;
    }

    public final String toString() {
        return this.f4374a.toString();
    }
}
