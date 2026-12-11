package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.MediaPeriod;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.preload.j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0340j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f884a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreloadMediaSource.PreloadMediaPeriodCallback f885b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaPeriod f886c;

    public /* synthetic */ RunnableC0340j(PreloadMediaSource.PreloadMediaPeriodCallback preloadMediaPeriodCallback, MediaPeriod mediaPeriod, int i) {
        this.f884a = i;
        this.f885b = preloadMediaPeriodCallback;
        this.f886c = mediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f884a;
        MediaPeriod mediaPeriod = this.f886c;
        PreloadMediaSource.PreloadMediaPeriodCallback preloadMediaPeriodCallback = this.f885b;
        switch (i) {
            case 0:
                preloadMediaPeriodCallback.lambda$onPrepared$0(mediaPeriod);
                break;
            default:
                preloadMediaPeriodCallback.lambda$onContinueLoadingRequested$1(mediaPeriod);
                break;
        }
    }
}
