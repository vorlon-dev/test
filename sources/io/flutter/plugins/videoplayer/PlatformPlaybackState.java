package io.flutter.plugins.videoplayer;

import p000.AbstractC2606oe;
import p000.gs0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public enum PlatformPlaybackState {
    IDLE(0),
    BUFFERING(1),
    READY(2),
    ENDED(3),
    UNKNOWN(4);

    private final int raw;
    private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
    public static final Companion Companion = new Companion(null);

    PlatformPlaybackState(int i) {
        this.raw = i;
    }

    public static gs0 getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final PlatformPlaybackState ofRaw(int i) {
            for (PlatformPlaybackState platformPlaybackState : PlatformPlaybackState.values()) {
                if (platformPlaybackState.getRaw() == i) {
                    return platformPlaybackState;
                }
            }
            return null;
        }

        private Companion() {
        }
    }
}
