package p000;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.trackselection.TrackSelector;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qu0 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14401a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TrackSelector f14402b;

    public /* synthetic */ qu0(TrackSelector trackSelector, int i) {
        this.f14401a = i;
        this.f14402b = trackSelector;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f14401a;
        TrackSelector trackSelector = this.f14402b;
        switch (i) {
            case 0:
                return ExoPlayer.Builder.lambda$new$10(trackSelector);
            default:
                return ExoPlayer.Builder.lambda$setTrackSelector$18(trackSelector);
        }
    }
}
