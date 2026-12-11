package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ci0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2269a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f2270b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Exception f2271c;

    public /* synthetic */ ci0(AnalyticsListener.EventTime eventTime, Exception exc, int i) {
        this.f2269a = i;
        this.f2270b = eventTime;
        this.f2271c = exc;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f2269a) {
            case 0:
                ((AnalyticsListener) obj).onVideoCodecError(this.f2270b, this.f2271c);
                break;
            case 1:
                ((AnalyticsListener) obj).onDrmSessionManagerError(this.f2270b, this.f2271c);
                break;
            case 2:
                ((AnalyticsListener) obj).onAudioCodecError(this.f2270b, this.f2271c);
                break;
            default:
                ((AnalyticsListener) obj).onAudioSinkError(this.f2270b, this.f2271c);
                break;
        }
    }
}
