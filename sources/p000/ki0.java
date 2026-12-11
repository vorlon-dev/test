package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ki0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9246a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f9247b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ LoadEventInfo f9248c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaLoadData f9249d;

    public /* synthetic */ ki0(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i) {
        this.f9246a = i;
        this.f9247b = eventTime;
        this.f9248c = loadEventInfo;
        this.f9249d = mediaLoadData;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f9246a) {
            case 0:
                ((AnalyticsListener) obj).onLoadCanceled(this.f9247b, this.f9248c, this.f9249d);
                break;
            default:
                ((AnalyticsListener) obj).onLoadCompleted(this.f9247b, this.f9248c, this.f9249d);
                break;
        }
    }
}
