package io.flutter.plugins.videoplayer;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class VideoEventsEventChannel {
    private final EventChannel channel;

    public VideoEventsEventChannel(BinaryMessenger binaryMessenger, String str) {
        binaryMessenger.getClass();
        str.getClass();
        this.channel = new EventChannel(binaryMessenger, str.length() > 0 ? "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents.".concat(str) : "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents", MessagesKt.getMessagesPigeonMethodCodec());
    }

    public final void setStreamHandler(VideoEventsStreamHandler videoEventsStreamHandler) {
        this.channel.setStreamHandler(videoEventsStreamHandler != null ? new MessagesPigeonStreamHandler(videoEventsStreamHandler) : null);
    }

    public /* synthetic */ VideoEventsEventChannel(BinaryMessenger binaryMessenger, String str, int i, si0 si0Var) {
        this(binaryMessenger, (i & 2) != 0 ? "" : str);
    }
}
