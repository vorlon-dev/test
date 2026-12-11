package p000;

import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: renamed from: fg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1438fg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4987a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f4988b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DecoderCounters f4989c;

    public /* synthetic */ RunnableC1438fg(AudioRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters, int i) {
        this.f4987a = i;
        this.f4988b = eventDispatcher;
        this.f4989c = decoderCounters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4987a;
        DecoderCounters decoderCounters = this.f4989c;
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.f4988b;
        switch (i) {
            case 0:
                eventDispatcher.lambda$enabled$0(decoderCounters);
                break;
            default:
                eventDispatcher.lambda$disabled$6(decoderCounters);
                break;
        }
    }
}
