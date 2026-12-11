package androidx.media3.exoplayer.rtsp;

/* JADX INFO: renamed from: androidx.media3.exoplayer.rtsp.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0290d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f835a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RtspMediaPeriod f836b;

    public /* synthetic */ RunnableC0290d(RtspMediaPeriod rtspMediaPeriod, int i) {
        this.f835a = i;
        this.f836b = rtspMediaPeriod;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f835a;
        RtspMediaPeriod rtspMediaPeriod = this.f836b;
        switch (i) {
            case 0:
                RtspMediaPeriod.access$500(rtspMediaPeriod);
                break;
            default:
                RtspMediaPeriod.access$500(rtspMediaPeriod);
                break;
        }
    }
}
