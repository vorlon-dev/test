package io.ktor.websocket;

import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.InterfaceC2437kw;
import p000.a73;
import p000.ba1;
import p000.c22;
import p000.d40;
import p000.e40;
import p000.f12;
import p000.f40;
import p000.fa0;
import p000.h10;
import p000.h12;
import p000.in0;
import p000.kh0;
import p000.la0;
import p000.lk0;
import p000.n32;
import p000.nw3;
import p000.pa4;
import p000.pd6;
import p000.pl3;
import p000.qa0;
import p000.sa0;
import p000.si0;
import p000.tx3;
import p000.u30;
import p000.vz1;
import p000.xp0;
import p000.y34;
import p000.yc2;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {
    private final List<WebSocketExtension<?>> _extensions;
    private final lk0 closeReason;
    private final d40 closeReasonRef;
    private volatile /* synthetic */ int closed;
    private final f40 context;
    private final fa0 coroutineContext;
    private final InterfaceC2437kw filtered;
    private final InterfaceC2437kw outgoingToBeProcessed;
    private long pingIntervalMillis;
    volatile /* synthetic */ Object pinger;
    private final WebSocketSession raw;
    private volatile /* synthetic */ int started;
    private long timeoutMillis;
    public static final Companion Companion = new Companion(null);
    private static final Frame.Pong EmptyPong = new Frame.Pong(new byte[0], NonDisposableHandle.INSTANCE);
    static final /* synthetic */ AtomicReferenceFieldUpdater pinger$FU = AtomicReferenceFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, Object.class, "pinger");
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "closed");
    private static final /* synthetic */ AtomicIntegerFieldUpdater started$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "started");

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.DefaultWebSocketSessionImpl", m6770f = "DefaultWebSocketSession.kt", m6771l = {352}, m6772m = "checkMaxFrameSize")
    public static final class C21051 extends z80 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C21051(Continuation<? super C21051> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.checkMaxFrameSize(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.DefaultWebSocketSessionImpl", m6770f = "DefaultWebSocketSession.kt", m6771l = {278, 282, 292}, m6772m = "outgoingProcessorLoop")
    public static final class C21061 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C21061(Continuation<? super C21061> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.outgoingProcessorLoop(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", m6770f = "DefaultWebSocketSession.kt", m6771l = {397, 199, 252, 205, 206, 208, 223, 238, 252, 252, 252, 252}, m6772m = "invokeSuspend")
    public static final class C21071 extends pa4 implements ba1 {
        final /* synthetic */ nw3 $ponger;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21071(nw3 nw3Var, Continuation<? super C21071> continuation) {
            super(2, continuation);
            this.$ponger = nw3Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21071 c21071 = DefaultWebSocketSessionImpl.this.new C21071(this.$ponger, continuation);
            c21071.L$0 = obj;
            return c21071;
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C21071) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0171  */
        /* JADX WARN: Code duplicated, block: B:44:0x0184 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0194 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01b4 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:51:0x01be A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01cc A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:56:0x01ec  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ee A[Catch: all -> 0x0048, PHI: r6 r9 r10
  0x01ee: PHI (r6v24 pl3) = (r6v8 pl3), (r6v26 pl3), (r6v26 pl3) binds: [B:30:0x0102, B:50:0x01bc, B:55:0x01ea] A[DONT_GENERATE, DONT_INLINE]
  0x01ee: PHI (r9v23 yl3) = (r9v7 yl3), (r9v24 yl3), (r9v24 yl3) binds: [B:30:0x0102, B:50:0x01bc, B:55:0x01ea] A[DONT_GENERATE, DONT_INLINE]
  0x01ee: PHI (r10v24 bm3) = (r10v7 bm3), (r10v25 bm3), (r10v25 bm3) binds: [B:30:0x0102, B:50:0x01bc, B:55:0x01ea] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0201  */
        /* JADX WARN: Code duplicated, block: B:64:0x0211  */
        /* JADX WARN: Code duplicated, block: B:70:0x0239  */
        /* JADX WARN: Code duplicated, block: B:79:0x0263 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:81:0x0267 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:83:0x0280  */
        /* JADX WARN: Code duplicated, block: B:84:0x0282 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:109:0x03b3, B:42:0x017c, B:44:0x0184, B:46:0x0194, B:47:0x01b0, B:49:0x01b4, B:51:0x01be, B:53:0x01cc, B:54:0x01d0, B:57:0x01ee, B:71:0x023a, B:73:0x023e, B:75:0x0244, B:78:0x025f, B:79:0x0263, B:81:0x0267, B:84:0x0282, B:85:0x0286, B:110:0x03b7, B:14:0x006c, B:22:0x00c1, B:25:0x00e6, B:30:0x0102, B:33:0x0127), top: B:159:0x000c }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0314 -> B:104:0x031c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x03ab -> B:109:0x03b3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0242 -> B:104:0x031c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 1280
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.C21071.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1", m6770f = "DefaultWebSocketSession.kt", m6771l = {262, 273, 273, 273, 266, 273, 273, 270, 273, 273}, m6772m = "invokeSuspend")
    public static final class C21081 extends pa4 implements ba1 {
        Object L$0;
        int label;

        public C21081(Continuation<? super C21081> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultWebSocketSessionImpl.this.new C21081(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C21081) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        
            if (r10 == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r11, null, r10, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b8, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r11, null, r10, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ec, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10, null, r7, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0128, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10, null, r7, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0141, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10, null, r7, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v16, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1] */
        /* JADX WARN: Type inference failed for: r10v18, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v2, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v21 */
        /* JADX WARN: Type inference failed for: r10v29, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v31, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v34 */
        /* JADX WARN: Type inference failed for: r10v35 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r7v1, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v2, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v4, types: [kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v5, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v8 */
        /* JADX WARN: Type inference failed for: r7v9 */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 354
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.C21081.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.DefaultWebSocketSessionImpl", m6770f = "DefaultWebSocketSession.kt", m6771l = {306}, m6772m = "sendCloseSequence")
    public static final class C21091 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21091(Continuation<? super C21091> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.sendCloseSequence(null, null, this);
        }
    }

    public DefaultWebSocketSessionImpl(WebSocketSession webSocketSession, long j, long j2) {
        webSocketSession.getClass();
        this.raw = webSocketSession;
        this.pinger = null;
        e40 e40VarM10176a = tx3.m10176a();
        this.closeReasonRef = e40VarM10176a;
        this.filtered = pd6.m8854a(8, null, 6);
        this.outgoingToBeProcessed = pd6.m8854a(UtilsKt.getOUTGOING_CHANNEL_CAPACITY(), null, 6);
        this.closed = 0;
        h12 h12Var = new h12((f12) webSocketSession.getCoroutineContext().get(xp0.f19105d));
        this.context = h12Var;
        this._extensions = new ArrayList();
        this.started = 0;
        this.coroutineContext = webSocketSession.getCoroutineContext().plus(h12Var).plus(new la0("ws-default"));
        this.pingIntervalMillis = j;
        this.timeoutMillis = j2;
        this.closeReason = e40VarM10176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkMaxFrameSize(y34 y34Var, Frame frame, Continuation<? super Unit> continuation) throws FrameTooBigException {
        C21051 c21051;
        int i;
        if (continuation instanceof C21051) {
            c21051 = (C21051) continuation;
            int i2 = c21051.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c21051.label = i2 - Integer.MIN_VALUE;
            } else {
                c21051 = new C21051(continuation);
            }
        } else {
            c21051 = new C21051(continuation);
        }
        Object obj = c21051.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = c21051.label;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            int length = frame.getData().length + (y34Var != null ? BytePacketBuilderKt.getSize(y34Var) : 0);
            if (length <= getMaxFrameSize()) {
                return Unit.INSTANCE;
            }
            if (y34Var != null) {
                y34Var.close();
            }
            CloseReason.Codes codes = CloseReason.Codes.TOO_BIG;
            StringBuilder sbM7639o = n32.m7639o(length, "Frame is too big: ", ". Max size is ");
            sbM7639o.append(getMaxFrameSize());
            CloseReason closeReason = new CloseReason(codes, sbM7639o.toString());
            c21051.I$0 = length;
            c21051.label = 1;
            if (WebSocketSessionKt.close(this, closeReason, c21051) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = length;
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = c21051.I$0;
            AbstractC2425a.m6890b(obj);
        }
        throw new FrameTooBigException(i);
    }

    public static /* synthetic */ Object goingAway$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "Server is going down";
        }
        return defaultWebSocketSessionImpl.goingAway(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00cc -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object outgoingProcessorLoop(kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.outgoingProcessorLoop(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Frame processIncomingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processIncomingFrame(frame);
        }
        return frame;
    }

    private final Frame processOutgoingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processOutgoingFrame(frame);
        }
        return frame;
    }

    private final f12 runIncomingProcessor(nw3 nw3Var) {
        return ym4.m11704s(this, DefaultWebSocketSessionKt.IncomingProcessorCoroutineName.plus(in0.f7321b), new C21071(nw3Var, null), 2);
    }

    private final void runOrCancelPinger() {
        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl;
        nw3 nw3VarPinger;
        long pingIntervalMillis = getPingIntervalMillis();
        if (this.closed == 0 && pingIntervalMillis > 0) {
            defaultWebSocketSessionImpl = this;
            nw3VarPinger = PingPongKt.pinger(defaultWebSocketSessionImpl, this.raw.getOutgoing(), pingIntervalMillis, getTimeoutMillis(), new DefaultWebSocketSessionImpl$runOrCancelPinger$newPinger$1(this, null));
        } else {
            defaultWebSocketSessionImpl = this;
            nw3VarPinger = null;
        }
        nw3 nw3Var = (nw3) pinger$FU.getAndSet(defaultWebSocketSessionImpl, nw3VarPinger);
        if (nw3Var != null) {
            nw3Var.close(null);
        }
        if (nw3VarPinger != null) {
            nw3VarPinger.mo12216trySendJP2dKIU(EmptyPong);
        }
        if (defaultWebSocketSessionImpl.closed == 0 || nw3VarPinger == null) {
            return;
        }
        defaultWebSocketSessionImpl.runOrCancelPinger();
    }

    private final f12 runOutgoingProcessor() {
        return ym4.m11703r(this, DefaultWebSocketSessionKt.OutgoingProcessorCoroutineName.plus(in0.f7321b), sa0.f15293d, new C21081(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sendCloseSequence(CloseReason closeReason, Throwable th, Continuation<? super Unit> continuation) {
        C21091 c21091;
        if (continuation instanceof C21091) {
            c21091 = (C21091) continuation;
            int i = c21091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c21091.label = i - Integer.MIN_VALUE;
            } else {
                c21091 = new C21091(continuation);
            }
        } else {
            c21091 = new C21091(continuation);
        }
        Object obj = c21091.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c21091.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                if (!tryClose()) {
                    return Unit.INSTANCE;
                }
                yc2 logger = DefaultWebSocketSessionKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.mo4279h("Sending Close Sequence for session " + this + " with reason " + closeReason + " and exception " + th);
                }
                ((h12) this.context).m4397O();
                if (closeReason == null) {
                    closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
                }
                runOrCancelPinger();
                if (closeReason.getCode() != CloseReason.Codes.CLOSED_ABNORMALLY.getCode()) {
                    nw3 outgoing = this.raw.getOutgoing();
                    Frame.Close close = new Frame.Close(closeReason);
                    c21091.L$0 = th;
                    c21091.L$1 = closeReason;
                    c21091.label = 1;
                    if (outgoing.send(close, c21091) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeReason = (CloseReason) c21091.L$1;
                th = (Throwable) c21091.L$0;
                AbstractC2425a.m6890b(obj);
            }
            ((e40) this.closeReasonRef).m1801z(closeReason);
            if (th != null) {
                this.outgoingToBeProcessed.close(th);
                this.filtered.close(th);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            ((e40) this.closeReasonRef).m1801z(closeReason);
            if (th != null) {
                this.outgoingToBeProcessed.close(th);
                this.filtered.close(th);
            }
            throw th2;
        }
    }

    public static /* synthetic */ Object sendCloseSequence$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, CloseReason closeReason, Throwable th, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        return defaultWebSocketSessionImpl.sendCloseSequence(closeReason, th, continuation);
    }

    private final boolean tryClose() {
        return closed$FU.compareAndSet(this, 0, 1);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object flush(Continuation<? super Unit> continuation) {
        Object objFlush = this.raw.flush(continuation);
        return objFlush == vz1.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public lk0 getCloseReason() {
        return this.closeReason;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession, p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public List<WebSocketExtension<?>> getExtensions() {
        return this._extensions;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public pl3 getIncoming() {
        return this.filtered;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return this.raw.getMasking();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return this.raw.getMaxFrameSize();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public nw3 getOutgoing() {
        return this.outgoingToBeProcessed;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    public final Object goingAway(String str, Continuation<? super Unit> continuation) {
        Object objSendCloseSequence$default = sendCloseSequence$default(this, new CloseReason(CloseReason.Codes.GOING_AWAY, str), null, continuation, 2, null);
        return objSendCloseSequence$default == vz1.getCOROUTINE_SUSPENDED() ? objSendCloseSequence$default : Unit.INSTANCE;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object send(Frame frame, Continuation<? super Unit> continuation) {
        return DefaultWebSocketSession.DefaultImpls.send(this, frame, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z) {
        this.raw.setMasking(z);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j) {
        this.raw.setMaxFrameSize(j);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setPingIntervalMillis(long j) {
        this.pingIntervalMillis = j;
        runOrCancelPinger();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setTimeoutMillis(long j) {
        this.timeoutMillis = j;
        runOrCancelPinger();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void start(List<? extends WebSocketExtension<?>> list) {
        List<? extends WebSocketExtension<?>> list2;
        list.getClass();
        if (!started$FU.compareAndSet(this, 0, 1)) {
            a73.m204o(this, " is already started.", "WebSocket session ");
            return;
        }
        yc2 logger = DefaultWebSocketSessionKt.getLOGGER();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            StringBuilder sb = new StringBuilder("Starting default WebSocketSession(");
            sb.append(this);
            sb.append(") with negotiated extensions: ");
            list2 = list;
            sb.append(h10.m4367I0(list2, null, null, null, null, 63));
            logger.mo4279h(sb.toString());
        } else {
            list2 = list;
        }
        this._extensions.addAll(list2);
        runOrCancelPinger();
        runIncomingProcessor(PingPongKt.ponger(this, getOutgoing()));
        runOutgoingProcessor();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void terminate() {
        ((c22) this.context).cancel(null);
        u30.m10284j(this.raw, null);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
