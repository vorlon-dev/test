package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.EventChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PigeonEventSink<T> {
    private final EventChannel.EventSink sink;

    public PigeonEventSink(EventChannel.EventSink eventSink) {
        eventSink.getClass();
        this.sink = eventSink;
    }

    public final void endOfStream() {
        this.sink.endOfStream();
    }

    public final void error(String str, String str2, Object obj) {
        str.getClass();
        this.sink.error(str, str2, obj);
    }

    public final void success(T t) {
        this.sink.success(t);
    }
}
