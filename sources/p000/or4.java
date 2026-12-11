package p000;

import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class or4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12870a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f12871b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DecoderCounters f12872c;

    public /* synthetic */ or4(VideoRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters, int i) {
        this.f12870a = i;
        this.f12871b = eventDispatcher;
        this.f12872c = decoderCounters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12870a;
        DecoderCounters decoderCounters = this.f12872c;
        VideoRendererEventListener.EventDispatcher eventDispatcher = this.f12871b;
        switch (i) {
            case 0:
                eventDispatcher.lambda$enabled$0(decoderCounters);
                break;
            default:
                eventDispatcher.lambda$disabled$8(decoderCounters);
                break;
        }
    }
}
