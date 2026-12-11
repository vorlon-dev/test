package p000;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: renamed from: mg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2521mg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10558a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f10559b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f10560c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f10561d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f10562e;

    public /* synthetic */ RunnableC2521mg(int i, long j, long j2, Object obj, String str) {
        this.f10558a = i;
        this.f10562e = obj;
        this.f10559b = str;
        this.f10560c = j;
        this.f10561d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10558a;
        Object obj = this.f10562e;
        switch (i) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) obj).lambda$decoderInitialized$1(this.f10559b, this.f10560c, this.f10561d);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) obj).lambda$decoderInitialized$1(this.f10559b, this.f10560c, this.f10561d);
                break;
        }
    }
}
