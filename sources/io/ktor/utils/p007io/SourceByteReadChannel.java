package io.ktor.utils.p007io;

import java.io.IOException;
import kotlin.coroutines.Continuation;
import p000.i44;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SourceByteReadChannel implements ByteReadChannel {
    private volatile CloseToken closed;
    private final i44 source;

    public SourceByteReadChannel(i44 i44Var) {
        i44Var.getClass();
        this.source = i44Var;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public Object awaitContent(int i, Continuation<? super Boolean> continuation) throws Throwable {
        Throwable closedCause = getClosedCause();
        if (closedCause == null) {
            return Boolean.valueOf(this.source.request(i));
        }
        throw closedCause;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
    public void cancel(Throwable th) throws Exception {
        String message;
        if (this.closed != null) {
            return;
        }
        this.source.close();
        if (th == null || (message = th.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        this.closed = new CloseToken(new IOException(message, th));
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
    public Throwable getClosedCause() {
        CloseToken closeToken = this.closed;
        if (closeToken != null) {
            return CloseToken.wrapCause$default(closeToken, null, 1, null);
        }
        return null;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public i44 getReadBuffer() throws Throwable {
        Throwable closedCause = getClosedCause();
        if (closedCause == null) {
            return this.source.mo4808a();
        }
        throw closedCause;
    }

    @Override // io.ktor.utils.p007io.ByteReadChannel
    public boolean isClosedForRead() {
        return this.source.mo4810e();
    }

    @InternalAPI
    public static /* synthetic */ void getReadBuffer$annotations() {
    }
}
