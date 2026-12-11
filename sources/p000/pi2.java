package p000;

import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pi2 implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13463a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f13464b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LoadEventInfo f13465c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaLoadData f13466d;

    public /* synthetic */ pi2(MediaSourceEventListener.EventDispatcher eventDispatcher, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        this.f13463a = i;
        this.f13464b = eventDispatcher;
        this.f13465c = loadEventInfo;
        this.f13466d = mediaLoadData;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        int i = this.f13463a;
        MediaLoadData mediaLoadData = this.f13466d;
        LoadEventInfo loadEventInfo = this.f13465c;
        MediaSourceEventListener.EventDispatcher eventDispatcher = this.f13464b;
        MediaSourceEventListener mediaSourceEventListener = (MediaSourceEventListener) obj;
        switch (i) {
            case 0:
                eventDispatcher.lambda$loadCompleted$1(loadEventInfo, mediaLoadData, mediaSourceEventListener);
                break;
            default:
                eventDispatcher.lambda$loadCanceled$2(loadEventInfo, mediaLoadData, mediaSourceEventListener);
                break;
        }
    }
}
