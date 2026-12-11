package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.preload.PreloadException;
import androidx.media3.exoplayer.source.preload.PreloadManagerListener;

/* JADX INFO: renamed from: fo */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1448fo implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5150a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreloadException f5151b;

    public /* synthetic */ C1448fo(PreloadException preloadException, int i) {
        this.f5150a = i;
        this.f5151b = preloadException;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i = this.f5150a;
        PreloadException preloadException = this.f5151b;
        PreloadManagerListener preloadManagerListener = (PreloadManagerListener) obj;
        switch (i) {
            case 0:
                preloadManagerListener.onError(preloadException);
                break;
            default:
                preloadManagerListener.onError(preloadException);
                break;
        }
    }
}
