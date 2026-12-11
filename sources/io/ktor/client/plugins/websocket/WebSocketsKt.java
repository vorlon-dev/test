package io.ktor.client.plugins.websocket;

import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.WebSocketExtension;
import java.util.List;
import p000.C1337dz;
import p000.fm3;
import p000.mm4;
import p000.t42;
import p000.v42;
import p000.yc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketsKt {
    private static final yc2 LOGGER;
    private static final AttributeKey<List<WebSocketExtension<?>>> REQUEST_EXTENSIONS_KEY;

    static {
        mm4 mm4VarM3703c;
        C1337dz c1337dzM3701a = fm3.m3701a(List.class);
        try {
            v42.Companion.getClass();
            mm4VarM3703c = fm3.m3703c(List.class, t42.m9939a(fm3.m3703c(WebSocketExtension.class, v42.f17455c)));
        } catch (Throwable unused) {
            mm4VarM3703c = null;
        }
        REQUEST_EXTENSIONS_KEY = new AttributeKey<>("Websocket extensions", new TypeInfo(c1337dzM3701a, mm4VarM3703c));
        LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.websocket.WebSockets");
    }

    public static final yc2 getLOGGER() {
        return LOGGER;
    }
}
