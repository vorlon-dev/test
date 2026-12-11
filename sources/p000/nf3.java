package p000;

import androidx.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nf3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11134a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreloadMediaSource f11135b;

    public /* synthetic */ nf3(PreloadMediaSource preloadMediaSource, int i) {
        this.f11134a = i;
        this.f11135b = preloadMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11134a;
        PreloadMediaSource preloadMediaSource = this.f11135b;
        switch (i) {
            case 0:
                preloadMediaSource.lambda$releasePreloadMediaSource$3();
                break;
            case 1:
                preloadMediaSource.lambda$clear$1();
                break;
            default:
                preloadMediaSource.checkForPreloadError();
                break;
        }
    }
}
