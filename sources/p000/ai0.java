package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ai0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f338a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f339b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f340c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f341d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f342e;

    public /* synthetic */ ai0(AnalyticsListener.EventTime eventTime, int i, long j, long j2, int i2) {
        this.f338a = i2;
        this.f339b = eventTime;
        this.f340c = i;
        this.f341d = j;
        this.f342e = j2;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f338a) {
            case 0:
                ((AnalyticsListener) obj).onBandwidthEstimate(this.f339b, this.f340c, this.f341d, this.f342e);
                break;
            default:
                ((AnalyticsListener) obj).onAudioUnderrun(this.f339b, this.f340c, this.f341d, this.f342e);
                break;
        }
    }
}
