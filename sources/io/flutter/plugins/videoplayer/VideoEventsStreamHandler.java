package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.BinaryMessenger;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VideoEventsStreamHandler implements MessagesPigeonEventChannelWrapper<PlatformVideoEvent> {
    public static final Companion Companion = new Companion(null);

    @Override // io.flutter.plugins.videoplayer.MessagesPigeonEventChannelWrapper
    public void onListen(Object obj, PigeonEventSink<PlatformVideoEvent> pigeonEventSink) {
        pigeonEventSink.getClass();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public static /* synthetic */ VideoEventsEventChannel register$default(Companion companion, BinaryMessenger binaryMessenger, VideoEventsStreamHandler videoEventsStreamHandler, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = "";
            }
            return companion.register(binaryMessenger, videoEventsStreamHandler, str);
        }

        public final VideoEventsEventChannel register(BinaryMessenger binaryMessenger, VideoEventsStreamHandler videoEventsStreamHandler, String str) {
            binaryMessenger.getClass();
            videoEventsStreamHandler.getClass();
            str.getClass();
            VideoEventsEventChannel videoEventsEventChannel = new VideoEventsEventChannel(binaryMessenger, str);
            videoEventsEventChannel.setStreamHandler(videoEventsStreamHandler);
            return videoEventsEventChannel;
        }

        private Companion() {
        }
    }

    @Override // io.flutter.plugins.videoplayer.MessagesPigeonEventChannelWrapper
    public void onCancel(Object obj) {
    }
}
