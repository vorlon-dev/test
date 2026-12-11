package io.ktor.client.plugins.internal;

import io.ktor.utils.p007io.WriterScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.kh0;
import p000.pa4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "io.ktor.client.plugins.internal.ByteChannelReplay$CopyFromSourceTask$receiveBody$1", m6770f = "ByteChannelReplay.kt", m6771l = {58, 59, 63, 64}, m6772m = "invokeSuspend")
public final class ByteChannelReplay$CopyFromSourceTask$receiveBody$1 extends pa4 implements ba1 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ByteChannelReplay this$0;
    final /* synthetic */ ByteChannelReplay.CopyFromSourceTask this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelReplay$CopyFromSourceTask$receiveBody$1(ByteChannelReplay byteChannelReplay, ByteChannelReplay.CopyFromSourceTask copyFromSourceTask, Continuation<? super ByteChannelReplay$CopyFromSourceTask$receiveBody$1> continuation) {
        super(2, continuation);
        this.this$0 = byteChannelReplay;
        this.this$1 = copyFromSourceTask;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ByteChannelReplay$CopyFromSourceTask$receiveBody$1 byteChannelReplay$CopyFromSourceTask$receiveBody$1 = new ByteChannelReplay$CopyFromSourceTask$receiveBody$1(this.this$0, this.this$1, continuation);
        byteChannelReplay$CopyFromSourceTask$receiveBody$1.L$0 = obj;
        return byteChannelReplay$CopyFromSourceTask$receiveBody$1;
    }

    @Override // p000.ba1
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((ByteChannelReplay$CopyFromSourceTask$receiveBody$1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c A[PHI: r1 r7 r11
  0x004c: PHI (r1v2 io.ktor.utils.io.WriterScope) = (r1v5 io.ktor.utils.io.WriterScope), (r1v16 io.ktor.utils.io.WriterScope) binds: [B:34:0x00b2, B:19:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r7v2 y34) = (r7v3 y34), (r7v10 y34) binds: [B:34:0x00b2, B:19:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r11v4 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:34:0x00b2, B:19:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[Catch: all -> 0x0026, TRY_ENTER, TryCatch #1 {all -> 0x0026, blocks: (B:9:0x0021, B:45:0x00ec, B:25:0x0068, B:28:0x0076, B:30:0x0080, B:33:0x0096, B:36:0x00b5, B:37:0x00b8, B:39:0x00c2, B:42:0x00d9, B:46:0x00f2, B:48:0x00fc, B:51:0x0112, B:16:0x003b, B:19:0x0049, B:22:0x0057), top: B:55:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[Catch: all -> 0x0026, TryCatch #1 {all -> 0x0026, blocks: (B:9:0x0021, B:45:0x00ec, B:25:0x0068, B:28:0x0076, B:30:0x0080, B:33:0x0096, B:36:0x00b5, B:37:0x00b8, B:39:0x00c2, B:42:0x00d9, B:46:0x00f2, B:48:0x00fc, B:51:0x0112, B:16:0x003b, B:19:0x0049, B:22:0x0057), top: B:55:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[Catch: all -> 0x0026, PHI: r1 r7
  0x0096: PHI (r1v5 io.ktor.utils.io.WriterScope) = (r1v6 io.ktor.utils.io.WriterScope), (r1v6 io.ktor.utils.io.WriterScope), (r1v13 io.ktor.utils.io.WriterScope) binds: [B:29:0x007e, B:31:0x0093, B:22:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x0096: PHI (r7v3 y34) = (r7v4 y34), (r7v4 y34), (r7v8 y34) binds: [B:29:0x007e, B:31:0x0093, B:22:0x0057] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0026, blocks: (B:9:0x0021, B:45:0x00ec, B:25:0x0068, B:28:0x0076, B:30:0x0080, B:33:0x0096, B:36:0x00b5, B:37:0x00b8, B:39:0x00c2, B:42:0x00d9, B:46:0x00f2, B:48:0x00fc, B:51:0x0112, B:16:0x003b, B:19:0x0049, B:22:0x0057), top: B:55:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2 A[Catch: all -> 0x0026, Exception -> 0x00ec, TryCatch #0 {Exception -> 0x00ec, blocks: (B:9:0x0021, B:37:0x00b8, B:39:0x00c2, B:42:0x00d9, B:16:0x003b), top: B:55:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[Catch: all -> 0x0026, Exception -> 0x00ec, PHI: r1 r7 r8
  0x00d9: PHI (r1v1 ??) = (r1v21 ??), (r1v22 ??) binds: [B:40:0x00d6, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x00d9: PHI (r7v1 y34) = (r7v2 y34), (r7v12 y34) binds: [B:40:0x00d6, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x00d9: PHI (r8v0 io.ktor.utils.io.WriterScope) = (r8v1 io.ktor.utils.io.WriterScope), (r8v9 io.ktor.utils.io.WriterScope) binds: [B:40:0x00d6, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x00ec, blocks: (B:9:0x0021, B:37:0x00b8, B:39:0x00c2, B:42:0x00d9, B:16:0x003b), top: B:55:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec A[Catch: all -> 0x0026, PHI: r1 r7 r8
  0x00ec: PHI (r1v7 ??) = (r1v0 ??), (r1v1 ??), (r1v4 ??), (r1v4 ??), (r1v20 ??) binds: [B:57:0x00ec, B:43:0x00e9, B:54:0x00ec, B:38:0x00c0, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r7v5 y34) = (r7v1 y34), (r7v2 y34), (r7v2 y34), (r7v14 y34) binds: [B:43:0x00e9, B:54:0x00ec, B:38:0x00c0, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r8v7 io.ktor.utils.io.WriterScope) = 
  (r8v0 io.ktor.utils.io.WriterScope)
  (r8v1 io.ktor.utils.io.WriterScope)
  (r8v1 io.ktor.utils.io.WriterScope)
  (r8v11 io.ktor.utils.io.WriterScope)
 binds: [B:43:0x00e9, B:54:0x00ec, B:38:0x00c0, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x0026, blocks: (B:9:0x0021, B:45:0x00ec, B:25:0x0068, B:28:0x0076, B:30:0x0080, B:33:0x0096, B:36:0x00b5, B:37:0x00b8, B:39:0x00c2, B:42:0x00d9, B:46:0x00f2, B:48:0x00fc, B:51:0x0112, B:16:0x003b, B:19:0x0049, B:22:0x0057), top: B:55:0x000b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0113: INVOKE (r7 I:uk3) INTERFACE call: uk3.close():void A[MD:():void (m)] (LINE:276), block:B:52:0x0113 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20, types: [i44] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4, types: [i44, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [i44] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00c0 -> B:45:0x00ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00e9 -> B:45:0x00ec). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC2620on
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.internal.ByteChannelReplay$CopyFromSourceTask$receiveBody$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
