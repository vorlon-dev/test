package io.flutter.plugins.videoplayer.platformview;

import android.content.Context;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import io.flutter.plugins.videoplayer.AndroidVideoPlayerApi;
import io.flutter.plugins.videoplayer.PlatformVideoViewCreationParams;
import io.flutter.plugins.videoplayer.VideoPlayer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PlatformVideoViewFactory extends PlatformViewFactory {
    private final VideoPlayerProvider videoPlayerProvider;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface VideoPlayerProvider {
        VideoPlayer getVideoPlayer(long j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformVideoViewFactory(VideoPlayerProvider videoPlayerProvider) {
        super(AndroidVideoPlayerApi.Companion.getCodec());
        videoPlayerProvider.getClass();
        this.videoPlayerProvider = videoPlayerProvider;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i, Object obj) {
        context.getClass();
        obj.getClass();
        return new PlatformVideoView(context, this.videoPlayerProvider.getVideoPlayer(((PlatformVideoViewCreationParams) obj).getPlayerId()).getExoPlayer());
    }
}
