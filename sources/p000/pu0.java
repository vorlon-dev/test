package p000;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pu0 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13683a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaSource.Factory f13684b;

    public /* synthetic */ pu0(MediaSource.Factory factory, int i) {
        this.f13683a = i;
        this.f13684b = factory;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f13683a;
        MediaSource.Factory factory = this.f13684b;
        switch (i) {
            case 0:
                return ExoPlayer.Builder.lambda$new$7(factory);
            case 1:
                return ExoPlayer.Builder.lambda$new$9(factory);
            case 2:
                return ExoPlayer.Builder.lambda$new$5(factory);
            default:
                return ExoPlayer.Builder.lambda$setMediaSourceFactory$17(factory);
        }
    }
}
