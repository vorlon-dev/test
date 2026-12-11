package p008j$.time.format;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import io.ktor.sse.ServerSentEventKt;
import p008j$.nio.file.C2207k;
import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.format.i */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2277i implements InterfaceC2273e {

    /* JADX INFO: renamed from: d */
    public static final String[] f7917d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};

    /* JADX INFO: renamed from: e */
    public static final C2277i f7918e = new C2277i("+HH:MM:ss", "Z");

    /* JADX INFO: renamed from: f */
    public static final C2277i f7919f = new C2277i("+HH:MM:ss", SessionDescription.SUPPORTED_SDP_VERSION);

    /* JADX INFO: renamed from: a */
    public final String f7920a;

    /* JADX INFO: renamed from: b */
    public final int f7921b;

    /* JADX INFO: renamed from: c */
    public final int f7922c;

    public C2277i(String str, String str2) {
        for (int i = 0; i < 22; i++) {
            if (f7917d[i].equals(str)) {
                this.f7921b = i;
                this.f7922c = i % 11;
                this.f7920a = str2;
                return;
            }
        }
        C2207k.m5927a("Invalid zone offset pattern: ".concat(str));
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static void m6080a(boolean z, int i, StringBuilder sb) {
        sb.append(z ? ServerSentEventKt.COLON : "");
        sb.append((char) ((i / 10) + 48));
        sb.append((char) ((i % 10) + 48));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX INFO: renamed from: b */
    public static boolean m6081b(CharSequence charSequence, boolean z, int i, int[] iArr) {
        int i2;
        char cCharAt;
        char cCharAt2;
        int i3;
        int i4 = iArr[0];
        if (i4 < 0) {
            return true;
        }
        if (!z || i == 1) {
            i2 = i4 + 2;
            if (i2 <= charSequence.length()) {
                int i5 = i4 + 1;
                cCharAt = charSequence.charAt(i4);
                cCharAt2 = charSequence.charAt(i5);
                if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                    i3 = (cCharAt2 - '0') + ((cCharAt - '0') * 10);
                    if (i3 >= 0 && i3 <= 59) {
                        iArr[i] = i3;
                        iArr[0] = i2;
                        return true;
                    }
                }
            }
        } else {
            int i6 = i4 + 1;
            if (i6 <= charSequence.length() && charSequence.charAt(i4) == ':') {
                i4 = i6;
                i2 = i4 + 2;
                if (i2 <= charSequence.length()) {
                    int i7 = i4 + 1;
                    cCharAt = charSequence.charAt(i4);
                    cCharAt2 = charSequence.charAt(i7);
                    if (cCharAt >= '0') {
                        i3 = (cCharAt2 - '0') + ((cCharAt - '0') * 10);
                        if (i3 >= 0) {
                            iArr[i] = i3;
                            iArr[0] = i2;
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m6082c(CharSequence charSequence, boolean z, int[] iArr) {
        if (!z) {
            m6084e(charSequence, 1, 2, iArr);
        } else {
            if (m6081b(charSequence, false, 1, iArr)) {
                return;
            }
            iArr[0] = ~iArr[0];
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m6083d(CharSequence charSequence, boolean z, boolean z2, int[] iArr) {
        if (m6081b(charSequence, z, 2, iArr) || !z2) {
            return;
        }
        iArr[0] = ~iArr[0];
    }

    /* JADX INFO: renamed from: e */
    public static void m6084e(CharSequence charSequence, int i, int i2, int[] iArr) {
        int i3;
        char cCharAt;
        int i4 = iArr[0];
        char[] cArr = new char[i2];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i2 && (i3 = i4 + 1) <= charSequence.length() && (cCharAt = charSequence.charAt(i4)) >= '0' && cCharAt <= '9') {
            cArr[i5] = cCharAt;
            i6++;
            i5++;
            i4 = i3;
        }
        if (i6 < i) {
            iArr[0] = ~iArr[0];
            return;
        }
        switch (i6) {
            case 1:
                iArr[1] = cArr[0] - '0';
                break;
            case 2:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                break;
            case 3:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                break;
            case 4:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                break;
            case 5:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                iArr[3] = (cArr[4] - '0') + ((cArr[3] - '0') * 10);
                break;
            case 6:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                iArr[3] = (cArr[5] - '0') + ((cArr[4] - '0') * 10);
                break;
        }
        iArr[0] = i4;
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: F */
    public final int mo6074F(C2284p c2284p, CharSequence charSequence, int i) {
        C2284p c2284p2;
        int i2;
        CharSequence charSequence2;
        int i3;
        int i4;
        int i5;
        int i6;
        int length = charSequence.length();
        int length2 = this.f7920a.length();
        if (length2 != 0) {
            c2284p2 = c2284p;
            i2 = i;
            if (i2 == length) {
                return ~i2;
            }
            charSequence2 = charSequence;
            if (c2284p2.m6108g(charSequence2, i2, this.f7920a, 0, length2)) {
                return c2284p2.m6107f(EnumC2307a.OFFSET_SECONDS, 0L, i2, i2 + length2);
            }
        } else {
            if (i == length) {
                return c2284p.m6107f(EnumC2307a.OFFSET_SECONDS, 0L, i, i);
            }
            c2284p2 = c2284p;
            charSequence2 = charSequence;
            i2 = i;
        }
        char cCharAt = charSequence2.charAt(i2);
        if (cCharAt == '+' || cCharAt == '-') {
            int i7 = cCharAt == '-' ? -1 : 1;
            int i8 = this.f7922c;
            boolean z = i8 > 0 && i8 % 2 == 0;
            int i9 = this.f7921b;
            boolean z2 = i9 < 11;
            int[] iArr = new int[4];
            iArr[0] = i2 + 1;
            if (!c2284p2.f7942c) {
                if (z2) {
                    if (z || (i9 == 0 && length > (i6 = i2 + 3) && charSequence2.charAt(i6) == ':')) {
                        i9 = 10;
                        z = true;
                    } else {
                        i9 = 9;
                    }
                } else if (z || (i9 == 11 && length > (i5 = i2 + 3) && (charSequence2.charAt(i2 + 2) == ':' || charSequence2.charAt(i5) == ':'))) {
                    i9 = 21;
                    z = true;
                } else {
                    i9 = 20;
                }
            }
            switch (i9) {
                case 0:
                case 11:
                    m6082c(charSequence2, z2, iArr);
                    break;
                case 1:
                case 2:
                case 13:
                    m6082c(charSequence2, z2, iArr);
                    m6083d(charSequence2, z, false, iArr);
                    break;
                case 3:
                case 4:
                case 15:
                    m6082c(charSequence2, z2, iArr);
                    m6083d(charSequence2, z, true, iArr);
                    break;
                case 5:
                case 6:
                case 17:
                    m6082c(charSequence2, z2, iArr);
                    m6083d(charSequence2, z, true, iArr);
                    m6081b(charSequence2, z, 3, iArr);
                    break;
                case 7:
                case 8:
                case 19:
                    m6082c(charSequence2, z2, iArr);
                    m6083d(charSequence2, z, true, iArr);
                    if (!m6081b(charSequence2, z, 3, iArr)) {
                        iArr[0] = ~iArr[0];
                    }
                    break;
                case 9:
                case 10:
                case 21:
                    m6082c(charSequence2, z2, iArr);
                    if (m6081b(charSequence2, z, 2, iArr)) {
                        m6081b(charSequence2, z, 3, iArr);
                    }
                    break;
                case 12:
                    m6084e(charSequence2, 1, 4, iArr);
                    break;
                case 14:
                    m6084e(charSequence2, 3, 4, iArr);
                    break;
                case 16:
                    m6084e(charSequence2, 3, 6, iArr);
                    break;
                case 18:
                    m6084e(charSequence2, 5, 6, iArr);
                    break;
                case 20:
                    m6084e(charSequence2, 1, 6, iArr);
                    break;
            }
            int i10 = iArr[0];
            if (i10 > 0) {
                int i11 = iArr[1];
                if (i11 <= 23 && (i3 = iArr[2]) <= 59 && (i4 = iArr[3]) <= 59) {
                    return c2284p2.m6107f(EnumC2307a.OFFSET_SECONDS, ((long) i7) * ((((long) i3) * 60) + (((long) i11) * 3600) + ((long) i4)), i2, i10);
                }
                C2207k.m5933g("Value out of range: Hour[0-23], Minute[0-59], Second[0-59]");
                return 0;
            }
        }
        return length2 == 0 ? c2284p2.m6107f(EnumC2307a.OFFSET_SECONDS, 0L, i2, i2) : ~i2;
    }

    @Override // p008j$.time.format.InterfaceC2273e
    /* JADX INFO: renamed from: s */
    public final boolean mo6075s(C2286r c2286r, StringBuilder sb) {
        Long lM6109a = c2286r.m6109a(EnumC2307a.OFFSET_SECONDS);
        boolean z = false;
        if (lM6109a == null) {
            return false;
        }
        int intExact = Math.toIntExact(lM6109a.longValue());
        String str = this.f7920a;
        if (intExact == 0) {
            sb.append(str);
            return true;
        }
        int iAbs = Math.abs((intExact / 3600) % 100);
        int iAbs2 = Math.abs((intExact / 60) % 60);
        int iAbs3 = Math.abs(intExact % 60);
        int length = sb.length();
        sb.append(intExact < 0 ? "-" : "+");
        if (this.f7921b >= 11 && iAbs < 10) {
            sb.append((char) (iAbs + 48));
        } else {
            m6080a(false, iAbs, sb);
        }
        int i = this.f7922c;
        if ((i >= 3 && i <= 8) || ((i >= 9 && iAbs3 > 0) || (i >= 1 && iAbs2 > 0))) {
            m6080a(i > 0 && i % 2 == 0, iAbs2, sb);
            iAbs += iAbs2;
            if (i == 7 || i == 8 || (i >= 5 && iAbs3 > 0)) {
                if (i > 0 && i % 2 == 0) {
                    z = true;
                }
                m6080a(z, iAbs3, sb);
                iAbs += iAbs3;
            }
        }
        if (iAbs == 0) {
            sb.setLength(length);
            sb.append(str);
        }
        return true;
    }

    public final String toString() {
        String strReplace = this.f7920a.replace("'", "''");
        return "Offset(" + f7917d[this.f7921b] + ",'" + strReplace + "')";
    }
}
