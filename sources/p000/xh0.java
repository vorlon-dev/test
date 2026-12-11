package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xh0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18976a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f18977b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18978c;

    public /* synthetic */ xh0(AnalyticsListener.EventTime eventTime, String str, int i) {
        this.f18976a = i;
        this.f18977b = eventTime;
        this.f18978c = str;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f18976a) {
            case 0:
                ((AnalyticsListener) obj).onAudioDecoderReleased(this.f18977b, this.f18978c);
                break;
            default:
                ((AnalyticsListener) obj).onVideoDecoderReleased(this.f18977b, this.f18978c);
                break;
        }
    }
}
