package io.ktor.utils.p007io;

import io.ktor.utils.p007io.core.StringsKt;
import java.nio.charset.Charset;
import p000.C2542my;
import p000.C2757rs;
import p000.i44;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteChannelCtorKt {
    public static final ByteReadChannel ByteReadChannel(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        return ByteReadChannel$default(StringsKt.toByteArray(str, charset), 0, 0, 6, null);
    }

    public static /* synthetic */ ByteReadChannel ByteReadChannel$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return ByteReadChannel(bArr, i, i2);
    }

    public static /* synthetic */ ByteReadChannel ByteReadChannel$default(String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = C2542my.f10865b;
        }
        return ByteReadChannel(str, charset);
    }

    public static final ByteReadChannel ByteReadChannel(byte[] bArr, int i, int i2) {
        bArr.getClass();
        C2757rs c2757rs = new C2757rs();
        c2757rs.write(bArr, i, i2 + i);
        return ByteReadChannel(c2757rs);
    }

    public static final ByteReadChannel ByteReadChannel(i44 i44Var) {
        i44Var.getClass();
        return new SourceByteReadChannel(i44Var);
    }
}
