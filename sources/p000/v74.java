package p000;

import androidx.media3.common.C0104C;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class v74 extends u74 {
    /* JADX INFO: renamed from: H0 */
    public static String m10594H0(char[] cArr, int i, int i2) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int length = cArr.length;
        c0003a1.getClass();
        C0003a1.m6a(i, i2, length);
        return new String(cArr, i, i2 - i);
    }

    /* JADX INFO: renamed from: I0 */
    public static String m10595I0(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, C2542my.f10865b);
    }

    /* JADX INFO: renamed from: J0 */
    public static String m10596J0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int length = bArr.length;
        c0003a1.getClass();
        C0003a1.m6a(i, i2, length);
        return new String(bArr, i, i2 - i, C2542my.f10865b);
    }

    /* JADX INFO: renamed from: K0 */
    public static byte[] m10597K0(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(C2542my.f10865b);
        bytes.getClass();
        return bytes;
    }

    /* JADX INFO: renamed from: L0 */
    public static boolean m10598L0(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    /* JADX INFO: renamed from: M0 */
    public static boolean m10599M0(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: N0 */
    public static final void m10600N0(String str) {
        throw new NumberFormatException(ba0.m1371j('\'', "Invalid number format: '", str));
    }

    /* JADX INFO: renamed from: O0 */
    public static boolean m10601O0(int i, int i2, int i3, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    /* JADX INFO: renamed from: P0 */
    public static String m10602P0(int i, String str) {
        if (i < 0) {
            ff0.m3608c(i, "Count 'n' must be non-negative, but was ");
            return null;
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(str.length() * i);
            if (1 <= i) {
                while (true) {
                    sb.append((CharSequence) str);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                }
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char[] cArr = new char[i];
        for (int i3 = 0; i3 < i; i3++) {
            cArr[i3] = cCharAt;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: Q0 */
    public static String m10603Q0(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iM7981b1 = o74.m7981b1(str, str2, 0, false);
        if (iM7981b1 < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iM7981b1);
            sb.append(str3);
            i2 = iM7981b1 + length;
            if (iM7981b1 >= str.length()) {
                break;
            }
            iM7981b1 = o74.m7981b1(str, str2, iM7981b1 + i, false);
        } while (iM7981b1 > 0);
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    /* JADX INFO: renamed from: R0 */
    public static boolean m10604R0(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : m10601O0(0, 0, str2.length(), str, str2, z);
    }

    /* JADX INFO: renamed from: S0 */
    public static boolean m10605S0(boolean z, String str, int i, String str2) {
        str.getClass();
        return !z ? str.startsWith(str2, i) : m10601O0(i, 0, str2.length(), str, str2, z);
    }

    /* JADX INFO: renamed from: T0 */
    public static Integer m10606T0(String str) {
        boolean z;
        int i;
        int i2;
        str.getClass();
        AbstractC2606oe.m8084g(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        int i4 = C0104C.RATE_UNSET_INT;
        if (cCharAt < '0') {
            i = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i4 = Integer.MIN_VALUE;
                z = true;
            }
        } else {
            z = false;
            i = 0;
        }
        int i5 = -59652323;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i3 < i5 && (i5 != -59652323 || i3 < (i5 = i4 / 10))) || (i2 = i3 * 10) < i4 + iDigit) {
                return null;
            }
            i3 = i2 - iDigit;
            i++;
        }
        return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }

    /* JADX INFO: renamed from: U0 */
    public static Long m10607U0(String str) {
        boolean z;
        str.getClass();
        AbstractC2606oe.m8084g(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        long j = C0104C.TIME_UNSET;
        if (cCharAt < '0') {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
                i = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i = 1;
            }
        } else {
            z = false;
        }
        long j2 = 0;
        long j3 = -256204778801521550L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j2 < j3) {
                if (j3 != -256204778801521550L) {
                    return null;
                }
                j3 = j / 10;
                if (j2 < j3) {
                    return null;
                }
            }
            long j4 = j2 * 10;
            long j5 = iDigit;
            if (j4 < j + j5) {
                return null;
            }
            j2 = j4 - j5;
            i++;
        }
        return z ? Long.valueOf(j2) : Long.valueOf(-j2);
    }
}
