package p000;

import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nr4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11333a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f11334b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f11335c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f11336d;

    public /* synthetic */ nr4(VideoRendererEventListener.EventDispatcher eventDispatcher, int i, long j) {
        this.f11334b = eventDispatcher;
        this.f11336d = i;
        this.f11335c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11333a;
        int i2 = this.f11336d;
        long j = this.f11335c;
        VideoRendererEventListener.EventDispatcher eventDispatcher = this.f11334b;
        switch (i) {
            case 0:
                eventDispatcher.lambda$droppedFrames$3(i2, j);
                break;
            default:
                eventDispatcher.lambda$reportVideoFrameProcessingOffset$4(j, i2);
                break;
        }
    }

    public /* synthetic */ nr4(VideoRendererEventListener.EventDispatcher eventDispatcher, long j, int i) {
        this.f11334b = eventDispatcher;
        this.f11335c = j;
        this.f11336d = i;
    }
}
