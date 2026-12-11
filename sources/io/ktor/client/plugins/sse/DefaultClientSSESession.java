package io.ktor.client.plugins.sse;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.sse.ServerSentEvent;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteReadChannelKt;
import io.ktor.utils.p007io.ClosedByteChannelException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2771s;
import p000.ap0;
import p000.ba1;
import p000.d31;
import p000.fa0;
import p000.g36;
import p000.hg0;
import p000.kh0;
import p000.la0;
import p000.o74;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.x21;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultClientSSESession implements SSESession {
    private x21 _incoming;
    private final HttpClient clientForReconnection;
    private final fa0 coroutineContext;
    private final HttpRequestBuilder initialRequest;
    private ByteReadChannel input;
    private String lastEventId;
    private final int maxReconnectionAttempts;
    private boolean needToReconnect;
    private long reconnectionTimeMillis;
    private final boolean showCommentEvents;
    private final boolean showRetryEvents;

    /* JADX INFO: renamed from: io.ktor.client.plugins.sse.DefaultClientSSESession$doReconnection$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.sse.DefaultClientSSESession$doReconnection$2", m6770f = "DefaultClientSSESession.kt", m6771l = {95, 102}, m6772m = "invokeSuspend")
    public static final class C18842 extends pa4 implements ba1 {
        Object L$0;
        Object L$1;
        int label;

        public C18842(Continuation<? super C18842> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultClientSSESession.this.new C18842(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C18842) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0071 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0017, B:28:0x00b9, B:30:0x00c9, B:31:0x00e1, B:33:0x00f4, B:34:0x00fa, B:19:0x0043, B:22:0x005f, B:24:0x0071, B:25:0x00a6, B:14:0x002a), top: B:48:0x0009 }] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00b6, code lost:
        
            if (r10 == r0) goto L27;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:24:0x0071, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b6 -> B:28:0x00b9). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 356
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession.C18842.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.sse.DefaultClientSSESession$parseEvent$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.sse.DefaultClientSSESession", m6770f = "DefaultClientSSESession.kt", m6771l = {161, 163, 212}, m6772m = "parseEvent")
    public static final class C18851 extends z80 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C18851(Continuation<? super C18851> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultClientSSESession.this.parseEvent(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.sse.DefaultClientSSESession$tryParseEvent$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.client.plugins.sse.DefaultClientSSESession", m6770f = "DefaultClientSSESession.kt", m6771l = {145}, m6772m = "tryParseEvent")
    public static final class C18861 extends z80 {
        int label;
        /* synthetic */ Object result;

        public C18861(Continuation<? super C18861> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultClientSSESession.this.tryParseEvent(null, this);
        }
    }

    public DefaultClientSSESession(SSEClientContent sSEClientContent, ByteReadChannel byteReadChannel, fa0 fa0Var) {
        sSEClientContent.getClass();
        byteReadChannel.getClass();
        fa0Var.getClass();
        this.input = byteReadChannel;
        this.coroutineContext = fa0Var;
        this.reconnectionTimeMillis = ap0.m1201d(sSEClientContent.m12209getReconnectionTimeUwyO8pc());
        this.showCommentEvents = sSEClientContent.getShowCommentEvents();
        this.showRetryEvents = sSEClientContent.getShowRetryEvents();
        int maxReconnectionAttempts = sSEClientContent.getMaxReconnectionAttempts();
        this.maxReconnectionAttempts = maxReconnectionAttempts;
        int i = 0;
        int i2 = 1;
        this.needToReconnect = maxReconnectionAttempts > 0;
        HttpRequestBuilder initialRequest = sSEClientContent.getInitialRequest();
        this.initialRequest = initialRequest;
        this.clientForReconnection = (HttpClient) initialRequest.getAttributes().get(SSEKt.getSSEClientForReconnectionAttr());
        this._incoming = new d31(new d31(new hg0(new DefaultClientSSESession$_incoming$1(this, null), 2), new DefaultClientSSESession$_incoming$2(this, null), i2), new DefaultClientSSESession$_incoming$3(this, null), i);
        g36.m4022h(getCoroutineContext()).invokeOnCompletion(new C2771s(this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(DefaultClientSSESession defaultClientSSESession, Throwable th) {
        defaultClientSSESession.close();
        return Unit.INSTANCE;
    }

    private final void appendComment(StringBuilder sb, String str) {
        sb.append(o74.m7995p1(o74.m7995p1(str, ServerSentEventKt.COLON), ServerSentEventKt.SPACE));
        sb.append(ServerSentEventKt.END_OF_LINE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close() {
        g36.m4017c(getCoroutineContext());
        ByteReadChannelKt.cancel(this.input);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object doReconnection(Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(getCoroutineContext(), new C18842(null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpRequestBuilder getRequestForReconnection() {
        HttpRequestBuilder httpRequestBuilderTakeFrom = new HttpRequestBuilder().takeFrom(this.initialRequest);
        httpRequestBuilderTakeFrom.getAttributes().remove(BuildersKt.getSseRequestAttr());
        httpRequestBuilderTakeFrom.getAttributes().put(SSEKt.getSSEReconnectionRequestAttr(), Boolean.TRUE);
        String str = this.lastEventId;
        if (str != null) {
            httpRequestBuilderTakeFrom.getHeaders().append("Last-Event-ID", str);
        }
        return httpRequestBuilderTakeFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCommentsEvent(ServerSentEvent serverSentEvent) {
        return serverSentEvent.getData() == null && serverSentEvent.getEvent() == null && serverSentEvent.getId() == null && serverSentEvent.getRetry() == null && serverSentEvent.getComments() != null;
    }

    private final boolean isEmpty(ServerSentEvent serverSentEvent) {
        return serverSentEvent.getData() == null && serverSentEvent.getId() == null && serverSentEvent.getEvent() == null && serverSentEvent.getRetry() == null && serverSentEvent.getComments() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRetryEvent(ServerSentEvent serverSentEvent) {
        return serverSentEvent.getData() == null && serverSentEvent.getEvent() == null && serverSentEvent.getId() == null && serverSentEvent.getComments() == null && serverSentEvent.getRetry() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0104  */
    /* JADX WARN: Code duplicated, block: B:38:0x010a  */
    /* JADX WARN: Code duplicated, block: B:39:0x010f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:43:0x0125  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x013b  */
    /* JADX WARN: Code duplicated, block: B:49:0x013f  */
    /* JADX WARN: Code duplicated, block: B:51:0x014a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0151  */
    /* JADX WARN: Code duplicated, block: B:54:0x0169  */
    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0173  */
    /* JADX WARN: Code duplicated, block: B:61:0x0179  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f0 -> B:30:0x00f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01e9 -> B:85:0x01ef). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object parseEvent(io.ktor.utils.p007io.ByteReadChannel r20, kotlin.coroutines.Continuation<? super io.ktor.sse.ServerSentEvent> r21) {
        /*
            Method dump skipped, instruction units count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.DefaultClientSSESession.parseEvent(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String toText(StringBuilder sb) {
        return o74.m7996q1(sb.toString(), ServerSentEventKt.END_OF_LINE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object tryParseEvent(ByteReadChannel byteReadChannel, Continuation<? super ServerSentEvent> continuation) {
        C18861 c18861;
        if (continuation instanceof C18861) {
            c18861 = (C18861) continuation;
            int i = c18861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c18861.label = i - Integer.MIN_VALUE;
            } else {
                c18861 = new C18861(continuation);
            }
        } else {
            c18861 = new C18861(continuation);
        }
        Object event = c18861.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c18861.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(event);
                c18861.label = 1;
                event = parseEvent(byteReadChannel, c18861);
                if (event == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(event);
            }
            return (ServerSentEvent) event;
        } catch (ClosedByteChannelException unused) {
            return null;
        }
    }

    @Override // io.ktor.client.plugins.sse.SSESession, p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    public x21 getIncoming() {
        return this._incoming;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultClientSSESession(SSEClientContent sSEClientContent, ByteReadChannel byteReadChannel) {
        this(sSEClientContent, byteReadChannel, sSEClientContent.getCallContext().plus(g36.m4015a()).plus(new la0("DefaultClientSSESession")));
        sSEClientContent.getClass();
        byteReadChannel.getClass();
    }
}
