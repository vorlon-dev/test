package p000;

import androidx.media3.common.Format;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class li0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9951a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f9952b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Format f9953c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ DecoderReuseEvaluation f9954d;

    public /* synthetic */ li0(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, int i) {
        this.f9951a = i;
        this.f9952b = eventTime;
        this.f9953c = format;
        this.f9954d = decoderReuseEvaluation;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f9951a) {
            case 0:
                ((AnalyticsListener) obj).onVideoInputFormatChanged(this.f9952b, this.f9953c, this.f9954d);
                break;
            default:
                ((AnalyticsListener) obj).onAudioInputFormatChanged(this.f9952b, this.f9953c, this.f9954d);
                break;
        }
    }
}
