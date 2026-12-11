package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.jd1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackStateChangeEvent extends PlatformVideoEvent {
    public static final Companion Companion = new Companion(null);
    private final PlatformPlaybackState state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaybackStateChangeEvent(PlatformPlaybackState platformPlaybackState) {
        super(null);
        platformPlaybackState.getClass();
        this.state = platformPlaybackState;
    }

    public static /* synthetic */ PlaybackStateChangeEvent copy$default(PlaybackStateChangeEvent playbackStateChangeEvent, PlatformPlaybackState platformPlaybackState, int i, Object obj) {
        if ((i & 1) != 0) {
            platformPlaybackState = playbackStateChangeEvent.state;
        }
        return playbackStateChangeEvent.copy(platformPlaybackState);
    }

    public final PlatformPlaybackState component1() {
        return this.state;
    }

    public final PlaybackStateChangeEvent copy(PlatformPlaybackState platformPlaybackState) {
        platformPlaybackState.getClass();
        return new PlaybackStateChangeEvent(platformPlaybackState);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlaybackStateChangeEvent.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.state, ((PlaybackStateChangeEvent) obj).state);
    }

    public final PlatformPlaybackState getState() {
        return this.state;
    }

    public int hashCode() {
        return (PlaybackStateChangeEvent.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.state);
    }

    public final List<Object> toList() {
        return jd1.m6413S(this.state);
    }

    public String toString() {
        return "PlaybackStateChangeEvent(state=" + this.state + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final PlaybackStateChangeEvent fromList(List<? extends Object> list) {
            return new PlaybackStateChangeEvent((PlatformPlaybackState) ba0.m1368g(0, list));
        }

        private Companion() {
        }
    }
}
