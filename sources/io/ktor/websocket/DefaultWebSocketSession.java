package io.ktor.websocket;

import io.ktor.utils.p007io.InternalAPI;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.a34;
import p000.fa0;
import p000.lk0;
import p000.mr0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface DefaultWebSocketSession extends WebSocketSession {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static Object send(DefaultWebSocketSession defaultWebSocketSession, Frame frame, Continuation<? super Unit> continuation) {
            Object objSend = WebSocketSession.DefaultImpls.send(defaultWebSocketSession, frame, continuation);
            return objSend == vz1.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void start$default(DefaultWebSocketSession defaultWebSocketSession, List list, int i, Object obj) {
            if (obj != null) {
                a34.m138k("Super calls with default arguments not supported in this target, function: start");
                return;
            }
            if ((i & 1) != 0) {
                list = mr0.f10746a;
            }
            defaultWebSocketSession.start(list);
        }
    }

    lk0 getCloseReason();

    @Override // io.ktor.websocket.WebSocketSession, p000.qa0
    /* synthetic */ fa0 getCoroutineContext();

    long getPingIntervalMillis();

    long getTimeoutMillis();

    void setPingIntervalMillis(long j);

    void setTimeoutMillis(long j);

    @InternalAPI
    void start(List<? extends WebSocketExtension<?>> list);
}
