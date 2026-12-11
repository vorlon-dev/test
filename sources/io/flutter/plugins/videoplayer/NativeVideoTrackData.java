package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.jd1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NativeVideoTrackData {
    public static final Companion Companion = new Companion(null);
    private final List<ExoPlayerVideoTrackData> exoPlayerTracks;

    public /* synthetic */ NativeVideoTrackData(List list, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NativeVideoTrackData copy$default(NativeVideoTrackData nativeVideoTrackData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = nativeVideoTrackData.exoPlayerTracks;
        }
        return nativeVideoTrackData.copy(list);
    }

    public final List<ExoPlayerVideoTrackData> component1() {
        return this.exoPlayerTracks;
    }

    public final NativeVideoTrackData copy(List<ExoPlayerVideoTrackData> list) {
        return new NativeVideoTrackData(list);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(NativeVideoTrackData.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.exoPlayerTracks, ((NativeVideoTrackData) obj).exoPlayerTracks);
    }

    public final List<ExoPlayerVideoTrackData> getExoPlayerTracks() {
        return this.exoPlayerTracks;
    }

    public int hashCode() {
        return (NativeVideoTrackData.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.exoPlayerTracks);
    }

    public final List<Object> toList() {
        return jd1.m6413S(this.exoPlayerTracks);
    }

    public String toString() {
        return ba0.m1376o("NativeVideoTrackData(exoPlayerTracks=", ")", this.exoPlayerTracks);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final NativeVideoTrackData fromList(List<? extends Object> list) {
            list.getClass();
            return new NativeVideoTrackData((List) list.get(0));
        }

        private Companion() {
        }
    }

    public NativeVideoTrackData(List<ExoPlayerVideoTrackData> list) {
        this.exoPlayerTracks = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NativeVideoTrackData() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
