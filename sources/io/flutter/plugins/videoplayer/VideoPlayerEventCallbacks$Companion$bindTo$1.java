package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.BinaryMessenger;
import p000.da1;
import p000.oa1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class VideoPlayerEventCallbacks$Companion$bindTo$1 extends oa1 implements da1 {
    public VideoPlayerEventCallbacks$Companion$bindTo$1(Object obj) {
        super(3, obj, VideoEventsStreamHandler.Companion.class, "register", "register(Lio/flutter/plugin/common/BinaryMessenger;Lio/flutter/plugins/videoplayer/VideoEventsStreamHandler;Ljava/lang/String;)Lio/flutter/plugins/videoplayer/VideoEventsEventChannel;", 0);
    }

    @Override // p000.da1
    public final VideoEventsEventChannel invoke(BinaryMessenger binaryMessenger, VideoEventsStreamHandler videoEventsStreamHandler, String str) {
        binaryMessenger.getClass();
        videoEventsStreamHandler.getClass();
        str.getClass();
        return ((VideoEventsStreamHandler.Companion) this.receiver).register(binaryMessenger, videoEventsStreamHandler, str);
    }
}
