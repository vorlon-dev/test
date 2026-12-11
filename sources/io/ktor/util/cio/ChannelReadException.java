package io.ktor.util.cio;

import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ChannelReadException extends ChannelIOException {
    public /* synthetic */ ChannelReadException(String str, Throwable th, int i, si0 si0Var) {
        this((i & 1) != 0 ? "Cannot read from a channel" : str, th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelReadException(String str, Throwable th) {
        super(str, th);
        str.getClass();
        th.getClass();
    }
}
