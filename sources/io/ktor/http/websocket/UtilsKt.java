package io.ktor.http.websocket;

import io.ktor.util.Base64Kt;
import io.ktor.util.CryptoKt;
import io.ktor.utils.p007io.core.StringsKt;
import p000.C2542my;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UtilsKt {
    private static final String WEBSOCKET_SERVER_ACCEPT_TAIL = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    public static final String websocketServerAccept(String str) {
        str.getClass();
        return Base64Kt.encodeBase64(CryptoKt.sha1(StringsKt.toByteArray(o74.m7974G1(str).toString() + WEBSOCKET_SERVER_ACCEPT_TAIL, C2542my.f10868e)));
    }
}
