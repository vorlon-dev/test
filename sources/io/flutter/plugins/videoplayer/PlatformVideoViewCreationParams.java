package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.jd1;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PlatformVideoViewCreationParams {
    public static final Companion Companion = new Companion(null);
    private final long playerId;

    public PlatformVideoViewCreationParams(long j) {
        this.playerId = j;
    }

    public static /* synthetic */ PlatformVideoViewCreationParams copy$default(PlatformVideoViewCreationParams platformVideoViewCreationParams, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = platformVideoViewCreationParams.playerId;
        }
        return platformVideoViewCreationParams.copy(j);
    }

    public final long component1() {
        return this.playerId;
    }

    public final PlatformVideoViewCreationParams copy(long j) {
        return new PlatformVideoViewCreationParams(j);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformVideoViewCreationParams.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(Long.valueOf(this.playerId), Long.valueOf(((PlatformVideoViewCreationParams) obj).playerId));
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public int hashCode() {
        return (PlatformVideoViewCreationParams.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(Long.valueOf(this.playerId));
    }

    public final List<Object> toList() {
        return jd1.m6413S(Long.valueOf(this.playerId));
    }

    public String toString() {
        return n32.m7631g(this.playerId, "PlatformVideoViewCreationParams(playerId=", ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final PlatformVideoViewCreationParams fromList(List<? extends Object> list) {
            return new PlatformVideoViewCreationParams(((Long) ba0.m1368g(0, list)).longValue());
        }

        private Companion() {
        }
    }
}
