package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fi0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5067a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f5068b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f5069c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f5070d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f5071e;

    public /* synthetic */ fi0(AnalyticsListener.EventTime eventTime, String str, long j, long j2, int i) {
        this.f5067a = i;
        this.f5068b = eventTime;
        this.f5069c = str;
        this.f5070d = j;
        this.f5071e = j2;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f5067a) {
            case 0:
                DefaultAnalyticsCollector.lambda$onAudioDecoderInitialized$4(this.f5068b, this.f5069c, this.f5070d, this.f5071e, (AnalyticsListener) obj);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onVideoDecoderInitialized$16(this.f5068b, this.f5069c, this.f5070d, this.f5071e, (AnalyticsListener) obj);
                break;
        }
    }
}
