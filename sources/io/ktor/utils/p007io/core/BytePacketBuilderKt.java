package io.ktor.utils.p007io.core;

import java.nio.charset.Charset;
import p000.C2757rs;
import p000.i44;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BytePacketBuilderKt {
    public static final y34 BytePacketBuilder() {
        return new C2757rs();
    }

    public static final void append(y34 y34Var, CharSequence charSequence, int i, int i2) {
        y34Var.getClass();
        charSequence.getClass();
        StringsKt.writeText$default(y34Var, charSequence, i, i2, (Charset) null, 8, (Object) null);
    }

    public static /* synthetic */ void append$default(y34 y34Var, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        append(y34Var, charSequence, i, i2);
    }

    public static final i44 build(y34 y34Var) {
        y34Var.getClass();
        return y34Var.mo7528a();
    }

    public static final int getSize(y34 y34Var) {
        y34Var.getClass();
        return (int) y34Var.mo7528a().f14975c;
    }

    public static final void writeFully(y34 y34Var, byte[] bArr, int i, int i2) {
        y34Var.getClass();
        bArr.getClass();
        y34Var.write(bArr, i, i2 + i);
    }

    public static /* synthetic */ void writeFully$default(y34 y34Var, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        writeFully(y34Var, bArr, i, i2);
    }

    public static final void writePacket(y34 y34Var, i44 i44Var) {
        y34Var.getClass();
        i44Var.getClass();
        y34Var.mo7530r(i44Var);
    }

    public static /* synthetic */ void BytePacketBuilder$annotations() {
    }

    public static /* synthetic */ void getSize$annotations(y34 y34Var) {
    }
}
