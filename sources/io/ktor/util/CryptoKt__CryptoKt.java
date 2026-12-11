package io.ktor.util;

import io.ktor.utils.p007io.InternalAPI;
import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import io.ktor.utils.p007io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.coroutines.Continuation;
import p000.AbstractC2606oe;
import p000.C2542my;
import p000.C2757rs;
import p000.g36;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class CryptoKt__CryptoKt {
    private static final char[] digits = CharsetKt.toCharArray("0123456789abcdef");

    @InternalAPI
    public static final Object build(Digest digest, String str, Charset charset, Continuation<? super byte[]> continuation) {
        digest.plusAssign(StringsKt.toByteArray(str, charset));
        return digest.build(continuation);
    }

    public static /* synthetic */ Object build$default(Digest digest, String str, Charset charset, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = C2542my.f10865b;
        }
        return CryptoKt.build(digest, str, charset, continuation);
    }

    public static final byte[] generateNonce(int i) {
        C2757rs c2757rs = new C2757rs();
        while (BytePacketBuilderKt.getSize(c2757rs) < i) {
            StringsKt.writeText$default(c2757rs, CryptoKt.generateNonce(), 0, 0, (Charset) null, 14, (Object) null);
        }
        return g36.m4029o(c2757rs, i);
    }

    public static final byte[] hex(String str) {
        str.getClass();
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strValueOf = String.valueOf(str.charAt(i2));
            AbstractC2606oe.m8084g(16);
            int i3 = Integer.parseInt(strValueOf, 16) << 4;
            String strValueOf2 = String.valueOf(str.charAt(i2 + 1));
            AbstractC2606oe.m8084g(16);
            bArr[i] = (byte) (Integer.parseInt(strValueOf2, 16) | i3);
        }
        return bArr;
    }

    @InternalAPI
    public static final Object build(Digest digest, byte[] bArr, Continuation<? super byte[]> continuation) {
        digest.plusAssign(bArr);
        return digest.build(continuation);
    }

    public static final String hex(byte[] bArr) {
        bArr.getClass();
        char[] cArr = new char[bArr.length * 2];
        char[] cArr2 = digits;
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr[i] = cArr2[(b & 255) >> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
