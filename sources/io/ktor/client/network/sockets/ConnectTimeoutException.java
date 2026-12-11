package io.ktor.client.network.sockets;

import java.net.ConnectException;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConnectTimeoutException extends ConnectException {
    private final Throwable cause;

    public /* synthetic */ ConnectTimeoutException(String str, Throwable th, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : th);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectTimeoutException(String str, Throwable th) {
        super(str);
        str.getClass();
        this.cause = th;
    }
}
