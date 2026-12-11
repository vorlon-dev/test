package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.ads.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0317c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f855a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f856b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f857c;

    public /* synthetic */ RunnableC0317c(int i, Object obj, Object obj2) {
        this.f855a = i;
        this.f856b = obj;
        this.f857c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f855a;
        Object obj = this.f857c;
        Object obj2 = this.f856b;
        switch (i) {
            case 0:
                ((AdsMediaSource.AdPrepareListener) obj2).lambda$onPrepareComplete$0((MediaSource.MediaPeriodId) obj);
                break;
            default:
                ((AdsMediaSource.ComponentListener) obj2).lambda$onAdPlaybackState$0((AdPlaybackState) obj);
                break;
        }
    }
}
