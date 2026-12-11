package p000;

import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;

/* JADX INFO: renamed from: co */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0531co implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2367a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasePreloadManager f2368b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaSource f2369c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ je3 f2370d;

    public /* synthetic */ RunnableC0531co(BasePreloadManager basePreloadManager, MediaSource mediaSource, je3 je3Var, int i) {
        this.f2367a = i;
        this.f2368b = basePreloadManager;
        this.f2369c = mediaSource;
        this.f2370d = je3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2367a;
        je3 je3Var = this.f2370d;
        MediaSource mediaSource = this.f2369c;
        BasePreloadManager basePreloadManager = this.f2368b;
        switch (i) {
            case 0:
                basePreloadManager.lambda$onSkipped$8(mediaSource, je3Var);
                break;
            default:
                basePreloadManager.lambda$onCompleted$1(mediaSource, je3Var);
                break;
        }
    }
}
