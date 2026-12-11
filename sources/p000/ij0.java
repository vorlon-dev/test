package p000;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.RenderersFactory;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ij0 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7241a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RenderersFactory f7242b;

    public /* synthetic */ ij0(RenderersFactory renderersFactory, int i) {
        this.f7241a = i;
        this.f7242b = renderersFactory;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f7241a;
        RenderersFactory renderersFactory = this.f7242b;
        switch (i) {
            case 0:
                return DefaultPreloadManager.Builder.lambda$setRenderersFactory$2(renderersFactory);
            case 1:
                return ExoPlayer.Builder.lambda$setRenderersFactory$16(renderersFactory);
            case 2:
                return ExoPlayer.Builder.lambda$new$6(renderersFactory);
            case 3:
                return ExoPlayer.Builder.lambda$new$2(renderersFactory);
            default:
                return ExoPlayer.Builder.lambda$new$8(renderersFactory);
        }
    }
}
