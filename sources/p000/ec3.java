package p000;

import androidx.media3.exoplayer.video.VideoSink;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ec3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4251a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VideoSink.Listener f4252b;

    public /* synthetic */ ec3(VideoSink.Listener listener, int i) {
        this.f4251a = i;
        this.f4252b = listener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4251a;
        VideoSink.Listener listener = this.f4252b;
        switch (i) {
            case 0:
                listener.onFrameDropped();
                break;
            case 1:
                listener.onFirstFrameRendered();
                break;
            default:
                listener.onFrameAvailableForRendering();
                break;
        }
    }
}
