package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.websocket.RawWebSocketCommon$readerJob$1", m6770f = "RawWebSocketCommon.kt", m6771l = {98, 102, 105, 109}, m6772m = "invokeSuspend")
public final class RawWebSocketCommon$readerJob$1 extends pa4 implements ba1 {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawWebSocketCommon$readerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation<? super RawWebSocketCommon$readerJob$1> continuation) {
        super(2, continuation);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RawWebSocketCommon$readerJob$1(this.this$0, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((RawWebSocketCommon$readerJob$1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0045 A[Catch: all -> 0x0034, CancellationException -> 0x0036, ProtocolViolationException -> 0x0038, FrameTooBigException -> 0x003b, EOFException | s00 -> 0x009b, EOFException | s00 -> 0x009b, TRY_ENTER, TryCatch #1 {EOFException | s00 -> 0x009b, blocks: (B:18:0x0030, B:30:0x0045, B:30:0x0045, B:33:0x0061, B:33:0x0061, B:35:0x006d, B:35:0x006d, B:39:0x007f, B:39:0x007f, B:38:0x0077, B:38:0x0077, B:40:0x0082, B:40:0x0082, B:27:0x003e), top: B:63:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 A[Catch: all -> 0x0034, CancellationException -> 0x0036, ProtocolViolationException -> 0x0038, FrameTooBigException -> 0x003b, EOFException | s00 -> 0x009b, EOFException | s00 -> 0x009b, PHI: r10
  0x0061: PHI (r10v10 java.lang.Object) = (r10v15 java.lang.Object), (r10v0 java.lang.Object) binds: [B:31:0x005d, B:27:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {EOFException | s00 -> 0x009b, blocks: (B:18:0x0030, B:30:0x0045, B:30:0x0045, B:33:0x0061, B:33:0x0061, B:35:0x006d, B:35:0x006d, B:39:0x007f, B:39:0x007f, B:38:0x0077, B:38:0x0077, B:40:0x0082, B:40:0x0082, B:27:0x003e), top: B:63:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d A[Catch: all -> 0x0034, CancellationException -> 0x0036, ProtocolViolationException -> 0x0038, FrameTooBigException -> 0x003b, EOFException | s00 -> 0x009b, EOFException | s00 -> 0x009b, TryCatch #1 {EOFException | s00 -> 0x009b, blocks: (B:18:0x0030, B:30:0x0045, B:30:0x0045, B:33:0x0061, B:33:0x0061, B:35:0x006d, B:35:0x006d, B:39:0x007f, B:39:0x007f, B:38:0x0077, B:38:0x0077, B:40:0x0082, B:40:0x0082, B:27:0x003e), top: B:63:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[Catch: all -> 0x0034, CancellationException -> 0x0036, ProtocolViolationException -> 0x0038, FrameTooBigException -> 0x003b, EOFException | s00 -> 0x009b, EOFException | s00 -> 0x009b, TryCatch #1 {EOFException | s00 -> 0x009b, blocks: (B:18:0x0030, B:30:0x0045, B:30:0x0045, B:33:0x0061, B:33:0x0061, B:35:0x006d, B:35:0x006d, B:39:0x007f, B:39:0x007f, B:38:0x0077, B:38:0x0077, B:40:0x0082, B:40:0x0082, B:27:0x003e), top: B:63:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x008e -> B:30:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon$readerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
