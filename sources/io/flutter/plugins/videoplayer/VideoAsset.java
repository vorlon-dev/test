package io.flutter.plugins.videoplayer;

import android.content.Context;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.source.MediaSource;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.gs0;
import p000.si0;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VideoAsset {
    public static final Companion Companion = new Companion(null);
    protected final String assetUrl;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum StreamingFormat {
        UNKNOWN,
        SMOOTH,
        DYNAMIC_ADAPTIVE,
        HTTP_LIVE;

        private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());

        public static gs0 getEntries() {
            return $ENTRIES;
        }
    }

    public VideoAsset(String str) {
        this.assetUrl = str;
    }

    public abstract MediaItem getMediaItem();

    public abstract MediaSource.Factory getMediaSourceFactory(Context context);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final VideoAsset fromAssetUrl(String str) {
            str.getClass();
            if (v74.m10604R0(str, "asset:///", false)) {
                return new LocalVideoAsset(str);
            }
            C0522cg.m1952l("assetUrl must start with 'asset:///'");
            return null;
        }

        public final VideoAsset fromRemoteUrl(String str, StreamingFormat streamingFormat, Map<String, String> map, String str2) {
            streamingFormat.getClass();
            map.getClass();
            return new HttpVideoAsset(str, streamingFormat, new HashMap(map), str2);
        }

        public final VideoAsset fromRtspUrl(String str) {
            str.getClass();
            if (v74.m10604R0(str, "rtsp://", false)) {
                return new RtspVideoAsset(str);
            }
            C0522cg.m1952l("rtspUrl must start with 'rtsp://'");
            return null;
        }

        private Companion() {
        }
    }
}
