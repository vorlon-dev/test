package p000;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mi0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10617a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f10618b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AudioSink.AudioTrackConfig f10619c;

    public /* synthetic */ mi0(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig, int i) {
        this.f10617a = i;
        this.f10618b = eventTime;
        this.f10619c = audioTrackConfig;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f10617a) {
            case 0:
                ((AnalyticsListener) obj).onAudioTrackInitialized(this.f10618b, this.f10619c);
                break;
            default:
                ((AnalyticsListener) obj).onAudioTrackReleased(this.f10618b, this.f10619c);
                break;
        }
    }
}
