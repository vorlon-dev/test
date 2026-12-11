package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TexturePlayerIds {
    public static final Companion Companion = new Companion(null);
    private final long playerId;
    private final long textureId;

    public TexturePlayerIds(long j, long j2) {
        this.playerId = j;
        this.textureId = j2;
    }

    public static /* synthetic */ TexturePlayerIds copy$default(TexturePlayerIds texturePlayerIds, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = texturePlayerIds.playerId;
        }
        if ((i & 2) != 0) {
            j2 = texturePlayerIds.textureId;
        }
        return texturePlayerIds.copy(j, j2);
    }

    public final long component1() {
        return this.playerId;
    }

    public final long component2() {
        return this.textureId;
    }

    public final TexturePlayerIds copy(long j, long j2) {
        return new TexturePlayerIds(j, j2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(TexturePlayerIds.class)) {
            if (this == obj) {
                return true;
            }
            TexturePlayerIds texturePlayerIds = (TexturePlayerIds) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Long.valueOf(this.playerId), Long.valueOf(texturePlayerIds.playerId)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.textureId), Long.valueOf(texturePlayerIds.textureId))) {
                return true;
            }
        }
        return false;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public final long getTextureId() {
        return this.textureId;
    }

    public int hashCode() {
        int iHashCode = TexturePlayerIds.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((iHashCode + messagesPigeonUtils.deepHash(Long.valueOf(this.playerId))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.textureId));
    }

    public final List<Object> toList() {
        return i10.m4763p0(Long.valueOf(this.playerId), Long.valueOf(this.textureId));
    }

    public String toString() {
        long j = this.playerId;
        return n32.m7635k(n32.m7640p(j, "TexturePlayerIds(playerId=", ", textureId="), this.textureId, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final TexturePlayerIds fromList(List<? extends Object> list) {
            long jLongValue = ((Long) ba0.m1368g(0, list)).longValue();
            Object obj = list.get(1);
            obj.getClass();
            return new TexturePlayerIds(jLongValue, ((Long) obj).longValue());
        }

        private Companion() {
        }
    }
}
