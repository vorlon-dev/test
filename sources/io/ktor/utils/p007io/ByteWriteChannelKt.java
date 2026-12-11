package io.ktor.utils.p007io;

import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.n91;
import p000.oa1;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteWriteChannelKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelKt$close$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class C20851 extends oa1 implements n91 {
        public C20851(Object obj) {
            super(1, obj, ByteWriteChannel.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p000.n91
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((ByteWriteChannel) this.receiver).flushAndClose(continuation);
        }
    }

    public static final void cancel(ByteChannel byteChannel) {
        byteChannel.getClass();
        byteChannel.cancel(new IOException("Channel was cancelled"));
    }

    public static final void close(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        ByteWriteChannelOperationsKt.fireAndForget(new C20851(byteWriteChannel));
    }

    @InternalAPI
    public static final Object flushIfNeeded(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        ByteReadChannelOperationsKt.rethrowCloseCauseIfNeeded(byteWriteChannel);
        ByteChannel byteChannel = byteWriteChannel instanceof ByteChannel ? (ByteChannel) byteWriteChannel : null;
        if ((byteChannel == null || !byteChannel.getAutoFlush()) && BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer()) < 1048576) {
            return Unit.INSTANCE;
        }
        Object objFlush = byteWriteChannel.flush(continuation);
        return objFlush == vz1.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
    }

    public static final void cancel(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        byteWriteChannel.cancel(new IOException("Channel was cancelled"));
    }
}
