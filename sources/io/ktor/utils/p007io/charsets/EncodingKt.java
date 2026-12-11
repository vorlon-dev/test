package io.ktor.utils.p007io.charsets;

import io.ktor.utils.p007io.core.internal.CharArraySequence;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import p000.C0522cg;
import p000.C2757rs;
import p000.i44;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class EncodingKt {
    public static final String decode(CharsetDecoder charsetDecoder, i44 i44Var, int i) {
        charsetDecoder.getClass();
        i44Var.getClass();
        StringBuilder sb = new StringBuilder((int) Math.min(i, i44Var.mo4808a().f14975c));
        CharsetJVMKt.decode(charsetDecoder, i44Var, sb, i);
        return sb.toString();
    }

    public static /* synthetic */ String decode$default(CharsetDecoder charsetDecoder, i44 i44Var, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return decode(charsetDecoder, i44Var, i);
    }

    public static final i44 encode(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) {
        charsetEncoder.getClass();
        charSequence.getClass();
        C2757rs c2757rs = new C2757rs();
        encodeToImpl(charsetEncoder, c2757rs, charSequence, i, i2);
        return c2757rs;
    }

    public static /* synthetic */ i44 encode$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return encode(charsetEncoder, charSequence, i, i2);
    }

    public static final int encodeArrayImpl(CharsetEncoder charsetEncoder, char[] cArr, int i, int i2, y34 y34Var) {
        charsetEncoder.getClass();
        cArr.getClass();
        y34Var.getClass();
        int i3 = i2 - i;
        return CharsetJVMKt.encodeImpl(charsetEncoder, new CharArraySequence(cArr, i, i3), 0, i3, y34Var);
    }

    public static final void encodeToImpl(CharsetEncoder charsetEncoder, y34 y34Var, CharSequence charSequence, int i, int i2) {
        charsetEncoder.getClass();
        y34Var.getClass();
        charSequence.getClass();
        if (i >= i2) {
            return;
        }
        do {
            int iEncodeImpl = CharsetJVMKt.encodeImpl(charsetEncoder, charSequence, i, i2, y34Var);
            if (iEncodeImpl < 0) {
                C0522cg.m1953m("Check failed.");
                return;
            }
            i += iEncodeImpl;
        } while (i < i2);
    }

    public static final void encode(CharsetEncoder charsetEncoder, char[] cArr, int i, int i2, y34 y34Var) {
        charsetEncoder.getClass();
        cArr.getClass();
        y34Var.getClass();
        encodeArrayImpl(charsetEncoder, cArr, i, i2, y34Var);
    }
}
