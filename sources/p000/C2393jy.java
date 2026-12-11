package p000;

import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Supplier;

/* JADX INFO: renamed from: jy */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2393jy implements AutoCloseable {

    /* JADX INFO: renamed from: C */
    public static final se3 f8781C = new se3((Supplier) new C2134iy(0));

    /* JADX INFO: renamed from: D */
    public static final se3 f8782D = new se3((Supplier) new C2134iy(1));

    /* JADX INFO: renamed from: A */
    public String f8783A;

    /* JADX INFO: renamed from: B */
    public int f8784B;

    /* JADX INFO: renamed from: a */
    public String[] f8785a;

    /* JADX INFO: renamed from: b */
    public StringReader f8786b;

    /* JADX INFO: renamed from: c */
    public char[] f8787c;

    /* JADX INFO: renamed from: d */
    public int f8788d;

    /* JADX INFO: renamed from: e */
    public int f8789e;

    /* JADX INFO: renamed from: f */
    public int f8790f;

    /* JADX INFO: renamed from: v */
    public int f8791v;

    /* JADX INFO: renamed from: w */
    public int f8792w;

    /* JADX INFO: renamed from: x */
    public boolean f8793x;

    /* JADX INFO: renamed from: y */
    public ArrayList f8794y;

    /* JADX INFO: renamed from: z */
    public int f8795z;

    public C2393jy(StringReader stringReader) {
        this.f8790f = 0;
        this.f8792w = -1;
        this.f8794y = null;
        this.f8795z = 1;
        this.f8786b = stringReader;
        this.f8787c = (char[]) f8782D.m9817g();
        this.f8785a = (String[]) f8781C.m9817g();
        m6634i();
    }

    /* JADX INFO: renamed from: o */
    public static String m6614o(char[] cArr, String[] strArr, int i, int i2) {
        if (i2 > 12) {
            return new String(cArr, i, i2);
        }
        if (i2 < 1) {
            return "";
        }
        int i3 = i2 + i;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = i; i6 < i3; i6++) {
            i5 = (i5 * 31) + cArr[i6];
        }
        int i7 = i5 & 511;
        String str = strArr[i7];
        if (str != null && i2 == str.length()) {
            int i8 = i;
            int i9 = i2;
            while (true) {
                int i10 = i9 - 1;
                if (i9 == 0) {
                    return str;
                }
                int i11 = i8 + 1;
                int i12 = i4 + 1;
                if (cArr[i8] == str.charAt(i4)) {
                    i8 = i11;
                    i9 = i10;
                    i4 = i12;
                }
            }
        }
        String str2 = new String(cArr, i, i2);
        strArr[i7] = str2;
        return str2;
    }

    /* JADX INFO: renamed from: L */
    public final String m6615L() {
        m6634i();
        int i = this.f8788d;
        int i2 = this.f8789e;
        char[] cArr = this.f8787c;
        int i3 = i;
        while (i3 < i2 && Character.isLetter(cArr[i3])) {
            i3++;
        }
        this.f8788d = i3;
        return i3 > i ? m6614o(this.f8787c, this.f8785a, i, i3 - i) : "";
    }

    /* JADX INFO: renamed from: Q */
    public final String m6616Q(C0522cg c0522cg) {
        m6634i();
        int i = this.f8788d;
        int i2 = this.f8789e;
        char[] cArr = this.f8787c;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (!((c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ' || c == '/' || c == '>') ? false : true)) {
                break;
            }
            i3++;
        }
        this.f8788d = i3;
        return i3 > i ? m6614o(this.f8787c, this.f8785a, i, i3 - i) : "";
    }

    /* JADX INFO: renamed from: S */
    public final String m6617S(char c) {
        int i;
        m6634i();
        int i2 = this.f8788d;
        while (true) {
            if (i2 >= this.f8789e) {
                i = -1;
                break;
            }
            if (c == this.f8787c[i2]) {
                i = i2 - this.f8788d;
                break;
            }
            i2++;
        }
        if (i == -1) {
            return m6620V();
        }
        String strM6614o = m6614o(this.f8787c, this.f8785a, this.f8788d, i);
        this.f8788d += i;
        return strM6614o;
    }

    /* JADX INFO: renamed from: T */
    public final String m6618T(char... cArr) {
        m6634i();
        int i = this.f8788d;
        int i2 = this.f8789e;
        char[] cArr2 = this.f8787c;
        int i3 = i;
        loop0: while (i3 < i2) {
            char c = cArr2[i3];
            for (char c2 : cArr) {
                if (c == c2) {
                    break loop0;
                }
            }
            i3++;
        }
        this.f8788d = i3;
        return i3 > i ? m6614o(this.f8787c, this.f8785a, i, i3 - i) : "";
    }

    /* JADX INFO: renamed from: U */
    public final String m6619U(char... cArr) {
        m6634i();
        int i = this.f8788d;
        int i2 = this.f8789e;
        char[] cArr2 = this.f8787c;
        int i3 = i;
        while (i3 < i2 && Arrays.binarySearch(cArr, cArr2[i3]) < 0) {
            i3++;
        }
        this.f8788d = i3;
        return i3 > i ? m6614o(this.f8787c, this.f8785a, i, i3 - i) : "";
    }

    /* JADX INFO: renamed from: V */
    public final String m6620V() {
        m6634i();
        char[] cArr = this.f8787c;
        String[] strArr = this.f8785a;
        int i = this.f8788d;
        String strM6614o = m6614o(cArr, strArr, i, this.f8789e - i);
        this.f8788d = this.f8789e;
        return strM6614o;
    }

    /* JADX INFO: renamed from: W */
    public final char m6621W() {
        m6634i();
        int i = this.f8788d;
        if (i >= this.f8789e) {
            return (char) 65535;
        }
        return this.f8787c[i];
    }

    /* JADX INFO: renamed from: X */
    public final boolean m6622X() {
        m6634i();
        return this.f8788d >= this.f8789e;
    }

    /* JADX INFO: renamed from: Y */
    public final int m6623Y(int i) {
        ArrayList arrayList = this.f8794y;
        if (arrayList == null) {
            return 0;
        }
        int iBinarySearch = Collections.binarySearch(arrayList, Integer.valueOf(i));
        return iBinarySearch < -1 ? Math.abs(iBinarySearch) - 2 : iBinarySearch;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m6624Z(String str) {
        m6634i();
        m6634i();
        int length = str.length();
        if (length <= this.f8789e - this.f8788d) {
            for (int i = 0; i < length; i++) {
                if (str.charAt(i) == this.f8787c[this.f8788d + i]) {
                }
            }
            this.f8788d = str.length() + this.f8788d;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m6625a0(String str) {
        if (!m6630e0(str)) {
            return false;
        }
        this.f8788d = str.length() + this.f8788d;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m6626b() {
        this.f8788d++;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m6627b0(char c) {
        return !m6622X() && this.f8787c[this.f8788d] == c;
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m6628c0(char... cArr) {
        if (!m6622X()) {
            m6634i();
            char c = this.f8787c[this.f8788d];
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        se3 se3Var = f8781C;
        se3 se3Var2 = f8782D;
        StringReader stringReader = this.f8786b;
        if (stringReader == null) {
            return;
        }
        try {
            stringReader.close();
            this.f8786b = null;
            Arrays.fill(this.f8787c, (char) 0);
            se3Var2.m9824o(this.f8787c);
            this.f8787c = null;
            se3Var.m9824o(this.f8785a);
        } catch (IOException unused) {
            this.f8786b = null;
            Arrays.fill(this.f8787c, (char) 0);
            se3Var2.m9824o(this.f8787c);
            this.f8787c = null;
            se3Var.m9824o(this.f8785a);
        } finally {
            this.f8786b = null;
            Arrays.fill(this.f8787c, (char) 0);
            se3Var2.m9824o(this.f8787c);
            this.f8787c = null;
            se3Var.m9824o(this.f8785a);
            this.f8785a = null;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m6629d0() {
        if (m6622X()) {
            return false;
        }
        return j74.m6346e(this.f8787c[this.f8788d]);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m6630e0(String str) {
        m6634i();
        int length = str.length();
        if (length > this.f8789e - this.f8788d) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            char c = this.f8787c[this.f8788d + i];
            if (cCharAt != c && Character.toUpperCase(cCharAt) != Character.toUpperCase(c)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    public final int m6631f0(String str) {
        m6634i();
        char cCharAt = str.charAt(0);
        int i = this.f8788d;
        while (i < this.f8789e) {
            if (cCharAt != this.f8787c[i]) {
                do {
                    i++;
                    if (i >= this.f8789e) {
                        break;
                    }
                } while (cCharAt != this.f8787c[i]);
            }
            int i2 = i + 1;
            int length = (str.length() + i2) - 1;
            int i3 = this.f8789e;
            if (i < i3 && length <= i3) {
                int i4 = i2;
                for (int i5 = 1; i4 < length && str.charAt(i5) == this.f8787c[i4]; i5++) {
                    i4++;
                }
                if (i4 == length) {
                    return i - this.f8788d;
                }
            }
            i = i2;
        }
        return -1;
    }

    /* JADX INFO: renamed from: g0 */
    public final int m6632g0() {
        return this.f8791v + this.f8788d;
    }

    /* JADX INFO: renamed from: h0 */
    public final String m6633h0() {
        int i;
        int iM6623Y;
        StringBuilder sb = new StringBuilder();
        int iM6632g0 = m6632g0();
        if (this.f8794y != null) {
            int iM6623Y2 = m6623Y(iM6632g0);
            i = this.f8795z;
            if (iM6623Y2 != -1) {
                i = iM6623Y2 + i + 1;
            }
        } else {
            i = 1;
        }
        sb.append(i);
        sb.append(ServerSentEventKt.COLON);
        int iM6632g1 = m6632g0();
        if (this.f8794y != null && (iM6623Y = m6623Y(iM6632g1)) != -1) {
            iM6632g1 -= ((Integer) this.f8794y.get(iM6623Y)).intValue();
        }
        sb.append(iM6632g1 + 1);
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    public final void m6634i() {
        int i;
        if (this.f8793x || (i = this.f8788d) < this.f8790f || this.f8792w != -1) {
            return;
        }
        this.f8791v += i;
        int i2 = this.f8789e - i;
        this.f8789e = i2;
        if (i2 > 0) {
            char[] cArr = this.f8787c;
            System.arraycopy(cArr, i, cArr, 0, i2);
        }
        this.f8788d = 0;
        while (true) {
            int i3 = this.f8789e;
            if (i3 >= 2048) {
                break;
            }
            try {
                StringReader stringReader = this.f8786b;
                char[] cArr2 = this.f8787c;
                int i4 = stringReader.read(cArr2, i3, cArr2.length - i3);
                if (i4 == -1) {
                    this.f8793x = true;
                    break;
                } else if (i4 == 0) {
                    break;
                } else {
                    this.f8789e += i4;
                }
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        this.f8790f = Math.min(this.f8789e, 1024);
        ArrayList arrayList = this.f8794y;
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                int iM6623Y = m6623Y(this.f8791v);
                int i5 = iM6623Y != -1 ? iM6623Y : 0;
                Integer num = (Integer) this.f8794y.get(i5);
                num.getClass();
                this.f8795z += i5;
                this.f8794y.clear();
                this.f8794y.add(num);
            }
            for (int i6 = this.f8788d; i6 < this.f8789e; i6++) {
                if (this.f8787c[i6] == '\n') {
                    this.f8794y.add(Integer.valueOf(this.f8791v + 1 + i6));
                }
            }
        }
        this.f8783A = null;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m6635i0() {
        int i = this.f8792w;
        if (i == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f8788d = i;
        this.f8792w = -1;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m6636j0() {
        int i = this.f8788d;
        if (i < 1) {
            throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
        }
        this.f8788d = i - 1;
    }

    /* JADX INFO: renamed from: p */
    public final char m6637p() {
        m6634i();
        int i = this.f8788d;
        char c = i >= this.f8789e ? (char) 65535 : this.f8787c[i];
        this.f8788d = i + 1;
        return c;
    }

    public final String toString() {
        int i = this.f8789e;
        int i2 = this.f8788d;
        return i - i2 < 0 ? "" : new String(this.f8787c, i2, i - i2);
    }

    /* JADX INFO: renamed from: z */
    public final String m6638z() {
        m6634i();
        int i = this.f8788d;
        int i2 = this.f8789e;
        char[] cArr = this.f8787c;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (!((c == '&' || c == '<' || c == 0) ? false : true)) {
                break;
            }
            i3++;
        }
        this.f8788d = i3;
        return i3 > i ? m6614o(this.f8787c, this.f8785a, i, i3 - i) : "";
    }

    public C2393jy(String str) {
        this(new StringReader(str));
    }
}
