package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uh0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17017a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f17018b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DecoderCounters f17019c;

    public /* synthetic */ uh0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters, int i) {
        this.f17017a = i;
        this.f17018b = eventTime;
        this.f17019c = decoderCounters;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f17017a) {
            case 0:
                ((AnalyticsListener) obj).onAudioEnabled(this.f17018b, this.f17019c);
                break;
            case 1:
                ((AnalyticsListener) obj).onAudioDisabled(this.f17018b, this.f17019c);
                break;
            case 2:
                ((AnalyticsListener) obj).onVideoDisabled(this.f17018b, this.f17019c);
                break;
            default:
                ((AnalyticsListener) obj).onVideoEnabled(this.f17018b, this.f17019c);
                break;
        }
    }
}
