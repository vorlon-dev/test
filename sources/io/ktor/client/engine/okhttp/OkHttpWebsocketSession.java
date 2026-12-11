package io.ktor.client.engine.okhttp;

import io.ktor.client.plugins.websocket.WebSocketException;
import io.ktor.http.HttpStatusCode;
import io.ktor.websocket.CloseReason;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketExtension;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import p000.C0522cg;
import p000.C1545hu;
import p000.C2542my;
import p000.C2823t6;
import p000.InterfaceC2437kw;
import p000.ba1;
import p000.d40;
import p000.e40;
import p000.f12;
import p000.fa0;
import p000.g36;
import p000.jr0;
import p000.lk0;
import p000.mr0;
import p000.nw3;
import p000.pd6;
import p000.pl3;
import p000.sa0;
import p000.tx3;
import p000.u30;
import p000.vx5;
import p000.xp0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OkHttpWebsocketSession extends WebSocketListener implements DefaultWebSocketSession {
    private final d40 _closeReason;
    private final InterfaceC2437kw _incoming;
    private final fa0 coroutineContext;
    private final OkHttpClient engine;
    private final d40 originResponse;
    private final nw3 outgoing;
    private final d40 self;
    private final WebSocket.Factory webSocketFactory;

    public OkHttpWebsocketSession(OkHttpClient okHttpClient, WebSocket.Factory factory, Request request, fa0 fa0Var) {
        okHttpClient.getClass();
        factory.getClass();
        request.getClass();
        fa0Var.getClass();
        this.engine = okHttpClient;
        this.webSocketFactory = factory;
        this.coroutineContext = fa0Var;
        this.self = tx3.m10176a();
        this.originResponse = tx3.m10176a();
        this._incoming = pd6.m8854a(0, null, 7);
        this._closeReason = tx3.m10176a();
        ba1 okHttpWebsocketSession$outgoing$1 = new OkHttpWebsocketSession$outgoing$1(this, request, null);
        fa0 fa0VarM10770i = vx5.m10770i(this, jr0.f8629a);
        C2823t6 c2823t6 = new C2823t6(fa0VarM10770i, pd6.m8854a(0, null, 6), false, true);
        c2823t6.m1799w((f12) fa0VarM10770i.get(xp0.f19105d));
        c2823t6.m10544Q(sa0.f15290a, c2823t6, okHttpWebsocketSession$outgoing$1);
        this.outgoing = c2823t6;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object flush(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public lk0 getCloseReason() {
        return this._closeReason;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession, p000.qa0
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
        return true;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return Long.MAX_VALUE;
    }

    public final d40 getOriginResponse$ktor_client_okhttp() {
        return this.originResponse;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public nw3 getOutgoing() {
        return this.outgoing;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getPingIntervalMillis() {
        this.engine.getClass();
        return 0L;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getTimeoutMillis() {
        return this.engine.f12078y;
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int i, String str) {
        Object objValueOf;
        webSocket.getClass();
        str.getClass();
        short s = (short) i;
        ((e40) this._closeReason).m1801z(new CloseReason(s, str));
        this._incoming.close(null);
        nw3 outgoing = getOutgoing();
        StringBuilder sb = new StringBuilder("WebSocket session closed with code ");
        CloseReason.Codes codesByCode = CloseReason.Codes.Companion.byCode(s);
        if (codesByCode == null || (objValueOf = codesByCode.toString()) == null) {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        sb.append('.');
        outgoing.close(new CancellationException(sb.toString()));
    }

    @Override // okhttp3.WebSocketListener
    public void onClosing(WebSocket webSocket, int i, String str) {
        webSocket.getClass();
        str.getClass();
        short s = (short) i;
        ((e40) this._closeReason).m1801z(new CloseReason(s, str));
        try {
            u30.m10261V(getOutgoing(), new Frame.Close(new CloseReason(s, str)));
        } catch (Throwable unused) {
        }
        this._incoming.close(null);
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        webSocket.getClass();
        th.getClass();
        Integer numValueOf = response != null ? Integer.valueOf(response.f12152d) : null;
        int value = HttpStatusCode.Companion.getUnauthorized().getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            ((e40) this.originResponse).m1801z(response);
            this._incoming.close(null);
            getOutgoing().close(null);
        } else {
            ((e40) this.originResponse).m3297O(th);
            ((e40) this._closeReason).m3297O(th);
            this._incoming.close(th);
            getOutgoing().close(th);
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String str) {
        webSocket.getClass();
        str.getClass();
        InterfaceC2437kw interfaceC2437kw = this._incoming;
        byte[] bytes = str.getBytes(C2542my.f10865b);
        bytes.getClass();
        u30.m10261V(interfaceC2437kw, new Frame.Text(true, bytes));
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        webSocket.getClass();
        response.getClass();
        ((e40) this.originResponse).m1801z(response);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object send(Frame frame, Continuation<? super Unit> continuation) {
        return DefaultWebSocketSession.DefaultImpls.send(this, frame, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z) {
        throw new WebSocketException("Masking switch is not supported in OkHttp engine.");
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j) {
        throw new WebSocketException("Max frame size switch is not supported in OkHttp engine.");
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setPingIntervalMillis(long j) {
        throw new WebSocketException("OkHttp doesn't support dynamic ping interval. You could switch it in the engine configuration.");
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setTimeoutMillis(long j) {
        throw new WebSocketException("Websocket timeout should be configured in OkHttp engine.");
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void start(List<? extends WebSocketExtension<?>> list) {
        list.getClass();
        if (list.isEmpty()) {
            return;
        }
        C0522cg.m1952l("Extensions are not supported.");
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void terminate() {
        g36.m4017c(getCoroutineContext());
    }

    public final void start() {
        ((e40) this.self).m1801z(this);
    }

    public static /* synthetic */ void getOutgoing$annotations() {
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, C1545hu c1545hu) {
        webSocket.getClass();
        c1545hu.getClass();
        u30.m10261V(this._incoming, new Frame.Binary(true, c1545hu.mo3224r()));
    }
}
