package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0173a0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f699a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f700b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Pair f701c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ LoadEventInfo f702d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ MediaLoadData f703e;

    public /* synthetic */ RunnableC0173a0(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        this.f699a = i;
        this.f700b = forwardingEventListener;
        this.f701c = pair;
        this.f702d = loadEventInfo;
        this.f703e = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f699a;
        MediaLoadData mediaLoadData = this.f703e;
        LoadEventInfo loadEventInfo = this.f702d;
        Pair pair = this.f701c;
        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f700b;
        switch (i) {
            case 0:
                forwardingEventListener.lambda$onLoadCanceled$2(pair, loadEventInfo, mediaLoadData);
                break;
            default:
                forwardingEventListener.lambda$onLoadCompleted$1(pair, loadEventInfo, mediaLoadData);
                break;
        }
    }
}
