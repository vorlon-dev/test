package p000;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: renamed from: kg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2413kg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9186a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f9187b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Exception f9188c;

    public /* synthetic */ RunnableC2413kg(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc, int i) {
        this.f9186a = i;
        this.f9187b = eventDispatcher;
        this.f9188c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f9186a;
        Exception exc = this.f9188c;
        AudioRendererEventListener.EventDispatcher eventDispatcher = this.f9187b;
        switch (i) {
            case 0:
                eventDispatcher.lambda$audioCodecError$9(exc);
                break;
            default:
                eventDispatcher.lambda$audioSinkError$8(exc);
                break;
        }
    }
}
