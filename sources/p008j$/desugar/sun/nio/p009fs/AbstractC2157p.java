package p008j$.desugar.sun.nio.p009fs;

import io.ktor.util.date.GMTDateParser;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.p */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2157p {

    /* JADX INFO: renamed from: a */
    public static final long f7721a;

    /* JADX INFO: renamed from: b */
    public static final long f7722b;

    /* JADX INFO: renamed from: c */
    public static final char[] f7723c;

    static {
        long j = 0;
        for (int iMax = Math.max(Math.min(48, 63), 0); iMax <= Math.max(Math.min(57, 63), 0); iMax++) {
            j |= 1 << iMax;
        }
        long jM5902b = m5902b('A', 'Z') | m5902b('a', GMTDateParser.ZONE);
        long jM5904d = m5904d("-_.!~*'()");
        long jM5903c = jM5902b | m5903c("-_.!~*'()");
        long jM5904d2 = j | jM5904d | m5904d(":@&=+$,");
        long jM5903c2 = jM5903c | m5903c(":@&=+$,");
        f7721a = jM5904d2 | m5904d(";/");
        f7722b = jM5903c2 | m5903c(";/");
        f7723c = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    /* JADX INFO: renamed from: a */
    public static int m5901a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            throw new AssertionError();
        }
        return c - '7';
    }

    /* JADX INFO: renamed from: b */
    public static long m5902b(char c, char c2) {
        long j = 0;
        for (int iMax = Math.max(Math.min((int) c, 127), 64) - 64; iMax <= Math.max(Math.min((int) c2, 127), 64) - 64; iMax++) {
            j |= 1 << iMax;
        }
        return j;
    }

    /* JADX INFO: renamed from: c */
    public static long m5903c(String str) {
        int length = str.length();
        long j = 0;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '@' && cCharAt < 128) {
                j |= 1 << (cCharAt - '@');
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: d */
    public static long m5904d(String str) {
        int length = str.length();
        long j = 0;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '@') {
                j |= 1 << cCharAt;
            }
        }
        return j;
    }
}
