package androidx.media3.exoplayer.source.preload;

import p000.je3;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.preload.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0333c implements je3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f868a;

    public /* synthetic */ C0333c(int i) {
        this.f868a = i;
    }

    @Override // p000.je3
    public final boolean apply(Object obj) {
        DefaultPreloadManager.PreloadStatus preloadStatus = (DefaultPreloadManager.PreloadStatus) obj;
        switch (this.f868a) {
            case 0:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onSourcePrepared$0(preloadStatus);
            default:
                return DefaultPreloadManager.PreloadMediaSourceControl.lambda$onTracksSelected$1(preloadStatus);
        }
    }
}
