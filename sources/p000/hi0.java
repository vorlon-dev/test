package p000;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hi0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6622a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f6623b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlaybackException f6624c;

    public /* synthetic */ hi0(AnalyticsListener.EventTime eventTime, PlaybackException playbackException, int i) {
        this.f6622a = i;
        this.f6623b = eventTime;
        this.f6624c = playbackException;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f6622a) {
            case 0:
                ((AnalyticsListener) obj).onPlayerErrorChanged(this.f6623b, this.f6624c);
                break;
            default:
                ((AnalyticsListener) obj).onPlayerError(this.f6623b, this.f6624c);
                break;
        }
    }
}
