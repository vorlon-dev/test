package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.jd1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NativeAudioTrackData {
    public static final Companion Companion = new Companion(null);
    private final List<ExoPlayerAudioTrackData> exoPlayerTracks;

    public /* synthetic */ NativeAudioTrackData(List list, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NativeAudioTrackData copy$default(NativeAudioTrackData nativeAudioTrackData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = nativeAudioTrackData.exoPlayerTracks;
        }
        return nativeAudioTrackData.copy(list);
    }

    public final List<ExoPlayerAudioTrackData> component1() {
        return this.exoPlayerTracks;
    }

    public final NativeAudioTrackData copy(List<ExoPlayerAudioTrackData> list) {
        return new NativeAudioTrackData(list);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(NativeAudioTrackData.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.exoPlayerTracks, ((NativeAudioTrackData) obj).exoPlayerTracks);
    }

    public final List<ExoPlayerAudioTrackData> getExoPlayerTracks() {
        return this.exoPlayerTracks;
    }

    public int hashCode() {
        return (NativeAudioTrackData.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.exoPlayerTracks);
    }

    public final List<Object> toList() {
        return jd1.m6413S(this.exoPlayerTracks);
    }

    public String toString() {
        return ba0.m1376o("NativeAudioTrackData(exoPlayerTracks=", ")", this.exoPlayerTracks);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final NativeAudioTrackData fromList(List<? extends Object> list) {
            list.getClass();
            return new NativeAudioTrackData((List) list.get(0));
        }

        private Companion() {
        }
    }

    public NativeAudioTrackData(List<ExoPlayerAudioTrackData> list) {
        this.exoPlayerTracks = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NativeAudioTrackData() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
