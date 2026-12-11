package io.flutter.plugins.videoplayer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface VideoPlayerCallbacks {
    void onAudioTrackChanged(String str);

    void onDisposed();

    void onError(String str, String str2, Object obj);

    void onInitialized(int i, int i2, long j, int i3);

    void onIsPlayingStateUpdate(boolean z);

    void onPlaybackStateChanged(PlatformPlaybackState platformPlaybackState);

    void onVideoTrackChanged(String str);
}
