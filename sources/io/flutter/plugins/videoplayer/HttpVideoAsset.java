package io.flutter.plugins.videoplayer;

import android.content.Context;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import java.util.Map;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpVideoAsset extends VideoAsset {
    private static final Companion Companion = new Companion(null);
    private final Map<String, String> httpHeaders;
    private final VideoAsset.StreamingFormat streamingFormat;
    private final String userAgent;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VideoAsset.StreamingFormat.values().length];
            try {
                iArr[VideoAsset.StreamingFormat.SMOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoAsset.StreamingFormat.DYNAMIC_ADAPTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VideoAsset.StreamingFormat.HTTP_LIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpVideoAsset(String str, VideoAsset.StreamingFormat streamingFormat, Map<String, String> map, String str2) {
        super(str);
        streamingFormat.getClass();
        map.getClass();
        this.streamingFormat = streamingFormat;
        this.httpHeaders = map;
        this.userAgent = str2;
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public MediaItem getMediaItem() {
        String str;
        MediaItem.Builder uri = new MediaItem.Builder().setUri(this.assetUrl);
        uri.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[this.streamingFormat.ordinal()];
        if (i == 1) {
            str = MimeTypes.APPLICATION_SS;
        } else if (i != 2) {
            str = i != 3 ? null : MimeTypes.APPLICATION_M3U8;
        } else {
            str = MimeTypes.APPLICATION_MPD;
        }
        if (str != null) {
            uri.setMimeType(str);
        }
        MediaItem mediaItemBuild = uri.build();
        mediaItemBuild.getClass();
        return mediaItemBuild;
    }

    public final MediaSource.Factory getMediaSourceFactory(Context context, DefaultHttpDataSource.Factory factory) {
        context.getClass();
        factory.getClass();
        Companion.unstableUpdateDataSourceFactory(factory, this.httpHeaders, this.userAgent);
        DefaultMediaSourceFactory dataSourceFactory = new DefaultMediaSourceFactory(context).setDataSourceFactory(new DefaultDataSource.Factory(context, factory));
        dataSourceFactory.getClass();
        return dataSourceFactory;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final void unstableUpdateDataSourceFactory(DefaultHttpDataSource.Factory factory, Map<String, String> map, String str) {
            factory.getClass();
            map.getClass();
            factory.setUserAgent(str).setAllowCrossProtocolRedirects(true);
            if (map.isEmpty()) {
                return;
            }
            factory.setDefaultRequestProperties(map);
        }

        private Companion() {
        }
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public MediaSource.Factory getMediaSourceFactory(Context context) {
        context.getClass();
        return getMediaSourceFactory(context, new DefaultHttpDataSource.Factory());
    }
}
