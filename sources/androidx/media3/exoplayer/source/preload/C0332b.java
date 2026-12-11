package androidx.media3.exoplayer.source.preload;

import p000.je3;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.preload.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0332b implements je3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DefaultPreloadManager.PreloadStatus f867b;

    public /* synthetic */ C0332b(DefaultPreloadManager.PreloadStatus preloadStatus, int i) {
        this.f866a = i;
        this.f867b = preloadStatus;
    }

    @Override // p000.je3
    public final boolean apply(Object obj) {
        int i = this.f866a;
        DefaultPreloadManager.PreloadStatus preloadStatus = this.f867b;
        DefaultPreloadManager.PreloadStatus preloadStatus2 = (DefaultPreloadManager.PreloadStatus) obj;
        switch (i) {
            case 0:
                return DefaultPreloadManager.PreCacheHelperListener.lambda$onPrepareError$1(preloadStatus, preloadStatus2);
            case 1:
                return DefaultPreloadManager.PreCacheHelperListener.lambda$onPreCacheProgress$0(preloadStatus, preloadStatus2);
            case 2:
                return DefaultPreloadManager.PreCacheHelperListener.lambda$onDownloadError$2(preloadStatus, preloadStatus2);
            case 3:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onUsedByPlayer$3(preloadStatus, preloadStatus2);
            case 4:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onPreloadError$5(preloadStatus, preloadStatus2);
            case 5:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onLoadedToTheEndOfSource$4(preloadStatus, preloadStatus2);
            default:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$continueOrCompletePreloading$6(preloadStatus, preloadStatus2);
        }
    }
}
