package io.ktor.client.plugins.websocket;

import io.ktor.client.call.HttpClientCall;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketSession;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.fa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface ClientWebSocketSession extends WebSocketSession {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static Object send(ClientWebSocketSession clientWebSocketSession, Frame frame, Continuation<? super Unit> continuation) {
            Object objSend = WebSocketSession.DefaultImpls.send(clientWebSocketSession, frame, continuation);
            return objSend == vz1.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
        }
    }

    HttpClientCall getCall();

    @Override // io.ktor.websocket.WebSocketSession, p000.qa0
    /* synthetic */ fa0 getCoroutineContext();
}
