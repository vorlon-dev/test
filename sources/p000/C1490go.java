package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;
import androidx.media3.exoplayer.source.preload.PreloadManagerListener;

/* JADX INFO: renamed from: go */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1490go implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasePreloadManager.MediaSourceHolder f6042b;

    public /* synthetic */ C1490go(BasePreloadManager.MediaSourceHolder mediaSourceHolder, int i) {
        this.f6041a = i;
        this.f6042b = mediaSourceHolder;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i = this.f6041a;
        BasePreloadManager.MediaSourceHolder mediaSourceHolder = this.f6042b;
        PreloadManagerListener preloadManagerListener = (PreloadManagerListener) obj;
        switch (i) {
            case 0:
                BasePreloadManager.lambda$onCompleted$0(mediaSourceHolder, preloadManagerListener);
                break;
            default:
                BasePreloadManager.lambda$onCompleted$2(mediaSourceHolder, preloadManagerListener);
                break;
        }
    }
}
