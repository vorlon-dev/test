package p000;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hj0 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6631a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LoadControl f6632b;

    public /* synthetic */ hj0(LoadControl loadControl, int i) {
        this.f6631a = i;
        this.f6632b = loadControl;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f6631a;
        LoadControl loadControl = this.f6632b;
        switch (i) {
            case 0:
                return DefaultPreloadManager.Builder.lambda$setLoadControl$3(loadControl);
            case 1:
                return ExoPlayer.Builder.lambda$setLoadControl$19(loadControl);
            default:
                return ExoPlayer.Builder.lambda$new$11(loadControl);
        }
    }
}
