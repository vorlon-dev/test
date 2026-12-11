package io.ktor.websocket;

import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C1334dx;
import p000.InterfaceC2437kw;
import p000.c22;
import p000.f12;
import p000.f40;
import p000.fa0;
import p000.h12;
import p000.kh0;
import p000.la0;
import p000.nw3;
import p000.pd6;
import p000.qa0;
import p000.sa0;
import p000.si0;
import p000.vz1;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketWriter implements qa0 {
    private final fa0 coroutineContext;
    private boolean masking;
    private final ObjectPool<ByteBuffer> pool;
    private final InterfaceC2437kw queue;
    private final Serializer serializer;
    private final ByteWriteChannel writeChannel;
    private final f12 writeLoopJob;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class FlushRequest {
        private final f40 done;

        public FlushRequest(f12 f12Var) {
            this.done = new h12(f12Var);
        }

        public final Object await(Continuation<? super Unit> continuation) {
            Object objJoin = ((c22) this.done).join(continuation);
            return objJoin == vz1.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
        }

        public final boolean complete() {
            h12 h12Var = (h12) this.done;
            h12Var.getClass();
            return h12Var.m1801z(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.WebSocketWriter$drainQueueAndSerialize$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.WebSocketWriter", m6770f = "WebSocketWriter.kt", m6771l = {125, TsExtractor.TS_STREAM_TYPE_AC3, 143}, m6772m = "drainQueueAndSerialize")
    public static final class C21201 extends z80 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21201(Continuation<? super C21201> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketWriter.this.drainQueueAndSerialize(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.WebSocketWriter$flush$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.WebSocketWriter", m6770f = "WebSocketWriter.kt", m6771l = {163, 166, 171}, m6772m = "flush")
    public static final class C21211 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21211(Continuation<? super C21211> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketWriter.this.flush(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.WebSocketWriter$writeLoop$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.WebSocketWriter", m6770f = "WebSocketWriter.kt", m6771l = {50, 52, MdtaMetadataEntry.TYPE_INDICATOR_INT32, MdtaMetadataEntry.TYPE_INDICATOR_INT32, MdtaMetadataEntry.TYPE_INDICATOR_INT32, MdtaMetadataEntry.TYPE_INDICATOR_INT32}, m6772m = "writeLoop")
    public static final class C21221 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21221(Continuation<? super C21221> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketWriter.this.writeLoop(null, this);
        }
    }

    public WebSocketWriter(ByteWriteChannel byteWriteChannel, fa0 fa0Var, boolean z, ObjectPool<ByteBuffer> objectPool) {
        byteWriteChannel.getClass();
        fa0Var.getClass();
        objectPool.getClass();
        this.writeChannel = byteWriteChannel;
        this.coroutineContext = fa0Var;
        this.masking = z;
        this.pool = objectPool;
        this.queue = pd6.m8854a(8, null, 6);
        this.serializer = new Serializer();
        this.writeLoopJob = ym4.m11703r(this, new la0("ws-writer"), sa0.f15292c, new WebSocketWriter$writeLoopJob$1(this, null));
    }

    private final void drainQueueAndDiscard() {
        this.queue.close(null);
        while (true) {
            try {
                Object objM3230b = C1334dx.m3230b(this.queue.mo7874b());
                if (objM3230b == null) {
                    return;
                }
                if (!(objM3230b instanceof Frame.Close) && !(objM3230b instanceof Frame.Ping) && !(objM3230b instanceof Frame.Pong)) {
                    if (objM3230b instanceof FlushRequest) {
                        ((FlushRequest) objM3230b).complete();
                    } else if (!(objM3230b instanceof Frame.Text) && !(objM3230b instanceof Frame.Binary)) {
                        throw new IllegalArgumentException("unknown message " + objM3230b);
                    }
                }
            } catch (CancellationException unused) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x0100 A[PHI: r10 r11 r12
  0x0100: PHI (r10v4 bm3) = (r10v6 bm3), (r10v8 bm3) binds: [B:57:0x00f1, B:76:0x014f] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r11v7 ??) = (r11v22 ??), (r11v23 ??) binds: [B:57:0x00f1, B:76:0x014f] A[DONT_GENERATE, DONT_INLINE]
  0x0100: PHI (r12v6 java.nio.ByteBuffer) = (r12v7 java.nio.ByteBuffer), (r12v8 java.nio.ByteBuffer) binds: [B:57:0x00f1, B:76:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x011c -> B:72:0x0142). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0122 -> B:72:0x0142). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0128 -> B:72:0x0142). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x013a -> B:71:0x013d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object drainQueueAndSerialize(io.ktor.websocket.Frame r10, java.nio.ByteBuffer r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.drainQueueAndSerialize(io.ktor.websocket.Frame, java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0087 A[Catch: all -> 0x00ac, ChannelWriteException -> 0x00af, TryCatch #4 {ChannelWriteException -> 0x00af, all -> 0x00ac, blocks: (B:38:0x00a0, B:31:0x007f, B:33:0x0087, B:35:0x008f, B:46:0x00b2, B:48:0x00b6, B:49:0x00bc, B:50:0x00d2), top: B:73:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2 A[Catch: all -> 0x00ac, ChannelWriteException -> 0x00af, TryCatch #4 {ChannelWriteException -> 0x00af, all -> 0x00ac, blocks: (B:38:0x00a0, B:31:0x007f, B:33:0x0087, B:35:0x008f, B:46:0x00b2, B:48:0x00b6, B:49:0x00bc, B:50:0x00d2), top: B:73:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6 A[Catch: all -> 0x00ac, ChannelWriteException -> 0x00af, TryCatch #4 {ChannelWriteException -> 0x00af, all -> 0x00ac, blocks: (B:38:0x00a0, B:31:0x007f, B:33:0x0087, B:35:0x008f, B:46:0x00b2, B:48:0x00b6, B:49:0x00bc, B:50:0x00d2), top: B:73:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009c -> B:73:0x00a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b6 -> B:41:0x00a9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object writeLoop(java.nio.ByteBuffer r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.writeLoop(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
    
        if (r5.await(r0) == r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object flush(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof io.ktor.websocket.WebSocketWriter.C21211
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.websocket.WebSocketWriter$flush$1 r0 = (io.ktor.websocket.WebSocketWriter.C21211) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketWriter$flush$1 r0 = new io.ktor.websocket.WebSocketWriter$flush$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L50
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L31
            kotlin.AbstractC2425a.m6890b(r9)
            goto L9c
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r6
        L37:
            java.lang.Object r8 = r0.L$0
            io.ktor.websocket.WebSocketWriter$FlushRequest r8 = (io.ktor.websocket.WebSocketWriter.FlushRequest) r8
            kotlin.AbstractC2425a.m6890b(r9)
            goto L8e
        L3f:
            java.lang.Object r2 = r0.L$1
            io.ktor.websocket.WebSocketWriter$FlushRequest r2 = (io.ktor.websocket.WebSocketWriter.FlushRequest) r2
            java.lang.Object r5 = r0.L$0
            io.ktor.websocket.WebSocketWriter$FlushRequest r5 = (io.ktor.websocket.WebSocketWriter.FlushRequest) r5
            kotlin.AbstractC2425a.m6890b(r9)     // Catch: java.lang.Throwable -> L4b p000.t00 -> L4d
            goto L8f
        L4b:
            r8 = move-exception
            goto L77
        L4d:
            r9 = r2
            r2 = r5
            goto L7b
        L50:
            kotlin.AbstractC2425a.m6890b(r9)
            io.ktor.websocket.WebSocketWriter$FlushRequest r2 = new io.ktor.websocket.WebSocketWriter$FlushRequest
            fa0 r9 = r8.getCoroutineContext()
            xp0 r7 = p000.xp0.f19105d
            da0 r9 = r9.get(r7)
            f12 r9 = (p000.f12) r9
            r2.<init>(r9)
            kw r9 = r8.queue     // Catch: java.lang.Throwable -> L4b p000.t00 -> L75
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L4b p000.t00 -> L75
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L4b p000.t00 -> L75
            r0.label = r5     // Catch: java.lang.Throwable -> L4b p000.t00 -> L75
            java.lang.Object r8 = r9.send(r2, r0)     // Catch: java.lang.Throwable -> L4b p000.t00 -> L75
            if (r8 != r1) goto L73
            goto L9b
        L73:
            r5 = r2
            goto L8f
        L75:
            r9 = r2
            goto L7b
        L77:
            r2.complete()
            throw r8
        L7b:
            r9.complete()
            f12 r8 = r8.writeLoopJob
            r0.L$0 = r2
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r8 = r8.join(r0)
            if (r8 != r1) goto L8d
            goto L9b
        L8d:
            r8 = r2
        L8e:
            r5 = r8
        L8f:
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r8 = r5.await(r0)
            if (r8 != r1) goto L9c
        L9b:
            return r1
        L9c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketWriter.flush(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public final boolean getMasking() {
        return this.masking;
    }

    public final nw3 getOutgoing() {
        return this.queue;
    }

    public final ObjectPool<ByteBuffer> getPool() {
        return this.pool;
    }

    public final Object send(Frame frame, Continuation<? super Unit> continuation) {
        Object objSend = this.queue.send(frame, continuation);
        return objSend == vz1.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    public final void setMasking(boolean z) {
        this.masking = z;
    }

    public /* synthetic */ WebSocketWriter(ByteWriteChannel byteWriteChannel, fa0 fa0Var, boolean z, ObjectPool objectPool, int i, si0 si0Var) {
        this(byteWriteChannel, fa0Var, (i & 4) != 0 ? false : z, (i & 8) != 0 ? ByteBufferPoolKt.getKtorDefaultPool() : objectPool);
    }
}
