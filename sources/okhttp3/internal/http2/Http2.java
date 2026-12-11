package okhttp3.internal.http2;

import okhttp3.internal._UtilJvmKt;
import p000.C1331du;
import p000.C1545hu;
import p000.v74;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Http2 {

    /* JADX INFO: renamed from: a */
    public static final C1545hu f12513a;

    /* JADX INFO: renamed from: b */
    public static final String[] f12514b;

    /* JADX INFO: renamed from: c */
    public static final String[] f12515c;

    /* JADX INFO: renamed from: d */
    public static final String[] f12516d;

    static {
        C1545hu.Companion.getClass();
        f12513a = C1331du.m3192c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f12514b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f12515c = new String[64];
        String[] strArr = new String[256];
        for (int i = 0; i < 256; i++) {
            String binaryString = Integer.toBinaryString(i);
            binaryString.getClass();
            String strReplace = _UtilJvmKt.m8276d("%8s", binaryString).replace(' ', '0');
            strReplace.getClass();
            strArr[i] = strReplace;
        }
        f12516d = strArr;
        String[] strArr2 = f12515c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i2 = iArr[0];
        strArr2[i2 | 8] = vc4.m10665r(new StringBuilder(), strArr2[i2], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = iArr2[i3];
            int i5 = iArr[0];
            String[] strArr3 = f12515c;
            int i6 = i5 | i4;
            strArr3[i6] = strArr3[i5] + '|' + strArr3[i4];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i5]);
            sb.append('|');
            strArr3[i6 | 8] = vc4.m10665r(sb, strArr3[i4], "|PADDED");
        }
        int length = f12515c.length;
        for (int i7 = 0; i7 < length; i7++) {
            String[] strArr4 = f12515c;
            if (strArr4[i7] == null) {
                strArr4[i7] = f12516d[i7];
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m8441a(int i) {
        String[] strArr = f12514b;
        return i < strArr.length ? strArr[i] : _UtilJvmKt.m8276d("0x%02x", Integer.valueOf(i));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0055  */
    /* JADX INFO: renamed from: b */
    public static String m8442b(boolean z, int i, int i2, int i3, int i4) {
        String strM10603Q0;
        String str;
        String strM8441a = m8441a(i3);
        if (i4 == 0) {
            strM10603Q0 = "";
        } else {
            String[] strArr = f12516d;
            if (i3 == 2 || i3 == 3) {
                strM10603Q0 = strArr[i4];
            } else if (i3 == 4 || i3 == 6) {
                strM10603Q0 = i4 == 1 ? "ACK" : strArr[i4];
            } else if (i3 == 7 || i3 == 8) {
                strM10603Q0 = strArr[i4];
            } else {
                String[] strArr2 = f12515c;
                if (i4 < strArr2.length) {
                    str = strArr2[i4];
                    str.getClass();
                } else {
                    str = strArr[i4];
                }
                if (i3 != 5 || (i4 & 4) == 0) {
                    strM10603Q0 = (i3 != 0 || (i4 & 32) == 0) ? str : v74.m10603Q0(str, "PRIORITY", "COMPRESSED");
                } else {
                    strM10603Q0 = v74.m10603Q0(str, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return _UtilJvmKt.m8276d("%s 0x%08x %5d %-13s %s", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), strM8441a, strM10603Q0);
    }

    /* JADX INFO: renamed from: c */
    public static String m8443c(int i, int i2, long j, boolean z) {
        return _UtilJvmKt.m8276d("%s 0x%08x %5d %-13s %d", z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), m8441a(8), Long.valueOf(j));
    }
}
