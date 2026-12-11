package io.flutter.plugins.videoplayer;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.C0104C;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.exoplayer.ExoPlayer;
import p000.AbstractC1340e1;
import p000.AbstractC2606oe;
import p000.C0455b1;
import p000.C0522cg;
import p000.gs0;
import p000.k61;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ExoPlayerEventListener implements Player.Listener {
    public static final Companion Companion = new Companion(null);
    public static final long DURATION_UNSET_INITIALIZATION_TIMEOUT_MS = 2000;
    private final VideoPlayerCallbacks events;
    private final ExoPlayer exoPlayer;
    private final Runnable initializationFallback;
    private boolean isInitialized;
    private boolean isWaitingForValidDuration;
    private final Handler mainHandler;

    public ExoPlayerEventListener(ExoPlayer exoPlayer, VideoPlayerCallbacks videoPlayerCallbacks) {
        exoPlayer.getClass();
        videoPlayerCallbacks.getClass();
        this.exoPlayer = exoPlayer;
        this.events = videoPlayerCallbacks;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.initializationFallback = new k61(this, 23);
    }

    private final String findSelectedAudioTrackId(Tracks tracks) {
        int i = 0;
        for (Tracks.Group group : tracks.getGroups()) {
            int i2 = i + 1;
            if (group.getType() == 1 && group.isSelected()) {
                int i3 = group.length;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (group.isTrackSelected(i4)) {
                        return i + "_" + i4;
                    }
                }
            }
            i = i2;
        }
        return null;
    }

    private final String findSelectedVideoTrackId(Tracks tracks) {
        int i = 0;
        for (Tracks.Group group : tracks.getGroups()) {
            int i2 = i + 1;
            if (group.getType() == 2 && group.isSelected()) {
                int i3 = group.length;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (group.isTrackSelected(i4)) {
                        return i + "_" + i4;
                    }
                }
            }
            i = i2;
        }
        return null;
    }

    private final boolean hasValidDuration() {
        return this.exoPlayer.getDuration() != C0104C.TIME_UNSET;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializationFallback$lambda$0(ExoPlayerEventListener exoPlayerEventListener) {
        if (exoPlayerEventListener.isInitialized || !exoPlayerEventListener.isWaitingForValidDuration) {
            return;
        }
        exoPlayerEventListener.isWaitingForValidDuration = false;
        exoPlayerEventListener.isInitialized = true;
        exoPlayerEventListener.sendInitialized();
    }

    private final void maybeSendInitialized() {
        if (this.isInitialized) {
            return;
        }
        if (hasValidDuration() || !shouldWaitForValidDuration()) {
            this.isWaitingForValidDuration = false;
            this.isInitialized = true;
            this.mainHandler.removeCallbacks(this.initializationFallback);
            sendInitialized();
            return;
        }
        if (this.isWaitingForValidDuration) {
            return;
        }
        this.isWaitingForValidDuration = true;
        this.mainHandler.postDelayed(this.initializationFallback, 2000L);
    }

    private final boolean shouldWaitForValidDuration() {
        return (this.exoPlayer.isCurrentMediaItemLive() || this.exoPlayer.isCurrentMediaItemDynamic()) ? false : true;
    }

    public final void dispose() {
        this.isWaitingForValidDuration = false;
        this.mainHandler.removeCallbacks(this.initializationFallback);
        this.events.onDisposed();
    }

    public final VideoPlayerCallbacks getEvents() {
        return this.events;
    }

    public final ExoPlayer getExoPlayer() {
        return this.exoPlayer;
    }

    @Override // androidx.media3.common.Player.Listener
    public void onIsPlayingChanged(boolean z) {
        this.events.onIsPlayingStateUpdate(z);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackStateChanged(int i) {
        PlatformPlaybackState platformPlaybackState;
        if (i == 1) {
            platformPlaybackState = PlatformPlaybackState.IDLE;
        } else if (i == 2) {
            platformPlaybackState = PlatformPlaybackState.BUFFERING;
        } else if (i != 3) {
            platformPlaybackState = i != 4 ? PlatformPlaybackState.UNKNOWN : PlatformPlaybackState.ENDED;
        } else {
            maybeSendInitialized();
            platformPlaybackState = PlatformPlaybackState.READY;
        }
        this.events.onPlaybackStateChanged(platformPlaybackState);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerError(PlaybackException playbackException) {
        playbackException.getClass();
        if (playbackException.errorCode == 1002) {
            this.exoPlayer.seekToDefaultPosition();
            this.exoPlayer.prepare();
        } else {
            this.events.onError("VideoError", "Video player had error " + playbackException, null);
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTimelineChanged(Timeline timeline, int i) {
        timeline.getClass();
        if (this.isWaitingForValidDuration && this.exoPlayer.getPlaybackState() == 3) {
            maybeSendInitialized();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTracksChanged(Tracks tracks) {
        tracks.getClass();
        this.events.onAudioTrackChanged(findSelectedAudioTrackId(tracks));
        this.events.onVideoTrackChanged(findSelectedVideoTrackId(tracks));
    }

    public abstract void sendInitialized();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum RotationDegrees {
        ROTATE_0(0),
        ROTATE_90(90),
        ROTATE_180(180),
        ROTATE_270(270);

        private final int degrees;
        private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
        public static final Companion Companion = new Companion(null);

        RotationDegrees(int i) {
            this.degrees = i;
        }

        public static gs0 getEntries() {
            return $ENTRIES;
        }

        public final int getDegrees() {
            return this.degrees;
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Companion {
            public /* synthetic */ Companion(si0 si0Var) {
                this();
            }

            public final RotationDegrees fromDegrees(int i) {
                AbstractC1340e1 abstractC1340e1 = (AbstractC1340e1) RotationDegrees.getEntries();
                abstractC1340e1.getClass();
                C0455b1 c0455b1 = new C0455b1(abstractC1340e1, 0);
                while (c0455b1.hasNext()) {
                    RotationDegrees rotationDegrees = (RotationDegrees) c0455b1.next();
                    if (rotationDegrees.getDegrees() == i) {
                        return rotationDegrees;
                    }
                }
                C0522cg.m1952l(n32.m7629e(i, "Invalid rotation degrees specified: "));
                return null;
            }

            private Companion() {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
