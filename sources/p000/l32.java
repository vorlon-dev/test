package p000;

import com.ryanheise.audioservice.AudioService;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class l32 implements Closeable {

    /* JADX INFO: renamed from: B */
    public String[] f9633B;

    /* JADX INFO: renamed from: C */
    public int[] f9634C;

    /* JADX INFO: renamed from: a */
    public final StringReader f9635a;

    /* JADX INFO: renamed from: w */
    public long f9642w;

    /* JADX INFO: renamed from: x */
    public int f9643x;

    /* JADX INFO: renamed from: y */
    public String f9644y;

    /* JADX INFO: renamed from: z */
    public int[] f9645z;

    /* JADX INFO: renamed from: b */
    public final char[] f9636b = new char[1024];

    /* JADX INFO: renamed from: c */
    public int f9637c = 0;

    /* JADX INFO: renamed from: d */
    public int f9638d = 0;

    /* JADX INFO: renamed from: e */
    public int f9639e = 0;

    /* JADX INFO: renamed from: f */
    public int f9640f = 0;

    /* JADX INFO: renamed from: v */
    public int f9641v = 0;

    /* JADX INFO: renamed from: A */
    public int f9632A = 1;

    public l32(StringReader stringReader) {
        int[] iArr = new int[32];
        this.f9645z = iArr;
        iArr[0] = 6;
        this.f9633B = new String[32];
        this.f9634C = new int[32];
        this.f9635a = stringReader;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m7059L(char c) throws b10 {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case AudioService.KEYCODE_BYPASS_PLAY /* 91 */:
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m7067b();
        throw null;
    }

    /* JADX INFO: renamed from: Q */
    public final String m7060Q() {
        return " at line " + (this.f9639e + 1) + " column " + ((this.f9637c - this.f9640f) + 1) + " path " + m7070p();
    }

    /* JADX INFO: renamed from: S */
    public final int m7061S(boolean z) throws IOException {
        int i = this.f9637c;
        int i2 = this.f9638d;
        while (true) {
            if (i == i2) {
                this.f9637c = i;
                if (!m7069o(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(m7060Q()));
                    }
                    return -1;
                }
                i = this.f9637c;
                i2 = this.f9638d;
            }
            int i3 = i + 1;
            char c = this.f9636b[i];
            if (c == '\n') {
                this.f9639e++;
                this.f9640f = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c != '/') {
                    if (c != '#') {
                        this.f9637c = i3;
                        return c;
                    }
                    this.f9637c = i3;
                    m7067b();
                    throw null;
                }
                this.f9637c = i3;
                if (i3 == i2) {
                    this.f9637c = i;
                    boolean zM7069o = m7069o(2);
                    this.f9637c++;
                    if (!zM7069o) {
                        return c;
                    }
                }
                m7067b();
                throw null;
            }
            i = i3;
        }
    }

    /* JADX INFO: renamed from: T */
    public final String m7062T(char c) throws b10 {
        int i;
        char[] cArr;
        int i2;
        StringBuilder sb = null;
        do {
            int i3 = this.f9637c;
            int i4 = this.f9638d;
            while (true) {
                int i5 = i4;
                i = i3;
                while (true) {
                    cArr = this.f9636b;
                    if (i3 < i5) {
                        int i6 = i3 + 1;
                        char c2 = cArr[i3];
                        if (c2 == c) {
                            this.f9637c = i6;
                            int i7 = (i6 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i7);
                            }
                            sb.append(cArr, i, i7);
                            return sb.toString();
                        }
                        char c3 = '\n';
                        if (c2 == '\\') {
                            this.f9637c = i6;
                            int i8 = i6 - i;
                            int i9 = i8 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i8 * 2, 16));
                            }
                            sb.append(cArr, i, i9);
                            if (this.f9637c == this.f9638d && !m7069o(1)) {
                                m7066X("Unterminated escape sequence");
                                throw null;
                            }
                            int i10 = this.f9637c;
                            int i11 = i10 + 1;
                            this.f9637c = i11;
                            char c4 = cArr[i10];
                            if (c4 != '\n') {
                                if (c4 != '\"' && c4 != '\'' && c4 != '/' && c4 != '\\') {
                                    if (c4 == 'b') {
                                        c3 = '\b';
                                    } else if (c4 == 'f') {
                                        c3 = '\f';
                                    } else if (c4 == 'n') {
                                        continue;
                                    } else if (c4 == 'r') {
                                        c3 = '\r';
                                    } else if (c4 == 't') {
                                        c3 = '\t';
                                    } else {
                                        if (c4 != 'u') {
                                            m7066X("Invalid escape sequence");
                                            throw null;
                                        }
                                        if (i10 + 5 > this.f9638d && !m7069o(4)) {
                                            m7066X("Unterminated escape sequence");
                                            throw null;
                                        }
                                        int i12 = this.f9637c;
                                        int i13 = i12 + 4;
                                        c3 = 0;
                                        while (i12 < i13) {
                                            char c5 = cArr[i12];
                                            char c6 = (char) (c3 << 4);
                                            if (c5 >= '0' && c5 <= '9') {
                                                i2 = c5 - '0';
                                            } else if (c5 >= 'a' && c5 <= 'f') {
                                                i2 = c5 - 'W';
                                            } else {
                                                if (c5 < 'A' || c5 > 'F') {
                                                    throw new NumberFormatException("\\u".concat(new String(cArr, this.f9637c, 4)));
                                                }
                                                i2 = c5 - '7';
                                            }
                                            c3 = (char) (i2 + c6);
                                            i12++;
                                        }
                                        this.f9637c += 4;
                                    }
                                }
                                sb.append(c3);
                                i3 = this.f9637c;
                                i4 = this.f9638d;
                            } else {
                                this.f9639e++;
                                this.f9640f = i11;
                            }
                            c3 = c4;
                            sb.append(c3);
                            i3 = this.f9637c;
                            i4 = this.f9638d;
                        } else {
                            if (c2 == '\n') {
                                this.f9639e++;
                                this.f9640f = i6;
                            }
                            i3 = i6;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i3 - i) * 2, 16));
            }
            sb.append(cArr, i, i3 - i);
            this.f9637c = i3;
        } while (m7069o(1));
        m7066X("Unterminated string");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX INFO: renamed from: U */
    public final String m7063U() throws b10 {
        char[] cArr;
        int i;
        String string;
        int i2 = 0;
        StringBuilder sb = null;
        do {
            int i3 = 0;
            while (true) {
                int i4 = this.f9637c + i3;
                int i5 = this.f9638d;
                cArr = this.f9636b;
                if (i4 < i5) {
                    char c = cArr[i4];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case AudioService.KEYCODE_BYPASS_PLAY /* 91 */:
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i3++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m7067b();
                        throw null;
                    }
                    i2 = i3;
                } else if (i3 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i3, 16));
                    }
                    sb.append(cArr, this.f9637c, i3);
                    this.f9637c += i3;
                } else if (!m7069o(i3 + 1)) {
                    i2 = i3;
                }
                i = this.f9637c;
                if (sb == null) {
                    string = new String(cArr, i, i2);
                } else {
                    sb.append(cArr, i, i2);
                    string = sb.toString();
                }
                this.f9637c += i2;
                return string;
            }
        } while (m7069o(1));
        i = this.f9637c;
        if (sb == null) {
            string = new String(cArr, i, i2);
        } else {
            sb.append(cArr, i, i2);
            string = sb.toString();
        }
        this.f9637c += i2;
        return string;
    }

    /* JADX INFO: renamed from: V */
    public final int m7064V() throws IOException {
        int iM7068i = this.f9641v;
        if (iM7068i == 0) {
            iM7068i = m7068i();
        }
        switch (iM7068i) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            case 17:
                return 10;
            default:
                a73.m199j();
                return 0;
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m7065W(int i) {
        int i2 = this.f9632A;
        int[] iArr = this.f9645z;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.f9645z = Arrays.copyOf(iArr, i3);
            this.f9634C = Arrays.copyOf(this.f9634C, i3);
            this.f9633B = (String[]) Arrays.copyOf(this.f9633B, i3);
        }
        int[] iArr2 = this.f9645z;
        int i4 = this.f9632A;
        this.f9632A = i4 + 1;
        iArr2[i4] = i;
    }

    /* JADX INFO: renamed from: X */
    public final void m7066X(String str) throws b10 {
        throw new b10(str.concat(m7060Q()));
    }

    /* JADX INFO: renamed from: b */
    public final void m7067b() throws b10 {
        m7066X("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9641v = 0;
        this.f9645z[0] = 8;
        this.f9632A = 1;
        this.f9635a.close();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x013e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0142 A[PHI: r1 r4
  0x0142: PHI (r1v30 int) = (r1v29 int), (r1v44 int) binds: [B:95:0x012b, B:102:0x013e] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r4v6 int) = (r4v5 int), (r4v7 int) binds: [B:95:0x012b, B:102:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:105:0x014a  */
    /* JADX WARN: Code duplicated, block: B:107:0x014e  */
    /* JADX WARN: Code duplicated, block: B:144:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:169:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:171:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:174:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:179:0x01fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:180:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:182:0x0207  */
    /* JADX WARN: Code duplicated, block: B:184:0x020d  */
    /* JADX WARN: Code duplicated, block: B:237:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x011a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x011b  */
    /* JADX WARN: Code duplicated, block: B:96:0x012d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    /* JADX INFO: renamed from: i */
    public final int m7068i() throws IOException {
        int iM7061S;
        String str;
        String str2;
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        int i5;
        int i6;
        char c2;
        int i7;
        int[] iArr = this.f9645z;
        int i8 = this.f9632A - 1;
        int i9 = iArr[i8];
        int i10 = 0;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iM7061S2 = m7061S(true);
            if (iM7061S2 != 44) {
                if (iM7061S2 == 59) {
                    m7067b();
                    throw null;
                }
                if (iM7061S2 == 93) {
                    this.f9641v = 4;
                    return 4;
                }
                m7066X("Unterminated array");
                throw null;
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (iM7061S = m7061S(true)) != 44) {
                    if (iM7061S == 59) {
                        m7067b();
                        throw null;
                    }
                    if (iM7061S == 125) {
                        this.f9641v = 2;
                        return 2;
                    }
                    m7066X("Unterminated object");
                    throw null;
                }
                int iM7061S3 = m7061S(true);
                if (iM7061S3 == 34) {
                    this.f9641v = 13;
                    return 13;
                }
                if (iM7061S3 == 39) {
                    m7067b();
                    throw null;
                }
                if (iM7061S3 != 125) {
                    m7067b();
                    throw null;
                }
                if (i9 != 5) {
                    this.f9641v = 2;
                    return 2;
                }
                m7066X("Expected name");
                throw null;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int iM7061S4 = m7061S(true);
                if (iM7061S4 != 58) {
                    if (iM7061S4 != 61) {
                        m7066X("Expected ':'");
                        throw null;
                    }
                    m7067b();
                    throw null;
                }
            } else if (i9 == 6) {
                iArr[i8] = 7;
            } else {
                if (i9 == 7) {
                    if (m7061S(false) == -1) {
                        this.f9641v = 17;
                        return 17;
                    }
                    m7067b();
                    throw null;
                }
                if (i9 == 8) {
                    C0522cg.m1953m("JsonReader is closed");
                    return 0;
                }
            }
        }
        int iM7061S5 = m7061S(true);
        if (iM7061S5 == 34) {
            this.f9641v = 9;
            return 9;
        }
        if (iM7061S5 == 39) {
            m7067b();
            throw null;
        }
        if (iM7061S5 != 44 && iM7061S5 != 59) {
            if (iM7061S5 == 91) {
                this.f9641v = 3;
                return 3;
            }
            if (iM7061S5 != 93) {
                if (iM7061S5 == 123) {
                    this.f9641v = 1;
                    return 1;
                }
                int i11 = this.f9637c - 1;
                this.f9637c = i11;
                char[] cArr = this.f9636b;
                char c3 = cArr[i11];
                if (c3 == 't' || c3 == 'T') {
                    str = "true";
                    str2 = "TRUE";
                    i = 5;
                } else {
                    if (c3 != 'f' && c3 != 'F') {
                        if (c3 == 'n' || c3 == 'N') {
                            str = "null";
                            str2 = "NULL";
                            i = 7;
                        } else {
                            i = 0;
                            i2 = 0;
                        }
                        if (i != 0) {
                            return i;
                        }
                        i3 = this.f9637c;
                        i4 = this.f9638d;
                        int i12 = 1;
                        i5 = i2;
                        i6 = i5;
                        int i13 = i6;
                        long j = 0;
                        while (true) {
                            if (i3 + i5 != i4) {
                                c2 = cArr[i3 + i5];
                                if (c2 != '+') {
                                    if (c2 != 'E' || c2 == 'e') {
                                        if (i6 != 2 || i6 == 4) {
                                            i6 = 5;
                                            i5++;
                                        }
                                    } else if (c2 == '-') {
                                        if (i6 == 0) {
                                            i6 = 1;
                                            i13 = 1;
                                        } else {
                                            if (i6 != 5) {
                                            }
                                            i6 = 6;
                                        }
                                        i5++;
                                    } else if (c2 != '.') {
                                        if (c2 >= '0' && c2 <= '9') {
                                            if (i6 == 1 || i6 == 0) {
                                                j = -(c2 - '0');
                                                i6 = 2;
                                            } else if (i6 == 2) {
                                                if (j != 0) {
                                                    long j2 = (10 * j) - ((long) (c2 - '0'));
                                                    i12 &= (j > -922337203685477580L || (j == -922337203685477580L && j2 < j)) ? 1 : i2;
                                                    j = j2;
                                                }
                                            } else if (i6 == 3) {
                                                i6 = 4;
                                            } else if (i6 == 5 || i6 == 6) {
                                                i6 = 7;
                                            }
                                            i5++;
                                        } else if (!m7059L(c2)) {
                                            if (i6 != 2 && i12 != 0 && ((j != Long.MIN_VALUE || i13 != 0) && (j != 0 || i13 == 0))) {
                                                if (i13 == 0) {
                                                    j = -j;
                                                }
                                                this.f9642w = j;
                                                this.f9637c += i5;
                                                i7 = 15;
                                                this.f9641v = 15;
                                            } else if (i6 != 2 || i6 == 4 || i6 == 7) {
                                                this.f9643x = i5;
                                                i7 = 16;
                                                this.f9641v = 16;
                                            }
                                        }
                                    } else if (i6 == 2) {
                                        i6 = 3;
                                        i5++;
                                    }
                                    if (i7 != 0) {
                                        return i7;
                                    }
                                    if (m7059L(cArr[this.f9637c])) {
                                        m7067b();
                                        throw null;
                                    }
                                    m7066X("Expected value");
                                    throw null;
                                }
                                if (i6 != 5) {
                                }
                                i6 = 6;
                                i5++;
                            } else if (i5 != cArr.length) {
                                if (!m7069o(i5 + 1)) {
                                    i3 = this.f9637c;
                                    i4 = this.f9638d;
                                    c2 = cArr[i3 + i5];
                                    if (c2 != '+') {
                                        if (c2 != 'E') {
                                            if (i6 != 2) {
                                            }
                                            i6 = 5;
                                            i5++;
                                        } else {
                                            if (i6 != 2) {
                                            }
                                            i6 = 5;
                                            i5++;
                                        }
                                        if (i7 != 0) {
                                            return i7;
                                        }
                                        if (m7059L(cArr[this.f9637c])) {
                                            m7066X("Expected value");
                                            throw null;
                                        }
                                        m7067b();
                                        throw null;
                                    }
                                    if (i6 != 5) {
                                    }
                                    i6 = 6;
                                    i5++;
                                }
                                if (i6 != 2) {
                                    if (i6 != 2) {
                                    }
                                    this.f9643x = i5;
                                    i7 = 16;
                                    this.f9641v = 16;
                                } else {
                                    if (i6 != 2) {
                                    }
                                    this.f9643x = i5;
                                    i7 = 16;
                                    this.f9641v = 16;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (m7059L(cArr[this.f9637c])) {
                                    m7066X("Expected value");
                                    throw null;
                                }
                                m7067b();
                                throw null;
                            }
                            i7 = i2;
                            if (i7 != 0) {
                                return i7;
                            }
                            if (m7059L(cArr[this.f9637c])) {
                                m7066X("Expected value");
                                throw null;
                            }
                            m7067b();
                            throw null;
                        }
                    }
                    str = "false";
                    str2 = "FALSE";
                    i = 6;
                }
                int length = str.length();
                int i14 = 1;
                while (true) {
                    int i15 = this.f9637c;
                    i2 = i10;
                    int i16 = this.f9638d;
                    if (i14 >= length) {
                        if ((i15 + length >= i16 && !m7069o(length + 1)) || !m7059L(cArr[this.f9637c + length])) {
                            this.f9637c += length;
                            this.f9641v = i;
                            break;
                        }
                        break;
                    }
                    if ((i15 + i14 < i16 || m7069o(i14 + 1)) && ((c = cArr[this.f9637c + i14]) == str.charAt(i14) || c == str2.charAt(i14))) {
                        i14++;
                        i10 = i2;
                    }
                    i = i2;
                    break;
                }
                if (i != 0) {
                    return i;
                }
                i3 = this.f9637c;
                i4 = this.f9638d;
                int i17 = 1;
                i5 = i2;
                i6 = i5;
                int i18 = i6;
                long j3 = 0;
                while (true) {
                    if (i3 + i5 != i4) {
                        c2 = cArr[i3 + i5];
                        if (c2 != '+') {
                            if (c2 != 'E') {
                                if (i6 != 2) {
                                }
                                i6 = 5;
                                i5++;
                            } else {
                                if (i6 != 2) {
                                }
                                i6 = 5;
                                i5++;
                            }
                            if (i7 != 0) {
                                return i7;
                            }
                            if (m7059L(cArr[this.f9637c])) {
                                m7066X("Expected value");
                                throw null;
                            }
                            m7067b();
                            throw null;
                        }
                        if (i6 != 5) {
                        }
                        i6 = 6;
                        i5++;
                    } else if (i5 != cArr.length) {
                        if (!m7069o(i5 + 1)) {
                            i3 = this.f9637c;
                            i4 = this.f9638d;
                            c2 = cArr[i3 + i5];
                            if (c2 != '+') {
                                if (c2 != 'E') {
                                    if (i6 != 2) {
                                    }
                                    i6 = 5;
                                    i5++;
                                } else {
                                    if (i6 != 2) {
                                    }
                                    i6 = 5;
                                    i5++;
                                }
                                if (i7 != 0) {
                                    return i7;
                                }
                                if (m7059L(cArr[this.f9637c])) {
                                    m7066X("Expected value");
                                    throw null;
                                }
                                m7067b();
                                throw null;
                            }
                            if (i6 != 5) {
                            }
                            i6 = 6;
                            i5++;
                        }
                        if (i6 != 2) {
                            if (i6 != 2) {
                            }
                            this.f9643x = i5;
                            i7 = 16;
                            this.f9641v = 16;
                        } else {
                            if (i6 != 2) {
                            }
                            this.f9643x = i5;
                            i7 = 16;
                            this.f9641v = 16;
                        }
                        if (i7 != 0) {
                            return i7;
                        }
                        if (m7059L(cArr[this.f9637c])) {
                            m7066X("Expected value");
                            throw null;
                        }
                        m7067b();
                        throw null;
                    }
                    i7 = i2;
                    if (i7 != 0) {
                        return i7;
                    }
                    if (m7059L(cArr[this.f9637c])) {
                        m7066X("Expected value");
                        throw null;
                    }
                    m7067b();
                    throw null;
                }
            }
            if (i9 == 1) {
                this.f9641v = 4;
                return 4;
            }
        }
        if (i9 == 1 || i9 == 2) {
            m7067b();
            throw null;
        }
        m7066X("Unexpected value");
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m7069o(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.f9640f;
        int i5 = this.f9637c;
        this.f9640f = i4 - i5;
        int i6 = this.f9638d;
        char[] cArr = this.f9636b;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.f9638d = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.f9638d = 0;
        }
        this.f9637c = 0;
        do {
            int i8 = this.f9638d;
            int i9 = this.f9635a.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.f9638d + i9;
            this.f9638d = i2;
            if (this.f9639e == 0 && (i3 = this.f9640f) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.f9637c++;
                this.f9640f = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final String m7070p() {
        StringBuilder sb = new StringBuilder("$");
        for (int i = 0; i < this.f9632A; i++) {
            int i2 = this.f9645z[i];
            if (i2 == 1 || i2 == 2) {
                int i3 = this.f9634C[i];
                sb.append('[');
                sb.append(i3);
                sb.append(']');
            } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                sb.append('.');
                String str = this.f9633B[i];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public final String toString() {
        return l32.class.getSimpleName().concat(m7060Q());
    }

    /* JADX INFO: renamed from: z */
    public final boolean m7071z() throws IOException {
        int iM7068i = this.f9641v;
        if (iM7068i == 0) {
            iM7068i = m7068i();
        }
        return (iM7068i == 2 || iM7068i == 4 || iM7068i == 17) ? false : true;
    }
}
