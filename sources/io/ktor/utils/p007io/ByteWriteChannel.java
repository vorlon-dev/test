package io.ktor.utils.p007io;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ByteWriteChannel {
    void cancel(Throwable th);

    Object flush(Continuation<? super Unit> continuation);

    Object flushAndClose(Continuation<? super Unit> continuation);

    Throwable getClosedCause();

    y34 getWriteBuffer();

    boolean isClosedForWrite();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        @InternalAPI
        public static /* synthetic */ void getWriteBuffer$annotations() {
        }
    }
}
