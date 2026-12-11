package io.ktor.websocket;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.InterfaceC2437kw;
import p000.c22;
import p000.f12;
import p000.f40;
import p000.fa0;
import p000.h12;
import p000.kh0;
import p000.la0;
import p000.mr0;
import p000.nw3;
import p000.pd6;
import p000.pl3;
import p000.sa0;
import p000.si0;
import p000.vz1;
import p000.xp0;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RawWebSocketCommon implements WebSocketSession {
    private final InterfaceC2437kw _incoming;
    private final InterfaceC2437kw _outgoing;
    private final fa0 coroutineContext;
    private final ByteReadChannel input;
    private int lastOpcode;
    private boolean masking;
    private long maxFrameSize;
    private final ByteWriteChannel output;
    private final f12 readerJob;
    private final f40 socketJob;
    private final f12 writerJob;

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

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommon$flush$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.RawWebSocketCommon", m6770f = "RawWebSocketCommon.kt", m6771l = {131, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, TsExtractor.TS_STREAM_TYPE_DTS_UHD}, m6772m = "flush")
    public static final class C21121 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21121(Continuation<? super C21121> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RawWebSocketCommon.this.flush(this);
        }
    }

    public RawWebSocketCommon(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, boolean z, fa0 fa0Var) {
        byteReadChannel.getClass();
        byteWriteChannel.getClass();
        fa0Var.getClass();
        this.input = byteReadChannel;
        this.output = byteWriteChannel;
        this.maxFrameSize = j;
        this.masking = z;
        h12 h12Var = new h12((f12) fa0Var.get(xp0.f19105d));
        this.socketJob = h12Var;
        this._incoming = pd6.m8854a(8, null, 6);
        this._outgoing = pd6.m8854a(8, null, 6);
        this.coroutineContext = fa0Var.plus(h12Var).plus(new la0("raw-ws"));
        la0 la0Var = new la0("ws-writer");
        RawWebSocketCommon$writerJob$1 rawWebSocketCommon$writerJob$1 = new RawWebSocketCommon$writerJob$1(this, null);
        sa0 sa0Var = sa0.f15292c;
        this.writerJob = ym4.m11703r(this, la0Var, sa0Var, rawWebSocketCommon$writerJob$1);
        this.readerJob = ym4.m11703r(this, new la0("ws-reader"), sa0Var, new RawWebSocketCommon$readerJob$1(this, null));
        h12Var.m4397O();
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
    @Override // io.ktor.websocket.WebSocketSession
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object flush(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof io.ktor.websocket.RawWebSocketCommon.C21121
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.websocket.RawWebSocketCommon$flush$1 r0 = (io.ktor.websocket.RawWebSocketCommon.C21121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.RawWebSocketCommon$flush$1 r0 = new io.ktor.websocket.RawWebSocketCommon$flush$1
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
            io.ktor.websocket.RawWebSocketCommon$FlushRequest r8 = (io.ktor.websocket.RawWebSocketCommon.FlushRequest) r8
            kotlin.AbstractC2425a.m6890b(r9)
            goto L8e
        L3f:
            java.lang.Object r2 = r0.L$1
            io.ktor.websocket.RawWebSocketCommon$FlushRequest r2 = (io.ktor.websocket.RawWebSocketCommon.FlushRequest) r2
            java.lang.Object r5 = r0.L$0
            io.ktor.websocket.RawWebSocketCommon$FlushRequest r5 = (io.ktor.websocket.RawWebSocketCommon.FlushRequest) r5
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
            io.ktor.websocket.RawWebSocketCommon$FlushRequest r2 = new io.ktor.websocket.RawWebSocketCommon$FlushRequest
            fa0 r9 = r8.getCoroutineContext()
            xp0 r7 = p000.xp0.f19105d
            da0 r9 = r9.get(r7)
            f12 r9 = (p000.f12) r9
            r2.<init>(r9)
            kw r9 = r8._outgoing     // Catch: java.lang.Throwable -> L4b p000.t00 -> L75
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
            f12 r8 = r8.writerJob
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
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon.flush(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.websocket.WebSocketSession, p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public List<WebSocketExtension<?>> getExtensions() {
        return mr0.f10746a;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public pl3 getIncoming() {
        return this._incoming;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return this.masking;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return this.maxFrameSize;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public nw3 getOutgoing() {
        return this._outgoing;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object send(Frame frame, Continuation<? super Unit> continuation) {
        return WebSocketSession.DefaultImpls.send(this, frame, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z) {
        this.masking = z;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j) {
        this.maxFrameSize = j;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void terminate() {
        getOutgoing().close(null);
        ((h12) this.socketJob).m4397O();
    }

    public /* synthetic */ RawWebSocketCommon(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, boolean z, fa0 fa0Var, int i, si0 si0Var) {
        this(byteReadChannel, byteWriteChannel, (i & 4) != 0 ? 2147483647L : j, (i & 8) != 0 ? false : z, fa0Var);
    }
}
