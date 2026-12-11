package p000;

import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class di0 implements ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LoadEventInfo f3701a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaLoadData f3702b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ IOException f3703c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f3704d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f3705e;

    public /* synthetic */ di0(Object obj, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        this.f3705e = obj;
        this.f3701a = loadEventInfo;
        this.f3702b = mediaLoadData;
        this.f3703c = iOException;
        this.f3704d = z;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((MediaSourceEventListener.EventDispatcher) this.f3705e).lambda$loadError$3(this.f3701a, this.f3702b, this.f3703c, this.f3704d, (MediaSourceEventListener) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onLoadError((AnalyticsListener.EventTime) this.f3705e, this.f3701a, this.f3702b, this.f3703c, this.f3704d);
    }
}
