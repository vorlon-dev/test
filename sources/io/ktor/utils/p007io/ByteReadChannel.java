package io.ktor.utils.p007io;

import kotlin.coroutines.Continuation;
import p000.C2757rs;
import p000.a34;
import p000.i44;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ByteReadChannel {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ByteReadChannel Empty = new ByteReadChannel() { // from class: io.ktor.utils.io.ByteReadChannel$Companion$Empty$1
            private final Throwable closedCause;
            private final i44 readBuffer = new C2757rs();

            @Override // io.ktor.utils.p007io.ByteReadChannel
            public Object awaitContent(int i, Continuation<? super Boolean> continuation) {
                return Boolean.FALSE;
            }

            @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
            public Throwable getClosedCause() {
                return this.closedCause;
            }

            @Override // io.ktor.utils.p007io.ByteReadChannel
            public i44 getReadBuffer() {
                return this.readBuffer;
            }

            @Override // io.ktor.utils.p007io.ByteReadChannel
            public boolean isClosedForRead() {
                return true;
            }

            @InternalAPI
            public static /* synthetic */ void getReadBuffer$annotations() {
            }

            @Override // io.ktor.utils.p007io.ByteReadChannel, io.ktor.utils.p007io.ByteWriteChannel
            public void cancel(Throwable th) {
            }
        };

        private Companion() {
        }

        public final ByteReadChannel getEmpty() {
            return Empty;
        }
    }

    Object awaitContent(int i, Continuation<? super Boolean> continuation);

    void cancel(Throwable th);

    Throwable getClosedCause();

    i44 getReadBuffer();

    boolean isClosedForRead();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static /* synthetic */ Object awaitContent$default(ByteReadChannel byteReadChannel, int i, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                a34.m138k("Super calls with default arguments not supported in this target, function: awaitContent");
                return null;
            }
            if ((i2 & 1) != 0) {
                i = 1;
            }
            return byteReadChannel.awaitContent(i, continuation);
        }

        @InternalAPI
        public static /* synthetic */ void getReadBuffer$annotations() {
        }
    }
}
