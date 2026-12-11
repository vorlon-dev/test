package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.Consumer;
import java.io.IOException;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.preload.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0335e implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f870a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreCacheHelper.DownloadCallback f871b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ IOException f872c;

    public /* synthetic */ C0335e(PreCacheHelper.DownloadCallback downloadCallback, IOException iOException, int i) {
        this.f870a = i;
        this.f871b = downloadCallback;
        this.f872c = iOException;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        int i = this.f870a;
        IOException iOException = this.f872c;
        PreCacheHelper.DownloadCallback downloadCallback = this.f871b;
        PreCacheHelper.Listener listener = (PreCacheHelper.Listener) obj;
        switch (i) {
            case 0:
                downloadCallback.lambda$onDownloadStopped$2(iOException, listener);
                break;
            default:
                downloadCallback.lambda$onPrepareError$1(iOException, listener);
                break;
        }
    }
}
