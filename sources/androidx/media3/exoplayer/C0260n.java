package androidx.media3.exoplayer;

import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.util.BackgroundThreadStateHandler;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.exoplayer.n */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0260n implements ListenerSet.Event, ListenerSet.IterationFinishedEvent, ExoPlayerImplInternal.PlaybackInfoUpdateListener, BackgroundThreadStateHandler.StateChangeListener, SuitableOutputChecker.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f810a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ExoPlayerImpl f811b;

    public /* synthetic */ C0260n(ExoPlayerImpl exoPlayerImpl, int i) {
        this.f810a = i;
        this.f811b = exoPlayerImpl;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        int i = this.f810a;
        ExoPlayerImpl exoPlayerImpl = this.f811b;
        Player.Listener listener = (Player.Listener) obj;
        switch (i) {
            case 0:
                exoPlayerImpl.lambda$setPlaylistMetadata$11(listener);
                break;
            default:
                exoPlayerImpl.lambda$updateAvailableCommands$31(listener);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayerImplInternal.PlaybackInfoUpdateListener
    public void onPlaybackInfoUpdate(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        this.f811b.lambda$new$2(playbackInfoUpdate);
    }

    @Override // androidx.media3.exoplayer.SuitableOutputChecker.Callback
    public void onSelectedOutputSuitabilityChanged(boolean z) {
        this.f811b.onSelectedOutputSuitabilityChanged(z);
    }

    @Override // androidx.media3.common.util.BackgroundThreadStateHandler.StateChangeListener
    public void onStateChanged(Object obj, Object obj2) {
        this.f811b.onAudioSessionIdChanged(((Integer) obj).intValue(), ((Integer) obj2).intValue());
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        this.f811b.lambda$new$0((Player.Listener) obj, flagSet);
    }
}
