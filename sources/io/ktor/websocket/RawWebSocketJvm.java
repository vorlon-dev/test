package io.ktor.websocket;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.InterfaceC2437kw;
import p000.ba1;
import p000.el3;
import p000.f12;
import p000.f40;
import p000.fa0;
import p000.fm3;
import p000.h12;
import p000.kh0;
import p000.la0;
import p000.mr0;
import p000.nw3;
import p000.pa4;
import p000.pd6;
import p000.pl3;
import p000.q42;
import p000.qa0;
import p000.si0;
import p000.vz1;
import p000.xp0;
import p000.ym4;
import p000.z13;
import p000.zq2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RawWebSocketJvm implements WebSocketSession {
    static final /* synthetic */ q42[] $$delegatedProperties;
    private final fa0 coroutineContext;
    private final InterfaceC2437kw filtered;
    private final el3 masking$delegate;
    private final el3 maxFrameSize$delegate;
    private final WebSocketReader reader;
    private final f40 socketJob;
    private final WebSocketWriter writer;

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketJvm$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.RawWebSocketJvm$1", m6770f = "RawWebSocketJvm.kt", m6771l = {70, TsExtractor.TS_SYNC_BYTE}, m6772m = "invokeSuspend")
    public static final class C21151 extends pa4 implements ba1 {
        Object L$0;
        int label;

        public C21151(Continuation<? super C21151> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RawWebSocketJvm.this.new C21151(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C21151) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x004c  */
        /* JADX WARN: Code duplicated, block: B:27:0x004d  */
        /* JADX WARN: Code duplicated, block: B:30:0x0058 A[Catch: all -> 0x0018, CancellationException -> 0x001a, ProtocolViolationException -> 0x001d, FrameTooBigException -> 0x0020, Merged into TryCatch #1 {all -> 0x0083, all -> 0x0018, CancellationException -> 0x001a, FrameTooBigException -> 0x0020, ProtocolViolationException -> 0x001d, blocks: (B:34:0x0079, B:37:0x0085, B:38:0x0093, B:39:0x00b6, B:7:0x0013, B:24:0x0042, B:28:0x0050, B:30:0x0058, B:20:0x002d, B:23:0x0034), top: B:45:0x0009 }, TRY_LEAVE] */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
        
            if (r5.send(r8, r7) == r0) goto L32;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x006c -> B:8:0x0016). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 230
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketJvm.C21151.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        zq2 zq2Var = new zq2(RawWebSocketJvm.class, "maxFrameSize", "getMaxFrameSize()J");
        fm3.f5138a.getClass();
        $$delegatedProperties = new q42[]{zq2Var, new zq2(RawWebSocketJvm.class, "masking", "getMasking()Z")};
    }

    public RawWebSocketJvm(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, boolean z, fa0 fa0Var, ObjectPool<ByteBuffer> objectPool) {
        byteReadChannel.getClass();
        byteWriteChannel.getClass();
        fa0Var.getClass();
        objectPool.getClass();
        h12 h12Var = new h12((f12) fa0Var.get(xp0.f19105d));
        this.socketJob = h12Var;
        this.filtered = pd6.m8854a(0, null, 6);
        this.coroutineContext = fa0Var.plus(h12Var).plus(new la0("raw-ws"));
        final Long lValueOf = Long.valueOf(j);
        this.maxFrameSize$delegate = new z13(lValueOf) { // from class: io.ktor.websocket.RawWebSocketJvm$special$$inlined$observable$1
            @Override // p000.z13
            public void afterChange(q42 q42Var, Long l, Long l2) {
                q42Var.getClass();
                long jLongValue = l2.longValue();
                l.longValue();
                this.getReader$ktor_websockets().setMaxFrameSize(jLongValue);
            }
        };
        final Boolean boolValueOf = Boolean.valueOf(z);
        this.masking$delegate = new z13(boolValueOf) { // from class: io.ktor.websocket.RawWebSocketJvm$special$$inlined$observable$2
            @Override // p000.z13
            public void afterChange(q42 q42Var, Boolean bool, Boolean bool2) {
                q42Var.getClass();
                boolean zBooleanValue = bool2.booleanValue();
                bool.getClass();
                this.getWriter$ktor_websockets().setMasking(zBooleanValue);
            }
        };
        this.writer = new WebSocketWriter(byteWriteChannel, getCoroutineContext(), z, objectPool);
        this.reader = new WebSocketReader(byteReadChannel, getCoroutineContext(), j, objectPool);
        ym4.m11704s(this, null, new C21151(null), 3);
        h12Var.m4397O();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object flush(Continuation<? super Unit> continuation) {
        Object objFlush = this.writer.flush(continuation);
        return objFlush == vz1.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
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
        return this.filtered;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return ((Boolean) this.masking$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return ((Number) this.maxFrameSize$delegate.getValue(this, $$delegatedProperties[0])).longValue();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public nw3 getOutgoing() {
        return this.writer.getOutgoing();
    }

    public final WebSocketReader getReader$ktor_websockets() {
        return this.reader;
    }

    public final WebSocketWriter getWriter$ktor_websockets() {
        return this.writer;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object send(Frame frame, Continuation<? super Unit> continuation) {
        return WebSocketSession.DefaultImpls.send(this, frame, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z) {
        this.masking$delegate.setValue(this, $$delegatedProperties[1], Boolean.valueOf(z));
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j) {
        this.maxFrameSize$delegate.setValue(this, $$delegatedProperties[0], Long.valueOf(j));
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void terminate() {
        getOutgoing().close(null);
        ((h12) this.socketJob).m4397O();
    }

    public /* synthetic */ RawWebSocketJvm(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, boolean z, fa0 fa0Var, ObjectPool objectPool, int i, si0 si0Var) {
        this(byteReadChannel, byteWriteChannel, (i & 4) != 0 ? 2147483647L : j, (i & 8) != 0 ? false : z, fa0Var, (i & 32) != 0 ? ByteBufferPoolKt.getKtorDefaultPool() : objectPool);
    }
}
