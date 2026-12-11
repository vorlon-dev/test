package io.ktor.util;

import io.ktor.utils.p007io.core.InputKt;
import io.ktor.utils.p007io.core.StringsKt;
import java.nio.charset.Charset;
import p000.C2757rs;
import p000.g36;
import p000.i44;
import p000.o74;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Base64Kt {
    private static final String BASE64_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    private static final int[] BASE64_INVERSE_ALPHABET;
    private static final byte BASE64_MASK = 63;
    private static final int BASE64_MASK_INT = 63;
    private static final char BASE64_PAD = '=';

    static {
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr[i] = o74.m7983d1(BASE64_ALPHABET, (char) i, 0, 6);
        }
        iArr[45] = iArr[43];
        iArr[95] = iArr[47];
        BASE64_INVERSE_ALPHABET = iArr;
    }

    public static final i44 decodeBase64Bytes(i44 i44Var) {
        int i;
        i44Var.getClass();
        C2757rs c2757rs = new C2757rs();
        byte[] bArr = new byte[4];
        while (!i44Var.mo4810e()) {
            int i2 = 0;
            i44 i44Var2 = i44Var;
            int available$default = InputKt.readAvailable$default(i44Var2, bArr, 0, 0, 6, null);
            int i3 = 0;
            int i4 = 0;
            while (i2 < 4) {
                i3 |= ((byte) (((byte) BASE64_INVERSE_ALPHABET[bArr[i2] & 255]) & BASE64_MASK)) << ((3 - i4) * 6);
                i2++;
                i4++;
            }
            int i5 = 4 - available$default;
            if (i5 <= 2) {
                while (true) {
                    c2757rs.mo7526F((byte) ((i3 >> (i * 8)) & 255));
                    i = i != i5 ? i - 1 : 2;
                }
            }
            i44Var = i44Var2;
        }
        return c2757rs;
    }

    public static final String decodeBase64String(String str) {
        str.getClass();
        byte[] bArrDecodeBase64Bytes = decodeBase64Bytes(str);
        return v74.m10596J0(bArrDecodeBase64Bytes, 0, bArrDecodeBase64Bytes.length);
    }

    public static final String encodeBase64(byte[] bArr) {
        int i;
        int i2;
        bArr.getClass();
        int i3 = 3;
        char[] cArr = new char[((bArr.length * 8) / 6) + 3];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = i4 + 3;
            if (i6 > bArr.length) {
                break;
            }
            int i7 = (bArr[i4 + 2] & 255) | ((bArr[i4] & 255) << 16) | ((bArr[i4 + 1] & 255) << 8);
            int i8 = 3;
            while (-1 < i8) {
                cArr[i5] = BASE64_ALPHABET.charAt((i7 >> (i8 * 6)) & BASE64_MASK_INT);
                i8--;
                i5++;
            }
            i4 = i6;
        }
        int length = bArr.length - i4;
        if (length == 0) {
            return v74.m10594H0(cArr, 0, i5);
        }
        if (length == 1) {
            i = (bArr[i4] & 255) << 16;
        } else {
            i = ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4] & 255) << 16);
        }
        int i9 = ((3 - length) * 8) / 6;
        if (i9 <= 3) {
            while (true) {
                i2 = i5 + 1;
                cArr[i5] = BASE64_ALPHABET.charAt((i >> (i3 * 6)) & BASE64_MASK_INT);
                if (i3 == i9) {
                    break;
                }
                i3--;
                i5 = i2;
            }
            i5 = i2;
        }
        int i10 = 0;
        while (i10 < i9) {
            cArr[i5] = BASE64_PAD;
            i10++;
            i5++;
        }
        return v74.m10594H0(cArr, 0, i5);
    }

    public static final byte fromBase64(byte b) {
        return (byte) (((byte) BASE64_INVERSE_ALPHABET[b & 255]) & BASE64_MASK);
    }

    public static final char toBase64(int i) {
        return BASE64_ALPHABET.charAt(i);
    }

    public static final byte[] decodeBase64Bytes(String str) {
        String strSubstring;
        str.getClass();
        C2757rs c2757rs = new C2757rs();
        int length = str.length();
        while (true) {
            length--;
            if (-1 < length) {
                if (str.charAt(length) != '=') {
                    strSubstring = str.substring(0, length + 1);
                    break;
                }
            } else {
                strSubstring = "";
                break;
            }
        }
        StringsKt.writeText$default(c2757rs, strSubstring, 0, 0, (Charset) null, 14, (Object) null);
        return g36.m4028n(decodeBase64Bytes(c2757rs));
    }

    public static final String encodeBase64(String str) {
        str.getClass();
        C2757rs c2757rs = new C2757rs();
        StringsKt.writeText$default(c2757rs, str, 0, 0, (Charset) null, 14, (Object) null);
        return encodeBase64(c2757rs);
    }

    public static final String encodeBase64(i44 i44Var) {
        i44Var.getClass();
        return encodeBase64(g36.m4030p(i44Var, -1));
    }
}
