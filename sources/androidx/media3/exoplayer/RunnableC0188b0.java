package androidx.media3.exoplayer;

import android.util.Pair;

/* JADX INFO: renamed from: androidx.media3.exoplayer.b0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0188b0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f711a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f712b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Pair f713c;

    public /* synthetic */ RunnableC0188b0(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, int i) {
        this.f711a = i;
        this.f712b = forwardingEventListener;
        this.f713c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f711a;
        Pair pair = this.f713c;
        MediaSourceList.ForwardingEventListener forwardingEventListener = this.f712b;
        switch (i) {
            case 0:
                forwardingEventListener.lambda$onDrmKeysRemoved$10(pair);
                break;
            case 1:
                forwardingEventListener.lambda$onDrmKeysRestored$9(pair);
                break;
            default:
                forwardingEventListener.lambda$onDrmSessionReleased$11(pair);
                break;
        }
    }
}
