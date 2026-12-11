package io.ktor.utils.p007io.core;

import p000.i44;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InputKt {
    public static final boolean getEndOfInput(i44 i44Var) {
        i44Var.getClass();
        return i44Var.mo4810e();
    }

    public static final int readAvailable(i44 i44Var, byte[] bArr, int i, int i2) {
        i44Var.getClass();
        bArr.getClass();
        int iMo4806D = i44Var.mo4806D(bArr, i, i2 + i);
        if (iMo4806D == -1) {
            return 0;
        }
        return iMo4806D;
    }

    public static /* synthetic */ int readAvailable$default(i44 i44Var, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(i44Var, bArr, i, i2);
    }
}
