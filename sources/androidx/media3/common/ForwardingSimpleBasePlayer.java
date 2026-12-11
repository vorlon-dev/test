package androidx.media3.common;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.Player;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Objects;
import p000.C0522cg;
import p000.a73;
import p000.n32;
import p000.yq1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ForwardingSimpleBasePlayer extends SimpleBasePlayer {
    private Metadata lastTimedMetadata;
    private LivePositionSuppliers livePositionSuppliers;
    private int pendingDiscontinuityReason;
    private boolean pendingFirstFrameRendered;
    private long pendingPositionDiscontinuityNewPositionMs;
    private int playWhenReadyChangeReason;
    private Player player;
    private final Player.Listener playerListener;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class LivePositionSuppliers {
        public final SimpleBasePlayer.LivePositionSupplier bufferedPositionSupplier;
        public final SimpleBasePlayer.LivePositionSupplier contentBufferedPositionSupplier;
        public final SimpleBasePlayer.LivePositionSupplier contentPositionSupplier;
        public final SimpleBasePlayer.LivePositionSupplier currentPositionSupplier;
        public final SimpleBasePlayer.LivePositionSupplier totalBufferedPositionSupplier;

        public LivePositionSuppliers(final Player player) {
            Objects.requireNonNull(player);
            final int i = 0;
            this.currentPositionSupplier = new SimpleBasePlayer.LivePositionSupplier(new SimpleBasePlayer.PositionSupplier() { // from class: f61
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    int i2 = i;
                    Player player2 = player;
                    switch (i2) {
                        case 0:
                            return player2.getCurrentPosition();
                        case 1:
                            return player2.getBufferedPosition();
                        case 2:
                            return player2.getContentPosition();
                        case 3:
                            return player2.getContentBufferedPosition();
                        default:
                            return player2.getTotalBufferedDuration();
                    }
                }
            });
            final int i2 = 1;
            this.bufferedPositionSupplier = new SimpleBasePlayer.LivePositionSupplier(new SimpleBasePlayer.PositionSupplier() { // from class: f61
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    int i3 = i2;
                    Player player2 = player;
                    switch (i3) {
                        case 0:
                            return player2.getCurrentPosition();
                        case 1:
                            return player2.getBufferedPosition();
                        case 2:
                            return player2.getContentPosition();
                        case 3:
                            return player2.getContentBufferedPosition();
                        default:
                            return player2.getTotalBufferedDuration();
                    }
                }
            });
            final int i3 = 2;
            this.contentPositionSupplier = new SimpleBasePlayer.LivePositionSupplier(new SimpleBasePlayer.PositionSupplier() { // from class: f61
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    int i4 = i3;
                    Player player2 = player;
                    switch (i4) {
                        case 0:
                            return player2.getCurrentPosition();
                        case 1:
                            return player2.getBufferedPosition();
                        case 2:
                            return player2.getContentPosition();
                        case 3:
                            return player2.getContentBufferedPosition();
                        default:
                            return player2.getTotalBufferedDuration();
                    }
                }
            });
            final int i4 = 3;
            this.contentBufferedPositionSupplier = new SimpleBasePlayer.LivePositionSupplier(new SimpleBasePlayer.PositionSupplier() { // from class: f61
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    int i5 = i4;
                    Player player2 = player;
                    switch (i5) {
                        case 0:
                            return player2.getCurrentPosition();
                        case 1:
                            return player2.getBufferedPosition();
                        case 2:
                            return player2.getContentPosition();
                        case 3:
                            return player2.getContentBufferedPosition();
                        default:
                            return player2.getTotalBufferedDuration();
                    }
                }
            });
            final int i5 = 4;
            this.totalBufferedPositionSupplier = new SimpleBasePlayer.LivePositionSupplier(new SimpleBasePlayer.PositionSupplier() { // from class: f61
                @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
                public final long get() {
                    int i6 = i5;
                    Player player2 = player;
                    switch (i6) {
                        case 0:
                            return player2.getCurrentPosition();
                        case 1:
                            return player2.getBufferedPosition();
                        case 2:
                            return player2.getContentPosition();
                        case 3:
                            return player2.getContentBufferedPosition();
                        default:
                            return player2.getTotalBufferedDuration();
                    }
                }
            });
        }

        public void disconnect(long j, long j2) {
            this.currentPositionSupplier.disconnect(j);
            this.bufferedPositionSupplier.disconnect(j);
            this.contentPositionSupplier.disconnect(j2);
            this.contentBufferedPositionSupplier.disconnect(j2);
            this.totalBufferedPositionSupplier.disconnect(0L);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public class PlayerListener implements Player.Listener {
        private PlayerListener() {
        }

        @Override // androidx.media3.common.Player.Listener
        public void onEvents(Player player, Player.Events events) {
            ForwardingSimpleBasePlayer.this.invalidateState();
        }

        @Override // androidx.media3.common.Player.Listener
        public void onMetadata(Metadata metadata) {
            ForwardingSimpleBasePlayer.this.lastTimedMetadata = metadata;
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayWhenReadyChanged(boolean z, int i) {
            ForwardingSimpleBasePlayer.this.playWhenReadyChangeReason = i;
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            ForwardingSimpleBasePlayer.this.pendingDiscontinuityReason = i;
            ForwardingSimpleBasePlayer.this.pendingPositionDiscontinuityNewPositionMs = positionInfo2.positionMs;
            ForwardingSimpleBasePlayer.this.livePositionSuppliers.disconnect(positionInfo.positionMs, positionInfo.contentPositionMs);
            ForwardingSimpleBasePlayer forwardingSimpleBasePlayer = ForwardingSimpleBasePlayer.this;
            forwardingSimpleBasePlayer.livePositionSuppliers = new LivePositionSuppliers(forwardingSimpleBasePlayer.player);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onRenderedFirstFrame() {
            ForwardingSimpleBasePlayer.this.pendingFirstFrameRendered = true;
        }
    }

    public ForwardingSimpleBasePlayer(Player player) {
        super(player.getApplicationLooper());
        initializeForwardingState(player);
        PlayerListener playerListener = new PlayerListener();
        this.playerListener = playerListener;
        player.addListener(playerListener);
    }

    private void initializeForwardingState(Player player) {
        this.player = player;
        this.lastTimedMetadata = new Metadata(C0104C.TIME_UNSET, new Metadata.Entry[0]);
        this.playWhenReadyChangeReason = 1;
        this.pendingDiscontinuityReason = 5;
        this.livePositionSuppliers = new LivePositionSuppliers(player);
    }

    public final Player getPlayer() {
        return this.player;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public SimpleBasePlayer.State getState() {
        SimpleBasePlayer.State.Builder builder = new SimpleBasePlayer.State.Builder();
        LivePositionSuppliers livePositionSuppliers = this.livePositionSuppliers;
        if (this.player.isCommandAvailable(16)) {
            builder.setAdBufferedPositionMs(livePositionSuppliers.bufferedPositionSupplier);
            builder.setAdPositionMs(livePositionSuppliers.currentPositionSupplier);
        }
        if (this.player.isCommandAvailable(21)) {
            builder.setAudioAttributes(this.player.getAudioAttributes());
        }
        builder.setAvailableCommands(this.player.getAvailableCommands());
        if (this.player.isCommandAvailable(16)) {
            builder.setContentBufferedPositionMs(livePositionSuppliers.contentBufferedPositionSupplier);
            builder.setContentPositionMs(livePositionSuppliers.contentPositionSupplier);
            if (this.player.isCommandAvailable(17)) {
                builder.setCurrentAd(this.player.getCurrentAdGroupIndex(), this.player.getCurrentAdIndexInAdGroup());
            }
        }
        if (this.player.isCommandAvailable(28)) {
            builder.setCurrentCues(this.player.getCurrentCues());
        }
        if (this.player.isCommandAvailable(17)) {
            builder.setCurrentMediaItemIndex(this.player.getCurrentMediaItemIndex());
        }
        builder.setDeviceInfo(this.player.getDeviceInfo());
        if (this.player.isCommandAvailable(23)) {
            builder.setDeviceVolume(this.player.getDeviceVolume());
            builder.setIsDeviceMuted(this.player.isDeviceMuted());
        }
        builder.setIsLoading(this.player.isLoading());
        builder.setMaxSeekToPreviousPositionMs(this.player.getMaxSeekToPreviousPosition());
        if (this.pendingFirstFrameRendered) {
            builder.setNewlyRenderedFirstFrame(true);
            this.pendingFirstFrameRendered = false;
        }
        builder.setPlaybackParameters(this.player.getPlaybackParameters());
        builder.setPlaybackState(this.player.getPlaybackState());
        builder.setPlaybackSuppressionReason(this.player.getPlaybackSuppressionReason());
        builder.setPlayerError(this.player.getPlayerError());
        if (this.player.isCommandAvailable(17)) {
            builder.setPlaylist(this.player.getCurrentTimeline(), this.player.isCommandAvailable(30) ? this.player.getCurrentTracks() : Tracks.EMPTY, this.player.isCommandAvailable(18) ? this.player.getMediaMetadata() : null);
        }
        if (this.player.isCommandAvailable(18)) {
            builder.setPlaylistMetadata(this.player.getPlaylistMetadata());
        }
        builder.setPlayWhenReady(this.player.getPlayWhenReady(), this.playWhenReadyChangeReason);
        long j = this.pendingPositionDiscontinuityNewPositionMs;
        if (j != C0104C.TIME_UNSET) {
            builder.setPositionDiscontinuity(this.pendingDiscontinuityReason, j);
            this.pendingPositionDiscontinuityNewPositionMs = C0104C.TIME_UNSET;
        }
        builder.setRepeatMode(this.player.getRepeatMode());
        builder.setSeekBackIncrementMs(this.player.getSeekBackIncrement());
        builder.setSeekForwardIncrementMs(this.player.getSeekForwardIncrement());
        builder.setShuffleModeEnabled(this.player.getShuffleModeEnabled());
        builder.setSurfaceSize(this.player.getSurfaceSize());
        builder.setTimedMetadata(this.lastTimedMetadata);
        if (this.player.isCommandAvailable(16)) {
            builder.setTotalBufferedDurationMs(livePositionSuppliers.totalBufferedPositionSupplier);
        }
        builder.setTrackSelectionParameters(this.player.getTrackSelectionParameters());
        builder.setVideoSize(this.player.getVideoSize());
        if (this.player.isCommandAvailable(22)) {
            builder.setVolume(this.player.getVolume());
        }
        return builder.build();
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleAddMediaItems(int i, List<MediaItem> list) {
        int size = list.size();
        Player player = this.player;
        if (size == 1) {
            player.addMediaItem(i, list.get(0));
        } else {
            player.addMediaItems(i, list);
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleClearVideoOutput(Object obj) {
        if (obj instanceof SurfaceView) {
            this.player.clearVideoSurfaceView((SurfaceView) obj);
        } else if (obj instanceof TextureView) {
            this.player.clearVideoTextureView((TextureView) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.player.clearVideoSurfaceHolder((SurfaceHolder) obj);
        } else if (obj instanceof Surface) {
            this.player.clearVideoSurface((Surface) obj);
        } else {
            if (obj != null) {
                a73.m192c();
                return null;
            }
            this.player.clearVideoSurface();
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleDecreaseDeviceVolume(int i) {
        boolean zIsCommandAvailable = this.player.isCommandAvailable(34);
        Player player = this.player;
        if (zIsCommandAvailable) {
            player.decreaseDeviceVolume(i);
        } else {
            player.decreaseDeviceVolume();
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleIncreaseDeviceVolume(int i) {
        boolean zIsCommandAvailable = this.player.isCommandAvailable(34);
        Player player = this.player;
        if (zIsCommandAvailable) {
            player.increaseDeviceVolume(i);
        } else {
            player.increaseDeviceVolume();
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleMoveMediaItems(int i, int i2, int i3) {
        int i4 = i + 1;
        Player player = this.player;
        if (i2 == i4) {
            player.moveMediaItem(i, i3);
        } else {
            player.moveMediaItems(i, i2, i3);
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handlePrepare() {
        this.player.prepare();
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleRelease() {
        this.player.release();
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleRemoveMediaItems(int i, int i2) {
        int i3 = i + 1;
        Player player = this.player;
        if (i2 == i3) {
            player.removeMediaItem(i);
        } else {
            player.removeMediaItems(i, i2);
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleReplaceMediaItems(int i, int i2, List<MediaItem> list) {
        if (i2 == i + 1 && list.size() == 1) {
            this.player.replaceMediaItem(i, list.get(0));
        } else {
            this.player.replaceMediaItems(i, i2, list);
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSeek(int i, long j, int i2) {
        switch (i2) {
            case 4:
                this.player.seekToDefaultPosition();
                break;
            case 5:
                this.player.seekTo(j);
                break;
            case 6:
                this.player.seekToPreviousMediaItem();
                break;
            case 7:
                this.player.seekToPrevious();
                break;
            case 8:
                this.player.seekToNextMediaItem();
                break;
            case 9:
                this.player.seekToNext();
                break;
            case 10:
                if (i != -1) {
                    this.player.seekTo(i, j);
                }
                break;
            case 11:
                this.player.seekBack();
                break;
            case 12:
                this.player.seekForward();
                break;
            default:
                a73.m192c();
                return null;
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetAudioAttributes(AudioAttributes audioAttributes, boolean z) {
        this.player.setAudioAttributes(audioAttributes, z);
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetDeviceMuted(boolean z, int i) {
        boolean zIsCommandAvailable = this.player.isCommandAvailable(34);
        Player player = this.player;
        if (zIsCommandAvailable) {
            player.setDeviceMuted(z, i);
        } else {
            player.setDeviceMuted(z);
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetDeviceVolume(int i, int i2) {
        boolean zIsCommandAvailable = this.player.isCommandAvailable(33);
        Player player = this.player;
        if (zIsCommandAvailable) {
            player.setDeviceVolume(i, i2);
        } else {
            player.setDeviceVolume(i);
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetMediaItems(List<MediaItem> list, int i, long j) {
        boolean z = list.size() == 1 && this.player.isCommandAvailable(31);
        Player player = this.player;
        if (i == -1) {
            if (z) {
                player.setMediaItem(list.get(0));
            } else {
                player.setMediaItems(list);
            }
        } else if (z) {
            player.setMediaItem(list.get(0), j);
        } else {
            player.setMediaItems(list, i, j);
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetPlayWhenReady(boolean z) {
        this.player.setPlayWhenReady(z);
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetPlaybackParameters(PlaybackParameters playbackParameters) {
        this.player.setPlaybackParameters(playbackParameters);
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetPlaylistMetadata(MediaMetadata mediaMetadata) {
        this.player.setPlaylistMetadata(mediaMetadata);
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetRepeatMode(int i) {
        this.player.setRepeatMode(i);
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetShuffleModeEnabled(boolean z) {
        this.player.setShuffleModeEnabled(z);
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        this.player.setTrackSelectionParameters(trackSelectionParameters);
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetVideoOutput(Object obj) {
        if (obj instanceof SurfaceView) {
            this.player.setVideoSurfaceView((SurfaceView) obj);
        } else if (obj instanceof TextureView) {
            this.player.setVideoTextureView((TextureView) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.player.setVideoSurfaceHolder((SurfaceHolder) obj);
        } else {
            if (!(obj instanceof Surface)) {
                a73.m192c();
                return null;
            }
            this.player.setVideoSurface((Surface) obj);
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleSetVolume(float f, int i) {
        if (i == 0) {
            this.player.setVolume(f);
        } else if (i == 1) {
            this.player.mute();
        } else {
            if (i != 2) {
                C0522cg.m1953m(n32.m7629e(i, "Unknown volume operation type: "));
                return null;
            }
            this.player.unmute();
        }
        return yq1.f19927b;
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public ListenableFuture handleStop() {
        this.player.stop();
        return yq1.f19927b;
    }

    public final void setPlayer(Player player) {
        Player player2 = this.player;
        if (player2 == player) {
            return;
        }
        if (player.getApplicationLooper() != player2.getApplicationLooper()) {
            C0522cg.m1952l("Trying to swap players with non-matching loopers.");
            return;
        }
        player2.removeListener(this.playerListener);
        player.addListener(this.playerListener);
        initializeForwardingState(player);
        this.pendingPositionDiscontinuityNewPositionMs = player.getCurrentPosition();
        invalidateState();
    }

    @Override // androidx.media3.common.SimpleBasePlayer
    public final ListenableFuture handleSetVolume(float f) {
        this.player.setVolume(f);
        return yq1.f19927b;
    }
}
