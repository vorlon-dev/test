package p000;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Size;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e34 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4058a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SimpleBasePlayer.State f4059b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4060c;

    public /* synthetic */ e34(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state) {
        this.f4058a = 5;
        this.f4060c = simpleBasePlayer;
        this.f4059b = state;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f4058a;
        Object obj = this.f4060c;
        SimpleBasePlayer.State state = this.f4059b;
        switch (i) {
            case 0:
                return SimpleBasePlayer.lambda$setVideoTextureView$22(state, (Size) obj);
            case 1:
                return SimpleBasePlayer.lambda$setPlaylistMetadata$15(state, (MediaMetadata) obj);
            case 2:
                return SimpleBasePlayer.lambda$setVideoSurfaceHolder$20(state, (SurfaceHolder) obj);
            case 3:
                return SimpleBasePlayer.lambda$setVideoSurfaceView$21(state, (SurfaceView) obj);
            case 4:
                return SimpleBasePlayer.lambda$setAudioAttributes$32(state, (AudioAttributes) obj);
            case 5:
                return ((SimpleBasePlayer) obj).lambda$stop$12(state);
            case 6:
                return SimpleBasePlayer.lambda$setPlaybackParameters$11(state, (PlaybackParameters) obj);
            default:
                return SimpleBasePlayer.lambda$setTrackSelectionParameters$14(state, (TrackSelectionParameters) obj);
        }
    }

    public /* synthetic */ e34(SimpleBasePlayer.State state, Object obj, int i) {
        this.f4058a = i;
        this.f4059b = state;
        this.f4060c = obj;
    }
}
