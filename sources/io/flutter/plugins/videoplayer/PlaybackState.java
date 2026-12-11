package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackState {
    public static final Companion Companion = new Companion(null);
    private final long bufferPosition;
    private final long playPosition;

    public PlaybackState(long j, long j2) {
        this.playPosition = j;
        this.bufferPosition = j2;
    }

    public static /* synthetic */ PlaybackState copy$default(PlaybackState playbackState, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = playbackState.playPosition;
        }
        if ((i & 2) != 0) {
            j2 = playbackState.bufferPosition;
        }
        return playbackState.copy(j, j2);
    }

    public final long component1() {
        return this.playPosition;
    }

    public final long component2() {
        return this.bufferPosition;
    }

    public final PlaybackState copy(long j, long j2) {
        return new PlaybackState(j, j2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlaybackState.class)) {
            if (this == obj) {
                return true;
            }
            PlaybackState playbackState = (PlaybackState) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Long.valueOf(this.playPosition), Long.valueOf(playbackState.playPosition)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.bufferPosition), Long.valueOf(playbackState.bufferPosition))) {
                return true;
            }
        }
        return false;
    }

    public final long getBufferPosition() {
        return this.bufferPosition;
    }

    public final long getPlayPosition() {
        return this.playPosition;
    }

    public int hashCode() {
        int iHashCode = PlaybackState.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((iHashCode + messagesPigeonUtils.deepHash(Long.valueOf(this.playPosition))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.bufferPosition));
    }

    public final List<Object> toList() {
        return i10.m4763p0(Long.valueOf(this.playPosition), Long.valueOf(this.bufferPosition));
    }

    public String toString() {
        long j = this.playPosition;
        return n32.m7635k(n32.m7640p(j, "PlaybackState(playPosition=", ", bufferPosition="), this.bufferPosition, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final PlaybackState fromList(List<? extends Object> list) {
            long jLongValue = ((Long) ba0.m1368g(0, list)).longValue();
            Object obj = list.get(1);
            obj.getClass();
            return new PlaybackState(jLongValue, ((Long) obj).longValue());
        }

        private Companion() {
        }
    }
}
