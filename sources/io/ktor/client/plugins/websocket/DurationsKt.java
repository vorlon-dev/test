package io.ktor.client.plugins.websocket;

import io.ktor.websocket.WebSocketExtensionsConfig;
import p000.ap0;
import p000.dp0;
import p000.q65;
import p000.zo0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DurationsKt {
    /* JADX INFO: renamed from: WebSockets-dnQKTGw, reason: not valid java name */
    public static final WebSockets m12212WebSocketsdnQKTGw(ap0 ap0Var, long j) {
        return new WebSockets(ap0Var != null ? ap0.m1201d(ap0Var.f1043a) : 0L, j, new WebSocketExtensionsConfig(), null, 8, null);
    }

    /* JADX INFO: renamed from: WebSockets-dnQKTGw$default, reason: not valid java name */
    public static /* synthetic */ WebSockets m12213WebSocketsdnQKTGw$default(ap0 ap0Var, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2147483647L;
        }
        return m12212WebSocketsdnQKTGw(ap0Var, j);
    }

    public static final ap0 getPingInterval(WebSockets webSockets) {
        webSockets.getClass();
        Long lValueOf = Long.valueOf(webSockets.getPingIntervalMillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        zo0 zo0Var = ap0.Companion;
        return new ap0(q65.m9062B(lValueOf.longValue(), dp0.MILLISECONDS));
    }

    /* JADX INFO: renamed from: setPingInterval-6Au4x4Y, reason: not valid java name */
    public static final void m12214setPingInterval6Au4x4Y(WebSockets.Config config, ap0 ap0Var) {
        config.getClass();
        config.setPingIntervalMillis(ap0Var != null ? ap0.m1201d(ap0Var.f1043a) : 0L);
    }

    public static final ap0 getPingInterval(WebSockets.Config config) {
        config.getClass();
        Long lValueOf = Long.valueOf(config.getPingIntervalMillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        zo0 zo0Var = ap0.Companion;
        return new ap0(q65.m9062B(lValueOf.longValue(), dp0.MILLISECONDS));
    }
}
