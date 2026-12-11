package io.ktor.utils.p007io.charsets;

import io.ktor.utils.p007io.core.ByteReadPacketKt;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import p000.C1496gu;
import p000.C2542my;
import p000.g36;
import p000.i44;
import p000.nz1;
import p000.tx3;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CharsetJVMKt {
    public static final int decode(CharsetDecoder charsetDecoder, i44 i44Var, Appendable appendable, int i) {
        charsetDecoder.getClass();
        i44Var.getClass();
        appendable.getClass();
        if (nz1.m7903b(getCharset(charsetDecoder), C2542my.f10865b)) {
            String strM10194x = tx3.m10194x(i44Var);
            appendable.append(strM10194x);
            return strM10194x.length();
        }
        long remaining = ByteReadPacketKt.getRemaining(i44Var);
        byte[] bArrM4030p = g36.m4030p(i44Var, -1);
        C1496gu.Companion.getClass();
        Charset charset = getCharset(charsetDecoder);
        charset.getClass();
        appendable.append(new String(bArrM4030p, charset));
        return (int) remaining;
    }

    public static final int encodeImpl(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, y34 y34Var) {
        charsetEncoder.getClass();
        charSequence.getClass();
        y34Var.getClass();
        byte[] bArrEncodeToByteArray = encodeToByteArray(charsetEncoder, charSequence, i, i2);
        y34Var.write(bArrEncodeToByteArray, 0, bArrEncodeToByteArray.length);
        return bArrEncodeToByteArray.length;
    }

    public static final byte[] encodeToByteArray(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) {
        charsetEncoder.getClass();
        charSequence.getClass();
        if (!(charSequence instanceof String)) {
            return encodeToByteArraySlow(charsetEncoder, charSequence, i, i2);
        }
        if (i == 0) {
            String str = (String) charSequence;
            if (i2 == str.length()) {
                byte[] bytes = str.getBytes(charsetEncoder.charset());
                bytes.getClass();
                return bytes;
            }
        }
        byte[] bytes2 = ((String) charSequence).substring(i, i2).getBytes(charsetEncoder.charset());
        bytes2.getClass();
        return bytes2;
    }

    public static /* synthetic */ byte[] encodeToByteArray$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return encodeToByteArray(charsetEncoder, charSequence, i, i2);
    }

    public static final byte[] encodeToByteArrayImpl(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) {
        charsetEncoder.getClass();
        charSequence.getClass();
        throw new IllegalStateException("Not needed on jvm");
    }

    public static /* synthetic */ byte[] encodeToByteArrayImpl$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return encodeToByteArrayImpl(charsetEncoder, charSequence, i, i2);
    }

    private static final byte[] encodeToByteArraySlow(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) throws CharacterCodingException {
        ByteBuffer byteBufferEncode = charsetEncoder.encode(CharBuffer.wrap(charSequence, i, i2));
        byte[] bArr = null;
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            byte[] bArrArray = byteBufferEncode.array();
            if (bArrArray.length == byteBufferEncode.remaining()) {
                bArr = bArrArray;
            }
        }
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr2);
        return bArr2;
    }

    public static final Charset forName(C2542my c2542my, String str) {
        c2542my.getClass();
        str.getClass();
        Charset charsetForName = Charset.forName(str);
        charsetForName.getClass();
        return charsetForName;
    }

    public static final Charset getCharset(CharsetEncoder charsetEncoder) {
        charsetEncoder.getClass();
        Charset charset = charsetEncoder.charset();
        charset.getClass();
        return charset;
    }

    public static final String getName(Charset charset) {
        charset.getClass();
        String strName = charset.name();
        strName.getClass();
        return strName;
    }

    public static final boolean isSupported(C2542my c2542my, String str) {
        c2542my.getClass();
        str.getClass();
        return Charset.isSupported(str);
    }

    public static final Charset getCharset(CharsetDecoder charsetDecoder) {
        charsetDecoder.getClass();
        Charset charset = charsetDecoder.charset();
        charset.getClass();
        return charset;
    }

    public static /* synthetic */ void Charset$annotations() {
    }
}
