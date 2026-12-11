package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.jd1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class IsPlayingStateEvent extends PlatformVideoEvent {
    public static final Companion Companion = new Companion(null);
    private final boolean isPlaying;

    public IsPlayingStateEvent(boolean z) {
        super(null);
        this.isPlaying = z;
    }

    public static /* synthetic */ IsPlayingStateEvent copy$default(IsPlayingStateEvent isPlayingStateEvent, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = isPlayingStateEvent.isPlaying;
        }
        return isPlayingStateEvent.copy(z);
    }

    public final boolean component1() {
        return this.isPlaying;
    }

    public final IsPlayingStateEvent copy(boolean z) {
        return new IsPlayingStateEvent(z);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(IsPlayingStateEvent.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(Boolean.valueOf(this.isPlaying), Boolean.valueOf(((IsPlayingStateEvent) obj).isPlaying));
    }

    public int hashCode() {
        return (IsPlayingStateEvent.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(Boolean.valueOf(this.isPlaying));
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final List<Object> toList() {
        return jd1.m6413S(Boolean.valueOf(this.isPlaying));
    }

    public String toString() {
        return "IsPlayingStateEvent(isPlaying=" + this.isPlaying + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final IsPlayingStateEvent fromList(List<? extends Object> list) {
            return new IsPlayingStateEvent(((Boolean) ba0.m1368g(0, list)).booleanValue());
        }

        private Companion() {
        }
    }
}
