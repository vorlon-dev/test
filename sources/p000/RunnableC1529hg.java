package p000;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: renamed from: hg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1529hg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6593a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f6594b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6595c;

    public /* synthetic */ RunnableC1529hg(Object obj, long j, int i) {
        this.f6593a = i;
        this.f6595c = obj;
        this.f6594b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6593a;
        long j = this.f6594b;
        Object obj = this.f6595c;
        switch (i) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) obj).lambda$positionAdvancing$3(j);
                break;
            default:
                ((PreloadMediaSource) obj).lambda$preload$0(j);
                break;
        }
    }
}
