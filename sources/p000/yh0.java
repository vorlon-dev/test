package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yh0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19673a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f19674b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19675c;

    public /* synthetic */ yh0(AnalyticsListener.EventTime eventTime, int i, int i2) {
        this.f19673a = i2;
        this.f19674b = eventTime;
        this.f19675c = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f19673a) {
            case 0:
                ((AnalyticsListener) obj).onTimelineChanged(this.f19674b, this.f19675c);
                break;
            case 1:
                ((AnalyticsListener) obj).onPlaybackSuppressionReasonChanged(this.f19674b, this.f19675c);
                break;
            case 2:
                ((AnalyticsListener) obj).onDroppedSeeksWhileScrubbing(this.f19674b, this.f19675c);
                break;
            case 3:
                ((AnalyticsListener) obj).onPlaybackStateChanged(this.f19674b, this.f19675c);
                break;
            case 4:
                DefaultAnalyticsCollector.lambda$onDrmSessionAcquired$64(this.f19674b, this.f19675c, (AnalyticsListener) obj);
                break;
            case 5:
                ((AnalyticsListener) obj).onAudioSessionIdChanged(this.f19674b, this.f19675c);
                break;
            default:
                ((AnalyticsListener) obj).onRepeatModeChanged(this.f19674b, this.f19675c);
                break;
        }
    }
}
