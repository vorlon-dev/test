package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: renamed from: androidx.media3.exoplayer.y */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0379y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f919a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f920b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Pair f921c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaLoadData f922d;

    public /* synthetic */ RunnableC0379y(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, MediaLoadData mediaLoadData, int i) {
        this.f919a = i;
        this.f920b = forwardingEventListener;
        this.f921c = pair;
        this.f922d = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f919a;
        MediaLoadData mediaLoadData = this.f922d;
        Pair pair = this.f921c;
        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f920b;
        switch (i) {
            case 0:
                forwardingEventListener.lambda$onUpstreamDiscarded$4(pair, mediaLoadData);
                break;
            default:
                forwardingEventListener.lambda$onDownstreamFormatChanged$5(pair, mediaLoadData);
                break;
        }
    }
}
