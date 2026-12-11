package io.ktor.utils.p007io.core;

import io.ktor.utils.p007io.charsets.CharsetJVMKt;
import io.ktor.utils.p007io.charsets.EncodingKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import p000.AbstractC1340e1;
import p000.C0003a1;
import p000.C2542my;
import p000.C2757rs;
import p000.g36;
import p000.i44;
import p000.j40;
import p000.tx3;
import p000.v74;
import p000.vc4;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StringsKt {
    public static final String String(byte[] bArr, int i, int i2, Charset charset) {
        bArr.getClass();
        charset.getClass();
        if (charset.equals(C2542my.f10865b)) {
            return v74.m10596J0(bArr, i, i2 + i);
        }
        C2757rs c2757rs = new C2757rs();
        BytePacketBuilderKt.writeFully(c2757rs, bArr, i, i2);
        return readText$default(c2757rs, charset, 0, 2, null);
    }

    public static /* synthetic */ String String$default(byte[] bArr, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 8) != 0) {
            charset = C2542my.f10865b;
        }
        return String(bArr, i, i2, charset);
    }

    private static final Void prematureEndOfStreamToReadChars(int i) throws EOFException {
        throw new EOFException(vc4.m10662o(i, "Not enough input bytes to read ", " characters."));
    }

    public static final byte[] readBytes(i44 i44Var) {
        i44Var.getClass();
        return g36.m4030p(i44Var, -1);
    }

    public static final String readText(i44 i44Var, Charset charset, int i) {
        i44Var.getClass();
        charset.getClass();
        if (!charset.equals(C2542my.f10865b)) {
            return EncodingKt.decode(charset.newDecoder(), i44Var, i);
        }
        if (i == Integer.MAX_VALUE) {
            return tx3.m10194x(i44Var);
        }
        long jMin = Math.min(i44Var.mo4808a().f14975c, i);
        i44Var.mo4809d(jMin);
        return tx3.m10180h(i44Var.mo4808a(), jMin);
    }

    public static /* synthetic */ String readText$default(i44 i44Var, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = C2542my.f10865b;
        }
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(i44Var, charset, i);
    }

    public static final String readTextExact(i44 i44Var, Charset charset, int i) {
        i44Var.getClass();
        charset.getClass();
        return readTextExactCharacters(i44Var, i, charset);
    }

    public static /* synthetic */ String readTextExact$default(i44 i44Var, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = C2542my.f10865b;
        }
        return readTextExact(i44Var, charset, i);
    }

    public static final String readTextExactCharacters(i44 i44Var, int i, Charset charset) throws EOFException {
        i44Var.getClass();
        charset.getClass();
        String text = readText(i44Var, charset, i);
        if (text.length() >= i) {
            return text;
        }
        prematureEndOfStreamToReadChars(i);
        throw new j40(3);
    }

    public static /* synthetic */ String readTextExactCharacters$default(i44 i44Var, int i, Charset charset, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            charset = C2542my.f10865b;
        }
        return readTextExactCharacters(i44Var, i, charset);
    }

    public static final byte[] toByteArray(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        Charset charset2 = C2542my.f10865b;
        if (!charset.equals(charset2)) {
            return CharsetJVMKt.encodeToByteArray(charset.newEncoder(), str, 0, str.length());
        }
        int length = str.length();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int length2 = str.length();
        c0003a1.getClass();
        C0003a1.m6a(0, length, length2);
        CharsetEncoder charsetEncoderNewEncoder = charset2.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, 0, length));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            bArrArray.getClass();
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                bArrArray2.getClass();
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public static /* synthetic */ byte[] toByteArray$default(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C2542my.f10865b;
        }
        return toByteArray(str, charset);
    }

    public static final void writeText(y34 y34Var, char[] cArr, int i, int i2, Charset charset) {
        y34Var.getClass();
        cArr.getClass();
        charset.getClass();
        if (charset == C2542my.f10865b) {
            tx3.m10170H(y34Var, v74.m10594H0(cArr, i, i + i2), 0, i2 - i);
        } else {
            EncodingKt.encode(charset.newEncoder(), cArr, i, i2, y34Var);
        }
    }

    public static /* synthetic */ void writeText$default(y34 y34Var, CharSequence charSequence, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        if ((i3 & 8) != 0) {
            charset = C2542my.f10865b;
        }
        writeText(y34Var, charSequence, i, i2, charset);
    }

    public static final byte[] readBytes(i44 i44Var, int i) {
        i44Var.getClass();
        return g36.m4029o(i44Var, i);
    }

    public static /* synthetic */ void writeText$default(y34 y34Var, char[] cArr, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        if ((i3 & 8) != 0) {
            charset = C2542my.f10865b;
        }
        writeText(y34Var, cArr, i, i2, charset);
    }

    public static final void writeText(y34 y34Var, CharSequence charSequence, int i, int i2, Charset charset) {
        y34Var.getClass();
        charSequence.getClass();
        charset.getClass();
        if (charset == C2542my.f10865b) {
            tx3.m10170H(y34Var, charSequence.toString(), i, i2);
        } else {
            EncodingKt.encodeToImpl(charset.newEncoder(), y34Var, charSequence, i, i2);
        }
    }
}
