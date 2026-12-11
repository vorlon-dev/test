package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ei0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4416a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f4417b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f4418c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f4419d;

    public /* synthetic */ ei0(AnalyticsListener.EventTime eventTime, int i, boolean z) {
        this.f4416a = 1;
        this.f4417b = eventTime;
        this.f4418c = i;
        this.f4419d = z;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f4416a) {
            case 0:
                ((AnalyticsListener) obj).onPlayerStateChanged(this.f4417b, this.f4419d, this.f4418c);
                break;
            case 1:
                ((AnalyticsListener) obj).onDeviceVolumeChanged(this.f4417b, this.f4418c, this.f4419d);
                break;
            default:
                ((AnalyticsListener) obj).onPlayWhenReadyChanged(this.f4417b, this.f4419d, this.f4418c);
                break;
        }
    }

    public /* synthetic */ ei0(AnalyticsListener.EventTime eventTime, int i, int i2, boolean z) {
        this.f4416a = i2;
        this.f4417b = eventTime;
        this.f4419d = z;
        this.f4418c = i;
    }
}
