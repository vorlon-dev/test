package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.BinaryMessenger;
import p000.da1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class VideoPlayerEventCallbacks implements VideoPlayerCallbacks {
    public static final Companion Companion = new Companion(null);
    private final VideoEventsEventChannel eventChannel;
    private final QueuingEventSink eventSink;

    private VideoPlayerEventCallbacks(QueuingEventSink queuingEventSink, VideoEventsEventChannel videoEventsEventChannel) {
        this.eventSink = queuingEventSink;
        this.eventChannel = videoEventsEventChannel;
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerCallbacks
    public void onAudioTrackChanged(String str) {
        this.eventSink.success(new AudioTrackChangedEvent(str));
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerCallbacks
    public void onDisposed() {
        VideoEventsEventChannel videoEventsEventChannel = this.eventChannel;
        if (videoEventsEventChannel != null) {
            videoEventsEventChannel.setStreamHandler(null);
        }
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerCallbacks
    public void onError(String str, String str2, Object obj) {
        str.getClass();
        this.eventSink.error(str, str2, obj);
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerCallbacks
    public void onInitialized(int i, int i2, long j, int i3) {
        this.eventSink.success(new InitializationEvent(j, i, i2, i3));
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerCallbacks
    public void onIsPlayingStateUpdate(boolean z) {
        this.eventSink.success(new IsPlayingStateEvent(z));
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerCallbacks
    public void onPlaybackStateChanged(PlatformPlaybackState platformPlaybackState) {
        platformPlaybackState.getClass();
        this.eventSink.success(new PlaybackStateChangeEvent(platformPlaybackState));
    }

    @Override // io.flutter.plugins.videoplayer.VideoPlayerCallbacks
    public void onVideoTrackChanged(String str) {
        this.eventSink.success(new VideoTrackChangedEvent(str));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final VideoPlayerEventCallbacks bindTo(BinaryMessenger binaryMessenger, String str, da1 da1Var) {
            binaryMessenger.getClass();
            str.getClass();
            da1Var.getClass();
            final QueuingEventSink queuingEventSink = new QueuingEventSink();
            return new VideoPlayerEventCallbacks(queuingEventSink, (VideoEventsEventChannel) da1Var.invoke(binaryMessenger, new VideoEventsStreamHandler() { // from class: io.flutter.plugins.videoplayer.VideoPlayerEventCallbacks$Companion$bindTo$eventChannel$1
                @Override // io.flutter.plugins.videoplayer.VideoEventsStreamHandler, io.flutter.plugins.videoplayer.MessagesPigeonEventChannelWrapper
                public void onCancel(Object obj) {
                    queuingEventSink.setDelegate(null);
                }

                @Override // io.flutter.plugins.videoplayer.VideoEventsStreamHandler, io.flutter.plugins.videoplayer.MessagesPigeonEventChannelWrapper
                public void onListen(Object obj, PigeonEventSink<PlatformVideoEvent> pigeonEventSink) {
                    pigeonEventSink.getClass();
                    queuingEventSink.setDelegate(pigeonEventSink);
                }
            }, str), null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final VideoPlayerEventCallbacks withSink(QueuingEventSink queuingEventSink) {
            queuingEventSink.getClass();
            return new VideoPlayerEventCallbacks(queuingEventSink, null, 0 == true ? 1 : 0);
        }

        private Companion() {
        }

        public final VideoPlayerEventCallbacks bindTo(BinaryMessenger binaryMessenger, String str) {
            binaryMessenger.getClass();
            str.getClass();
            return bindTo(binaryMessenger, str, new VideoPlayerEventCallbacks$Companion$bindTo$1(VideoEventsStreamHandler.Companion));
        }
    }

    public /* synthetic */ VideoPlayerEventCallbacks(QueuingEventSink queuingEventSink, VideoEventsEventChannel videoEventsEventChannel, si0 si0Var) {
        this(queuingEventSink, videoEventsEventChannel);
    }
}
