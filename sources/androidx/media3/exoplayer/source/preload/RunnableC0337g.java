package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.Consumer;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.preload.g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0337g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f876a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreCacheHelper.DownloadCallback f877b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f878c;

    public /* synthetic */ RunnableC0337g(PreCacheHelper.DownloadCallback downloadCallback, Object obj, int i) {
        this.f876a = i;
        this.f877b = downloadCallback;
        this.f878c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f876a;
        Object obj = this.f878c;
        PreCacheHelper.DownloadCallback downloadCallback = this.f877b;
        switch (i) {
            case 0:
                downloadCallback.lambda$onDownloadProgress$5((PreCacheHelper.Task) obj);
                break;
            case 1:
                downloadCallback.lambda$onDownloadStopped$3((PreCacheHelper.Task) obj);
                break;
            default:
                downloadCallback.lambda$notifyListeners$6((Consumer) obj);
                break;
        }
    }
}
