package io.ktor.websocket;

import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import p000.C0522cg;
import p000.ap0;
import p000.dp0;
import p000.la0;
import p000.q65;
import p000.yc2;
import p000.zo0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultWebSocketSessionKt {
    public static final long PINGER_DISABLED = 0;
    private static final yc2 LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.websocket.WebSocket");
    private static final la0 IncomingProcessorCoroutineName = new la0("ws-incoming-processor");
    private static final la0 OutgoingProcessorCoroutineName = new la0("ws-outgoing-processor");
    private static final CloseReason NORMAL_CLOSE = new CloseReason(CloseReason.Codes.NORMAL, "OK");

    public static final DefaultWebSocketSession DefaultWebSocketSession(WebSocketSession webSocketSession, long j, long j2) {
        webSocketSession.getClass();
        if (!(webSocketSession instanceof DefaultWebSocketSession)) {
            return new DefaultWebSocketSessionImpl(webSocketSession, j, j2);
        }
        C0522cg.m1952l("Cannot wrap other DefaultWebSocketSession");
        return null;
    }

    public static /* synthetic */ DefaultWebSocketSession DefaultWebSocketSession$default(WebSocketSession webSocketSession, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            j2 = 15000;
        }
        return DefaultWebSocketSession(webSocketSession, j, j2);
    }

    public static final yc2 getLOGGER() {
        return LOGGER;
    }

    public static final ap0 getPingInterval(DefaultWebSocketSession defaultWebSocketSession) {
        defaultWebSocketSession.getClass();
        Long lValueOf = Long.valueOf(defaultWebSocketSession.getPingIntervalMillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        zo0 zo0Var = ap0.Companion;
        return new ap0(q65.m9062B(lValueOf.longValue(), dp0.MILLISECONDS));
    }

    public static final long getTimeout(DefaultWebSocketSession defaultWebSocketSession) {
        defaultWebSocketSession.getClass();
        zo0 zo0Var = ap0.Companion;
        return q65.m9062B(defaultWebSocketSession.getTimeoutMillis(), dp0.MILLISECONDS);
    }

    /* JADX INFO: renamed from: setPingInterval-6Au4x4Y, reason: not valid java name */
    public static final void m12270setPingInterval6Au4x4Y(DefaultWebSocketSession defaultWebSocketSession, ap0 ap0Var) {
        defaultWebSocketSession.getClass();
        defaultWebSocketSession.setPingIntervalMillis(ap0Var != null ? ap0.m1201d(ap0Var.f1043a) : 0L);
    }

    /* JADX INFO: renamed from: setTimeout-HG0u8IE, reason: not valid java name */
    public static final void m12271setTimeoutHG0u8IE(DefaultWebSocketSession defaultWebSocketSession, long j) {
        defaultWebSocketSession.getClass();
        defaultWebSocketSession.setTimeoutMillis(ap0.m1201d(j));
    }
}
