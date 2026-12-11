package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.websocket.RawWebSocketCommon$writerJob$1", m6770f = "RawWebSocketCommon.kt", m6771l = {62, 64, 65, 84, 84, 84, 84}, m6772m = "invokeSuspend")
public final class RawWebSocketCommon$writerJob$1 extends pa4 implements ba1 {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawWebSocketCommon$writerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation<? super RawWebSocketCommon$writerJob$1> continuation) {
        super(2, continuation);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RawWebSocketCommon$writerJob$1(this.this$0, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
        return ((RawWebSocketCommon$writerJob$1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c A[Catch: all -> 0x0026, ChannelWriteException -> 0x0029, PHI: r8
  0x004c: PHI (r8v23 java.lang.Object) = (r8v0 java.lang.Object), (r8v28 java.lang.Object) binds: [B:17:0x0032, B:21:0x0048] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {ChannelWriteException -> 0x0029, all -> 0x0026, blocks: (B:9:0x0022, B:32:0x0080, B:20:0x0039, B:23:0x004c, B:25:0x0050, B:29:0x006d, B:38:0x00ad, B:40:0x00b1, B:41:0x00b7, B:42:0x00cd, B:34:0x0084, B:16:0x002e, B:17:0x0032), top: B:68:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0026, ChannelWriteException -> 0x0029, TRY_ENTER, TryCatch #3 {ChannelWriteException -> 0x0029, all -> 0x0026, blocks: (B:9:0x0022, B:32:0x0080, B:20:0x0039, B:23:0x004c, B:25:0x0050, B:29:0x006d, B:38:0x00ad, B:40:0x00b1, B:41:0x00b7, B:42:0x00cd, B:34:0x0084, B:16:0x002e, B:17:0x0032), top: B:68:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1 A[Catch: all -> 0x0026, ChannelWriteException -> 0x0029, TryCatch #3 {ChannelWriteException -> 0x0029, all -> 0x0026, blocks: (B:9:0x0022, B:32:0x0080, B:20:0x0039, B:23:0x004c, B:25:0x0050, B:29:0x006d, B:38:0x00ad, B:40:0x00b1, B:41:0x00b7, B:42:0x00cd, B:34:0x0084, B:16:0x002e, B:17:0x0032), top: B:68:0x0009 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x007c -> B:32:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00b1 -> B:20:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon$writerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
