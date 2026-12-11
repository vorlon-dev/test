package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Consumer;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.preload.f */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0336f implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f873a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreCacheHelper.DownloadCallback f874b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f875c;

    public /* synthetic */ C0336f(PreCacheHelper.DownloadCallback downloadCallback, Object obj, int i) {
        this.f873a = i;
        this.f874b = downloadCallback;
        this.f875c = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        int i = this.f873a;
        Object obj2 = this.f875c;
        PreCacheHelper.DownloadCallback downloadCallback = this.f874b;
        switch (i) {
            case 0:
                downloadCallback.lambda$onPrepared$0((MediaItem) obj2, (PreCacheHelper.Listener) obj);
                break;
            default:
                downloadCallback.lambda$onDownloadProgress$4((PreCacheHelper.Task) obj2, (PreCacheHelper.Listener) obj);
                break;
        }
    }
}
