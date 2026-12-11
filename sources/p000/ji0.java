package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ji0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8461a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f8462b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaLoadData f8463c;

    public /* synthetic */ ji0(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData, int i) {
        this.f8461a = i;
        this.f8462b = eventTime;
        this.f8463c = mediaLoadData;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f8461a) {
            case 0:
                ((AnalyticsListener) obj).onDownstreamFormatChanged(this.f8462b, this.f8463c);
                break;
            default:
                ((AnalyticsListener) obj).onUpstreamDiscarded(this.f8462b, this.f8463c);
                break;
        }
    }
}
