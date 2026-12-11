package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vh0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17690a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f17691b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f17692c;

    public /* synthetic */ vh0(AnalyticsListener.EventTime eventTime, long j, int i) {
        this.f17690a = i;
        this.f17691b = eventTime;
        this.f17692c = j;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f17690a) {
            case 0:
                ((AnalyticsListener) obj).onSeekForwardIncrementChanged(this.f17691b, this.f17692c);
                break;
            case 1:
                ((AnalyticsListener) obj).onAudioPositionAdvancing(this.f17691b, this.f17692c);
                break;
            case 2:
                ((AnalyticsListener) obj).onSeekBackIncrementChanged(this.f17691b, this.f17692c);
                break;
            default:
                ((AnalyticsListener) obj).onMaxSeekToPreviousPositionChanged(this.f17691b, this.f17692c);
                break;
        }
    }
}
