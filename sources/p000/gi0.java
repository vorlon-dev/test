package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gi0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5929a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f5930b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f5931c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f5932d;

    public /* synthetic */ gi0(AnalyticsListener.EventTime eventTime, int i, long j) {
        this.f5930b = eventTime;
        this.f5932d = i;
        this.f5931c = j;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f5929a) {
            case 0:
                ((AnalyticsListener) obj).onDroppedVideoFrames(this.f5930b, this.f5932d, this.f5931c);
                break;
            default:
                ((AnalyticsListener) obj).onVideoFrameProcessingOffset(this.f5930b, this.f5931c, this.f5932d);
                break;
        }
    }

    public /* synthetic */ gi0(AnalyticsListener.EventTime eventTime, long j, int i) {
        this.f5930b = eventTime;
        this.f5931c = j;
        this.f5932d = i;
    }
}
