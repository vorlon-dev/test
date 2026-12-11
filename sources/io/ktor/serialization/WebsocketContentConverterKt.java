package io.ktor.serialization;

import io.ktor.websocket.Frame;
import java.nio.charset.Charset;
import kotlin.coroutines.Continuation;
import p000.C2542my;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebsocketContentConverterKt {
    public static final <T> Object deserialize(WebsocketContentConverter websocketContentConverter, Frame frame, Charset charset, Continuation<? super T> continuation) {
        nz1.m7895K();
        throw null;
    }

    public static Object deserialize$default(WebsocketContentConverter websocketContentConverter, Frame frame, Charset charset, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            C2542my c2542my = C2542my.f10864a;
        }
        nz1.m7895K();
        throw null;
    }

    public static final <T> Object serialize(WebsocketContentConverter websocketContentConverter, T t, Charset charset, Continuation<? super Frame> continuation) {
        nz1.m7895K();
        throw null;
    }

    public static Object serialize$default(WebsocketContentConverter websocketContentConverter, Object obj, Charset charset, Continuation continuation, int i, Object obj2) {
        if ((i & 2) != 0) {
            C2542my c2542my = C2542my.f10864a;
        }
        nz1.m7895K();
        throw null;
    }
}
