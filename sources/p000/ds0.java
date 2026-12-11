package p000;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ds0 {

    /* JADX INFO: renamed from: a */
    public static final char[] f3878a = {',', ';'};

    /* JADX INFO: renamed from: b */
    public static final HashMap f3879b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static final ArrayList f3880c = new ArrayList(106);

    /* JADX INFO: renamed from: d */
    public static final bs0 f3881d = new bs0(new C2134iy(3), 0);

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal f3882e = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX INFO: renamed from: a */
    public static void m3182a(i15 i15Var, cs0 cs0Var, int i) {
        String str;
        int iBinarySearch = Arrays.binarySearch(cs0Var.f3226c, i);
        if (iBinarySearch >= 0) {
            String[] strArr = cs0Var.f3227d;
            if (iBinarySearch < strArr.length - 1) {
                int i2 = iBinarySearch + 1;
                if (cs0Var.f3226c[i2] == i) {
                    str = strArr[i2];
                } else {
                    str = strArr[iBinarySearch];
                }
            } else {
                str = strArr[iBinarySearch];
            }
        } else {
            str = "";
        }
        if ("".equals(str)) {
            i15Var.mo4796b("&#x").mo4796b(Integer.toHexString(i)).mo4795a(';');
        } else {
            i15Var.mo4795a('&').mo4796b(str).mo4795a(';');
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3183b(int i, char c, CharsetEncoder charsetEncoder) {
        int iM1357C = ba0.m1357C(i);
        if (iM1357C != 0) {
            if (iM1357C != 1) {
                return charsetEncoder.canEncode(c);
            }
            if (c >= 55296 && c < 57344) {
                return false;
            }
        } else if (c >= 128) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[PHI: r8 r9 r10
  0x0061: PHI (r8v4 boolean) = 
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v1 boolean)
  (r8v1 boolean)
 binds: [B:92:0x012f, B:91:0x012a, B:90:0x0123, B:87:0x0118, B:86:0x0111, B:85:0x010a, B:84:0x0103, B:82:0x00fa, B:81:0x00f5, B:80:0x00ee, B:79:0x00e7, B:73:0x00d9, B:72:0x00d5, B:46:0x009e, B:48:0x00a3, B:24:0x005f, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0061: PHI (r9v4 boolean) = 
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v1 boolean)
  (r9v1 boolean)
 binds: [B:92:0x012f, B:91:0x012a, B:90:0x0123, B:87:0x0118, B:86:0x0111, B:85:0x010a, B:84:0x0103, B:82:0x00fa, B:81:0x00f5, B:80:0x00ee, B:79:0x00e7, B:73:0x00d9, B:72:0x00d5, B:46:0x009e, B:48:0x00a3, B:24:0x005f, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0061: PHI (r10v4 boolean) = 
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v1 boolean)
  (r10v1 boolean)
 binds: [B:92:0x012f, B:91:0x012a, B:90:0x0123, B:87:0x0118, B:86:0x0111, B:85:0x010a, B:84:0x0103, B:82:0x00fa, B:81:0x00f5, B:80:0x00ee, B:79:0x00e7, B:73:0x00d9, B:72:0x00d5, B:46:0x009e, B:48:0x00a3, B:24:0x005f, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x012f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0134  */
    /* JADX WARN: Code duplicated, block: B:95:0x013a  */
    /* JADX WARN: Code duplicated, block: B:96:0x014b  */
    /* JADX INFO: renamed from: c */
    public static void m3184c(i15 i15Var, String str, tn0 tn0Var, int i) {
        int i2;
        cs0 cs0Var;
        char c;
        cs0 cs0Var2 = tn0Var.f16292a;
        Charset charset = tn0Var.f16293b;
        String strName = charset.name();
        if (strName.equals("US-ASCII")) {
            i2 = 1;
        } else {
            i2 = strName.startsWith("UTF-") ? 2 : 3;
        }
        ThreadLocal threadLocal = f3882e;
        CharsetEncoder charsetEncoderNewEncoder = (CharsetEncoder) threadLocal.get();
        if (charsetEncoderNewEncoder == null || !charsetEncoderNewEncoder.charset().equals(charset)) {
            charsetEncoderNewEncoder = charset.newEncoder();
            threadLocal.set(charsetEncoderNewEncoder);
        }
        int length = str.length();
        int iCharCount = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((i & 4) == 0) {
                cs0Var = cs0.xhtml;
                if (cs0Var == cs0Var2 || iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 13 || ((iCodePointAt >= 32 && iCodePointAt <= 55295) || ((iCodePointAt >= 57344 && iCodePointAt <= 65533) || (iCodePointAt >= 65536 && iCodePointAt <= 1114111)))) {
                    c = (char) iCodePointAt;
                    if (iCodePointAt < 65536) {
                        if (c != '\t' || c == '\n' || c == '\r') {
                            i15Var.mo4795a(c);
                        } else if (c != '\"') {
                            if (c == '<') {
                                i15Var.mo4796b("&lt;");
                            } else if (c == '>') {
                                i15Var.mo4796b("&gt;");
                            } else if (c != 160) {
                                if (c == '&') {
                                    i15Var.mo4796b("&amp;");
                                } else if (c != '\'') {
                                    if (c < ' ' || !m3183b(i2, c, charsetEncoderNewEncoder)) {
                                        m3182a(i15Var, cs0Var2, iCodePointAt);
                                    } else {
                                        i15Var.mo4795a(c);
                                    }
                                } else if ((i & 2) == 0 || (i & 1) == 0) {
                                    i15Var.mo4795a('\'');
                                } else if (cs0Var2 == cs0Var) {
                                    i15Var.mo4796b("&#x27;");
                                } else {
                                    i15Var.mo4796b("&apos;");
                                }
                            } else if (cs0Var2 != cs0Var) {
                                i15Var.mo4796b("&nbsp;");
                            } else {
                                i15Var.mo4796b("&#xa0;");
                            }
                        } else if ((i & 2) != 0) {
                            i15Var.mo4796b("&quot;");
                        } else {
                            i15Var.mo4795a(c);
                        }
                    } else if (m3183b(i2, c, charsetEncoderNewEncoder)) {
                        char[] cArr = (char[]) f3881d.get();
                        i15Var.mo4797c(cArr, Character.toChars(iCodePointAt, cArr, 0));
                    } else {
                        m3182a(i15Var, cs0Var2, iCodePointAt);
                    }
                }
            } else if (!j74.m6350i(iCodePointAt)) {
                if (z) {
                    i15Var.mo4795a(' ');
                    z = false;
                }
                z2 = true;
                z3 = false;
                cs0Var = cs0.xhtml;
                if (cs0Var == cs0Var2) {
                    c = (char) iCodePointAt;
                    if (iCodePointAt < 65536) {
                        if (c != '\t') {
                            i15Var.mo4795a(c);
                        } else {
                            i15Var.mo4795a(c);
                        }
                    } else if (m3183b(i2, c, charsetEncoderNewEncoder)) {
                        char[] cArr2 = (char[]) f3881d.get();
                        i15Var.mo4797c(cArr2, Character.toChars(iCodePointAt, cArr2, 0));
                    } else {
                        m3182a(i15Var, cs0Var2, iCodePointAt);
                    }
                } else {
                    c = (char) iCodePointAt;
                    if (iCodePointAt < 65536) {
                        if (c != '\t') {
                            i15Var.mo4795a(c);
                        } else {
                            i15Var.mo4795a(c);
                        }
                    } else if (m3183b(i2, c, charsetEncoderNewEncoder)) {
                        char[] cArr3 = (char[]) f3881d.get();
                        i15Var.mo4797c(cArr3, Character.toChars(iCodePointAt, cArr3, 0));
                    } else {
                        m3182a(i15Var, cs0Var2, iCodePointAt);
                    }
                }
            } else if (((i & 8) == 0 || z2) && !z3) {
                if ((i & 16) != 0) {
                    z = true;
                } else {
                    i15Var.mo4795a(' ');
                    z3 = true;
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }
}
