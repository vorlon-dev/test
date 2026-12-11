package io.flutter.plugins.videoplayer;

import android.content.Context;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class LocalVideoAsset extends VideoAsset {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalVideoAsset(String str) {
        super(str);
        str.getClass();
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public MediaItem getMediaItem() {
        MediaItem mediaItemBuild = new MediaItem.Builder().setUri(this.assetUrl).build();
        mediaItemBuild.getClass();
        return mediaItemBuild;
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public MediaSource.Factory getMediaSourceFactory(Context context) {
        context.getClass();
        return new DefaultMediaSourceFactory(context);
    }
}
