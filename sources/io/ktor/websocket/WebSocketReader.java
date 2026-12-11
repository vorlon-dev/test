package io.ktor.websocket;

import io.ktor.util.NIOKt;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.InterfaceC2437kw;
import p000.f12;
import p000.fa0;
import p000.gs0;
import p000.kh0;
import p000.la0;
import p000.pd6;
import p000.pl3;
import p000.qa0;
import p000.sa0;
import p000.si0;
import p000.vz1;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketReader implements qa0 {
    private final ByteReadChannel byteChannel;
    private final SimpleFrameCollector collector;
    private final fa0 coroutineContext;
    private final FrameParser frameParser;
    private long maxFrameSize;
    private final InterfaceC2437kw queue;
    private final f12 readerJob;
    private State state;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum State {
        HEADER,
        BODY,
        CLOSED;

        private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());

        public static gs0 getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.WebSocketReader$handleFrameIfProduced$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.WebSocketReader", m6770f = "WebSocketReader.kt", m6771l = {120}, m6772m = "handleFrameIfProduced")
    public static final class C21161 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C21161(Continuation<? super C21161> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketReader.this.handleFrameIfProduced(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.WebSocketReader$parseLoop$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.WebSocketReader", m6770f = "WebSocketReader.kt", m6771l = {97, 105}, m6772m = "parseLoop")
    public static final class C21171 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C21171(Continuation<? super C21171> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketReader.this.parseLoop(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.WebSocketReader$readLoop$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.websocket.WebSocketReader", m6770f = "WebSocketReader.kt", m6771l = {73, 79}, m6772m = "readLoop")
    public static final class C21181 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C21181(Continuation<? super C21181> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketReader.this.readLoop(null, this);
        }
    }

    public WebSocketReader(ByteReadChannel byteReadChannel, fa0 fa0Var, long j, ObjectPool<ByteBuffer> objectPool) {
        byteReadChannel.getClass();
        fa0Var.getClass();
        objectPool.getClass();
        this.byteChannel = byteReadChannel;
        this.coroutineContext = fa0Var;
        this.maxFrameSize = j;
        this.state = State.HEADER;
        this.frameParser = new FrameParser();
        this.collector = new SimpleFrameCollector();
        this.queue = pd6.m8854a(8, null, 6);
        this.readerJob = ym4.m11703r(this, new la0("ws-reader"), sa0.f15292c, new WebSocketReader$readerJob$1(objectPool, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handleFrameIfProduced(Continuation<? super Unit> continuation) {
        C21161 c21161;
        if (continuation instanceof C21161) {
            c21161 = (C21161) continuation;
            int i = c21161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c21161.label = i - Integer.MIN_VALUE;
            } else {
                c21161 = new C21161(continuation);
            }
        } else {
            c21161 = new C21161(continuation);
        }
        Object obj = c21161.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c21161.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (!this.collector.getHasRemaining()) {
                this.state = this.frameParser.getFrameType() == FrameType.CLOSE ? State.CLOSED : State.HEADER;
                FrameParser frameParser = this.frameParser;
                Frame frameByType = Frame.Companion.byType(frameParser.getFin(), frameParser.getFrameType(), NIOKt.moveToByteArray(this.collector.take(frameParser.getMaskKey())), frameParser.getRsv1(), frameParser.getRsv2(), frameParser.getRsv3());
                InterfaceC2437kw interfaceC2437kw = this.queue;
                c21161.label = 1;
                if (interfaceC2437kw.send(frameByType, c21161) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        this.frameParser.bodyComplete();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object parseLoop(ByteBuffer byteBuffer, Continuation<? super Unit> continuation) throws FrameTooBigException {
        C21171 c21171;
        if (continuation instanceof C21171) {
            c21171 = (C21171) continuation;
            int i = c21171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c21171.label = i - Integer.MIN_VALUE;
            } else {
                c21171 = new C21171(continuation);
            }
        } else {
            c21171 = new C21171(continuation);
        }
        Object obj = c21171.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c21171.label;
        if (i2 != 0) {
            if (i2 != 1 && i2 != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteBuffer = (ByteBuffer) c21171.L$0;
        }
        AbstractC2425a.m6890b(obj);
        while (byteBuffer.hasRemaining()) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[this.state.ordinal()];
            if (i3 == 1) {
                this.frameParser.frame(byteBuffer);
                if (!this.frameParser.getBodyReady()) {
                    return Unit.INSTANCE;
                }
                this.state = State.BODY;
                if (this.frameParser.getLength() > 2147483647L || this.frameParser.getLength() > this.maxFrameSize) {
                    throw new FrameTooBigException(this.frameParser.getLength());
                }
                this.collector.start((int) this.frameParser.getLength(), byteBuffer);
                c21171.L$0 = byteBuffer;
                c21171.label = 1;
                if (handleFrameIfProduced(c21171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 2) {
                    if (i3 == 3) {
                        return Unit.INSTANCE;
                    }
                    C0522cg.m1945e();
                    return null;
                }
                this.collector.handle(byteBuffer);
                c21171.L$0 = byteBuffer;
                c21171.label = 2;
                if (handleFrameIfProduced(c21171) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[PHI: r6 r7
  0x0058: PHI (r6v1 java.nio.ByteBuffer) = (r6v3 java.nio.ByteBuffer), (r6v6 java.nio.ByteBuffer) binds: [B:20:0x0055, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0058: PHI (r7v2 java.lang.Object) = (r7v8 java.lang.Object), (r7v1 java.lang.Object) binds: [B:20:0x0055, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (parseLoop(r6, r0) == r1) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0071 -> B:28:0x0074). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readLoop(java.nio.ByteBuffer r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.websocket.WebSocketReader.C21181
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.websocket.WebSocketReader$readLoop$1 r0 = (io.ktor.websocket.WebSocketReader.C21181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketReader$readLoop$1 r0 = new io.ktor.websocket.WebSocketReader$readLoop$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            kotlin.AbstractC2425a.m6890b(r7)
            goto L74
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            r5 = 0
            return r5
        L37:
            java.lang.Object r6 = r0.L$0
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            kotlin.AbstractC2425a.m6890b(r7)
            goto L58
        L3f:
            kotlin.AbstractC2425a.m6890b(r7)
            r6.clear()
        L45:
            io.ktor.websocket.WebSocketReader$State r7 = r5.state
            io.ktor.websocket.WebSocketReader$State r2 = io.ktor.websocket.WebSocketReader.State.CLOSED
            if (r7 == r2) goto L78
            io.ktor.utils.io.ByteReadChannel r7 = r5.byteChannel
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = io.ktor.utils.p007io.ByteReadChannelOperations_jvmKt.readAvailable(r7, r6, r0)
            if (r7 != r1) goto L58
            goto L73
        L58:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r2 = -1
            if (r7 != r2) goto L66
            io.ktor.websocket.WebSocketReader$State r6 = io.ktor.websocket.WebSocketReader.State.CLOSED
            r5.state = r6
            goto L78
        L66:
            r6.flip()
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r5.parseLoop(r6, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            r6.compact()
            goto L45
        L78:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketReader.readLoop(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public final pl3 getIncoming() {
        return this.queue;
    }

    public final long getMaxFrameSize() {
        return this.maxFrameSize;
    }

    public final void setMaxFrameSize(long j) {
        this.maxFrameSize = j;
    }

    public /* synthetic */ WebSocketReader(ByteReadChannel byteReadChannel, fa0 fa0Var, long j, ObjectPool objectPool, int i, si0 si0Var) {
        this(byteReadChannel, fa0Var, j, (i & 8) != 0 ? ByteBufferPoolKt.getKtorDefaultPool() : objectPool);
    }
}
