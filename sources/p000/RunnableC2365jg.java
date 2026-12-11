package p000;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: renamed from: jg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2365jg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8416a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f8417b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AudioSink.AudioTrackConfig f8418c;

    public /* synthetic */ RunnableC2365jg(AudioRendererEventListener.EventDispatcher eventDispatcher, AudioSink.AudioTrackConfig audioTrackConfig, int i) {
        this.f8416a = i;
        this.f8417b = eventDispatcher;
        this.f8418c = audioTrackConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8416a;
        AudioSink.AudioTrackConfig audioTrackConfig = this.f8418c;
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.f8417b;
        switch (i) {
            case 0:
                eventDispatcher.lambda$audioTrackInitialized$10(audioTrackConfig);
                break;
            default:
                eventDispatcher.lambda$audioTrackReleased$11(audioTrackConfig);
                break;
        }
    }
}
