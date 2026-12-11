package io.ktor.http;

import io.ktor.http.CodecsKt;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.p007io.charsets.EncodingKt;
import io.ktor.utils.p007io.core.BufferKt;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import io.ktor.utils.p007io.core.StringsKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import p000.C1500gy;
import p000.C2381jt;
import p000.C2542my;
import p000.C2757rs;
import p000.C2771s;
import p000.h10;
import p000.i10;
import p000.i15;
import p000.i44;
import p000.j10;
import p000.n91;
import p000.v74;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CodecsKt {
    private static final Set<Character> ATTRIBUTE_CHARACTERS;
    private static final Set<Character> HEX_ALPHABET;
    private static final List<Byte> SPECIAL_SYMBOLS;
    private static final Set<Byte> URL_ALPHABET;
    private static final Set<Character> URL_ALPHABET_CHARS;
    private static final List<Byte> URL_PROTOCOL_PART;
    private static final Set<Character> VALID_PATH_PART;

    static {
        Character chValueOf = Character.valueOf(GMTDateParser.ANY);
        ArrayList arrayListM4372N0 = h10.m4372N0(new C1500gy('0', '9'), h10.m4371M0(new C1500gy('a', GMTDateParser.ZONE), new C1500gy('A', 'Z')));
        ArrayList arrayList = new ArrayList(j10.m6215t0(arrayListM4372N0, 10));
        Iterator it = arrayListM4372N0.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        URL_ALPHABET = h10.m4391g1(arrayList);
        URL_ALPHABET_CHARS = h10.m4391g1(h10.m4372N0(new C1500gy('0', '9'), h10.m4371M0(new C1500gy('a', GMTDateParser.ZONE), new C1500gy('A', 'Z'))));
        HEX_ALPHABET = h10.m4391g1(h10.m4372N0(new C1500gy('0', '9'), h10.m4371M0(new C1500gy('a', 'f'), new C1500gy('A', 'F'))));
        Set setM4789u = i15.m4789u(':', '/', '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', chValueOf, ',', ';', '=', '-', '.', '_', '~', '+');
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(setM4789u, 10));
        Iterator it2 = setM4789u.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        URL_PROTOCOL_PART = arrayList2;
        VALID_PATH_PART = i15.m4789u(':', '@', '!', '$', '&', '\'', '(', ')', chValueOf, '+', ',', ';', '=', '-', '.', '_', '~');
        ATTRIBUTE_CHARACTERS = i15.m4784p(URL_ALPHABET_CHARS, i15.m4789u('!', '#', '$', '&', '+', '-', '.', '^', '_', '`', '|', '~'));
        List listM4763p0 = i10.m4763p0('-', '.', '_', '~');
        ArrayList arrayList3 = new ArrayList(j10.m6215t0(listM4763p0, 10));
        Iterator it3 = listM4763p0.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it3.next()).charValue()));
        }
        SPECIAL_SYMBOLS = arrayList3;
    }

    private static final int charToHexDigit(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        if ('a' > c || c >= 'g') {
            return -1;
        }
        return c - 'W';
    }

    private static final String decodeImpl(CharSequence charSequence, int i, int i2, int i3, boolean z, Charset charset) throws URLDecodeException {
        int i4 = i2 - i;
        if (i4 > 255) {
            i4 /= 3;
        }
        StringBuilder sb = new StringBuilder(i4);
        if (i3 > i) {
            sb.append(charSequence, i, i3);
        }
        byte[] bArr = null;
        while (i3 < i2) {
            char cCharAt = charSequence.charAt(i3);
            if (z && cCharAt == '+') {
                sb.append(' ');
            } else if (cCharAt == '%') {
                if (bArr == null) {
                    bArr = new byte[(i2 - i3) / 3];
                }
                int i5 = 0;
                while (i3 < i2 && charSequence.charAt(i3) == '%') {
                    int i6 = i3 + 2;
                    if (i6 >= i2) {
                        StringBuilder sb2 = new StringBuilder("Incomplete trailing HEX escape: ");
                        sb2.append(charSequence.subSequence(i3, charSequence.length()).toString());
                        sb2.append(", in ");
                        sb2.append((Object) charSequence);
                        throw new URLDecodeException(vc4.m10663p(i3, " at ", sb2));
                    }
                    int i7 = i3 + 1;
                    int iCharToHexDigit = charToHexDigit(charSequence.charAt(i7));
                    int iCharToHexDigit2 = charToHexDigit(charSequence.charAt(i6));
                    if (iCharToHexDigit == -1 || iCharToHexDigit2 == -1) {
                        throw new URLDecodeException("Wrong HEX escape: %" + charSequence.charAt(i7) + charSequence.charAt(i6) + ", in " + ((Object) charSequence) + ", at " + i3);
                    }
                    bArr[i5] = (byte) ((iCharToHexDigit * 16) + iCharToHexDigit2);
                    i3 += 3;
                    i5++;
                }
                sb.append(v74.m10596J0(bArr, 0, i5));
            } else {
                sb.append(cCharAt);
            }
            i3++;
        }
        return sb.toString();
    }

    private static final String decodeScan(String str, int i, int i2, boolean z, Charset charset) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (z && cCharAt == '+')) {
                return decodeImpl(str, i, i2, i3, z, charset);
            }
        }
        return (i == 0 && i2 == str.length()) ? str.toString() : str.substring(i, i2);
    }

    public static final String decodeURLPart(String str, int i, int i2, Charset charset) {
        str.getClass();
        charset.getClass();
        return decodeScan(str, i, i2, false, charset);
    }

    public static /* synthetic */ String decodeURLPart$default(String str, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            charset = C2542my.f10865b;
        }
        return decodeURLPart(str, i, i2, charset);
    }

    public static final String decodeURLQueryComponent(String str, int i, int i2, boolean z, Charset charset) {
        str.getClass();
        charset.getClass();
        return decodeScan(str, i, i2, z, charset);
    }

    public static /* synthetic */ String decodeURLQueryComponent$default(String str, int i, int i2, boolean z, Charset charset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            charset = C2542my.f10865b;
        }
        return decodeURLQueryComponent(str, i, i2, z, charset);
    }

    public static final String encodeOAuth(String str) {
        str.getClass();
        return encodeURLParameter$default(str, false, 1, null);
    }

    public static final String encodeURLParameter(String str, final boolean z) {
        str.getClass();
        final StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = C2542my.f10865b.newEncoder();
        charsetEncoderNewEncoder.getClass();
        forEach(EncodingKt.encode$default(charsetEncoderNewEncoder, str, 0, 0, 6, null), new n91() { // from class: w00
            @Override // p000.n91
            public final Object invoke(Object obj) {
                return CodecsKt.encodeURLParameter$lambda$8$lambda$7(sb, z, ((Byte) obj).byteValue());
            }
        });
        return sb.toString();
    }

    public static /* synthetic */ String encodeURLParameter$default(String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return encodeURLParameter(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit encodeURLParameter$lambda$8$lambda$7(StringBuilder sb, boolean z, byte b) {
        if (URL_ALPHABET.contains(Byte.valueOf(b)) || SPECIAL_SYMBOLS.contains(Byte.valueOf(b))) {
            sb.append((char) b);
        } else if (z && b == 32) {
            sb.append('+');
        } else {
            sb.append(percentEncode(b));
        }
        return Unit.INSTANCE;
    }

    public static final String encodeURLParameterValue(String str) {
        str.getClass();
        return encodeURLParameter(str, true);
    }

    public static final String encodeURLPath(String str, boolean z, boolean z2) {
        int i;
        str.getClass();
        StringBuilder sb = new StringBuilder();
        Charset charset = C2542my.f10865b;
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if ((!z && cCharAt == '/') || URL_ALPHABET_CHARS.contains(Character.valueOf(cCharAt)) || VALID_PATH_PART.contains(Character.valueOf(cCharAt))) {
                sb.append(cCharAt);
                i2++;
            } else {
                if (!z2 && cCharAt == '%' && (i = i2 + 2) < str.length()) {
                    Set<Character> set = HEX_ALPHABET;
                    int i3 = i2 + 1;
                    if (set.contains(Character.valueOf(str.charAt(i3))) && set.contains(Character.valueOf(str.charAt(i)))) {
                        sb.append(cCharAt);
                        sb.append(str.charAt(i3));
                        sb.append(str.charAt(i));
                        i2 += 3;
                    }
                }
                int i4 = 2;
                int i5 = (55296 > cCharAt || cCharAt >= 57344) ? 1 : 2;
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                charsetEncoderNewEncoder.getClass();
                int i6 = i5 + i2;
                forEach(EncodingKt.encode(charsetEncoderNewEncoder, str, i2, i6), new C2771s(sb, i4));
                i2 = i6;
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ String encodeURLPath$default(String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return encodeURLPath(str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit encodeURLPath$lambda$6$lambda$5(StringBuilder sb, byte b) {
        sb.append(percentEncode(b));
        return Unit.INSTANCE;
    }

    public static final String encodeURLPathPart(String str) {
        str.getClass();
        return encodeURLPath$default(str, true, false, 2, null);
    }

    public static final String encodeURLQueryComponent(String str, final boolean z, final boolean z2, Charset charset) {
        str.getClass();
        charset.getClass();
        final StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        charsetEncoderNewEncoder.getClass();
        forEach(EncodingKt.encode$default(charsetEncoderNewEncoder, str, 0, 0, 6, null), new n91() { // from class: x00
            @Override // p000.n91
            public final Object invoke(Object obj) {
                return CodecsKt.encodeURLQueryComponent$lambda$4$lambda$3(z2, sb, z, ((Byte) obj).byteValue());
            }
        });
        return sb.toString();
    }

    public static /* synthetic */ String encodeURLQueryComponent$default(String str, boolean z, boolean z2, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            charset = C2542my.f10865b;
        }
        return encodeURLQueryComponent(str, z, z2, charset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit encodeURLQueryComponent$lambda$4$lambda$3(boolean z, StringBuilder sb, boolean z2, byte b) {
        if (b == 32) {
            if (z) {
                sb.append('+');
            } else {
                sb.append("%20");
            }
        } else if (URL_ALPHABET.contains(Byte.valueOf(b)) || (!z2 && URL_PROTOCOL_PART.contains(Byte.valueOf(b)))) {
            sb.append((char) b);
        } else {
            sb.append(percentEncode(b));
        }
        return Unit.INSTANCE;
    }

    private static final void forEach(i44 i44Var, n91 n91Var) {
        ByteReadPacketKt.takeWhile(i44Var, new C2381jt(3, n91Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forEach$lambda$11(n91 n91Var, C2757rs c2757rs) {
        c2757rs.getClass();
        while (BufferKt.canRead(c2757rs)) {
            n91Var.invoke(Byte.valueOf(c2757rs.readByte()));
        }
        return true;
    }

    public static final Set<Character> getATTRIBUTE_CHARACTERS() {
        return ATTRIBUTE_CHARACTERS;
    }

    private static final char hexDigitToChar(int i) {
        return (char) ((i < 0 || i >= 10) ? ((char) (i + 65)) - '\n' : i + 48);
    }

    public static final String percentEncode(String str, Set<Character> set) {
        str.getClass();
        set.getClass();
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (!set.contains(Character.valueOf(str.charAt(i2)))) {
                i++;
            }
        }
        if (i == 0) {
            return str;
        }
        byte[] byteArray = StringsKt.toByteArray(str, C2542my.f10865b);
        int length = str.length() - i;
        char[] cArr = new char[((byteArray.length - length) * 3) + length];
        int i3 = 0;
        for (byte b : byteArray) {
            char c = (char) b;
            if (set.contains(Character.valueOf(c))) {
                cArr[i3] = c;
                i3++;
            } else {
                cArr[i3] = '%';
                int i4 = i3 + 2;
                cArr[i3 + 1] = hexDigitToChar((b & 255) >> 4);
                i3 += 3;
                cArr[i4] = hexDigitToChar(b & 15);
            }
        }
        return new String(cArr);
    }

    private static final String percentEncode(byte b) {
        return new String(new char[]{'%', hexDigitToChar((b & 255) >> 4), hexDigitToChar(b & 15)});
    }
}
