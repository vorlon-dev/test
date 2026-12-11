package androidx.media3.exoplayer.source.ads;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.ads.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0315a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f849a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AdsMediaSource f850b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AdsMediaSource.ComponentListener f851c;

    public /* synthetic */ RunnableC0315a(AdsMediaSource adsMediaSource, AdsMediaSource.ComponentListener componentListener, int i) {
        this.f849a = i;
        this.f850b = adsMediaSource;
        this.f851c = componentListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f849a;
        AdsMediaSource.ComponentListener componentListener = this.f851c;
        AdsMediaSource adsMediaSource = this.f850b;
        switch (i) {
            case 0:
                adsMediaSource.lambda$prepareSourceInternal$0(componentListener);
                break;
            default:
                adsMediaSource.lambda$releaseSourceInternal$1(componentListener);
                break;
        }
    }
}
