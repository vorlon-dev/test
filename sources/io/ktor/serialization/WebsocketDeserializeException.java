package io.ktor.serialization;

import io.ktor.websocket.Frame;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebsocketDeserializeException extends WebsocketContentConvertException {
    private final Frame frame;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebsocketDeserializeException(String str, Throwable th, Frame frame) {
        super(str, th);
        str.getClass();
        frame.getClass();
        this.frame = frame;
    }

    public final Frame getFrame() {
        return this.frame;
    }

    public /* synthetic */ WebsocketDeserializeException(String str, Throwable th, Frame frame, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : th, frame);
    }
}
