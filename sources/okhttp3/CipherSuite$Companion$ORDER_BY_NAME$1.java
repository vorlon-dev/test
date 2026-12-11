package okhttp3;

import java.util.Comparator;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CipherSuite$Companion$ORDER_BY_NAME$1 implements Comparator<String> {
    @Override // java.util.Comparator
    public final int compare(String str, String str2) {
        String str3 = str;
        String str4 = str2;
        str3.getClass();
        str4.getClass();
        int iMin = Math.min(str3.length(), str4.length());
        for (int i = 4; i < iMin; i++) {
            char cCharAt = str3.charAt(i);
            char cCharAt2 = str4.charAt(i);
            if (cCharAt != cCharAt2) {
                return nz1.m7911j(cCharAt, cCharAt2) < 0 ? -1 : 1;
            }
        }
        int length = str3.length();
        int length2 = str4.length();
        if (length != length2) {
            return length < length2 ? -1 : 1;
        }
        return 0;
    }
}
