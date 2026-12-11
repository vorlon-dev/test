package okhttp3.internal.url;

import kotlin.Unit;
import okhttp3.internal._UtilCommonKt;
import p000.C2714qs;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class _UrlKt {

    /* JADX INFO: renamed from: a */
    public static final char[] f12678a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public static String m8524a(String str, int i, int i2, String str2, int i3) {
        char c;
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || o74.m7976W0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !m8525b(iCharCount, length, str)))) || (iCodePointAt == 43 && z3)))) {
                C2714qs c2714qs = new C2714qs();
                c2714qs.m9341g0(i4, iCharCount, str);
                C2714qs c2714qs2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (z && (iCodePointAt2 == 9 || iCodePointAt2 == 10 || iCodePointAt2 == 12 || iCodePointAt2 == 13)) {
                        Unit unit = Unit.INSTANCE;
                    } else {
                        if (iCodePointAt2 == i5 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                            c2714qs.m9342h0("+");
                        } else {
                            if (iCodePointAt2 == 43 && z3) {
                                c2714qs.m9342h0(z ? "+" : "%2B");
                            } else {
                                if (iCodePointAt2 >= i5 && iCodePointAt2 != 127) {
                                    if ((iCodePointAt2 < 128 || z4) && !o74.m7976W0(str2, (char) iCodePointAt2) && (iCodePointAt2 != 37 || (z && (!z2 || m8525b(iCharCount, length, str))))) {
                                        c2714qs.m9344i0(iCodePointAt2);
                                    }
                                }
                                if (c2714qs2 == null) {
                                    c2714qs2 = new C2714qs();
                                }
                                c2714qs2.m9344i0(iCodePointAt2);
                                while (!c2714qs2.mo1224e()) {
                                    byte b = c2714qs2.readByte();
                                    c2714qs.m9337c0(37);
                                    char[] cArr = f12678a;
                                    c2714qs.m9337c0(cArr[((b & 255) >> 4) & 15]);
                                    c2714qs.m9337c0(cArr[b & 15]);
                                }
                                c = '%';
                                Unit unit2 = Unit.INSTANCE;
                            }
                            iCharCount += Character.charCount(iCodePointAt2);
                            i5 = 32;
                        }
                    }
                    c = '%';
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 32;
                }
                return c2714qs.m9332X();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m8525b(int i, int i2, String str) {
        str.getClass();
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && _UtilCommonKt.m8269n(str.charAt(i + 1)) != -1 && _UtilCommonKt.m8269n(str.charAt(i3)) != -1;
    }

    /* JADX INFO: renamed from: c */
    public static String m8526c(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                C2714qs c2714qs = new C2714qs();
                c2714qs.m9341g0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iM8269n = _UtilCommonKt.m8269n(str.charAt(iCharCount + 1));
                        int iM8269n2 = _UtilCommonKt.m8269n(str.charAt(i4));
                        if (iM8269n == -1 || iM8269n2 == -1) {
                            c2714qs.m9344i0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            c2714qs.m9337c0((iM8269n << 4) + iM8269n2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        c2714qs.m9337c0(32);
                        iCharCount++;
                    } else {
                        c2714qs.m9344i0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return c2714qs.m9332X();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }
}
