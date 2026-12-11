package io.ktor.utils.p007io;

import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ClosedReadChannelException extends ClosedByteChannelException {
    public /* synthetic */ ClosedReadChannelException(Throwable th, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : th);
    }

    public ClosedReadChannelException(Throwable th) {
        super(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClosedReadChannelException() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
