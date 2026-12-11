package io.ktor.client.engine.okhttp;

import io.ktor.websocket.CloseReason;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OkHttpWebsocketSessionKt {
    private static final CloseReason DEFAULT_CLOSE_REASON_ERROR = new CloseReason(CloseReason.Codes.INTERNAL_ERROR, "Client failure");

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isReserved(CloseReason closeReason) {
        CloseReason.Codes codesByCode = CloseReason.Codes.Companion.byCode(closeReason.getCode());
        return codesByCode == null || codesByCode == CloseReason.Codes.CLOSED_ABNORMALLY;
    }
}
