package p000;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oi0 implements ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11840b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f11841c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f11842d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f11843e;

    public /* synthetic */ oi0(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        this.f11839a = 0;
        this.f11840b = eventTime;
        this.f11841c = i;
        this.f11842d = positionInfo;
        this.f11843e = positionInfo2;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((MediaSourceEventListener.EventDispatcher) this.f11840b).lambda$loadStarted$0((LoadEventInfo) this.f11842d, (MediaLoadData) this.f11843e, this.f11841c, (MediaSourceEventListener) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f11839a) {
            case 0:
                DefaultAnalyticsCollector.lambda$onPositionDiscontinuity$46((AnalyticsListener.EventTime) this.f11840b, this.f11841c, (Player.PositionInfo) this.f11842d, (Player.PositionInfo) this.f11843e, (AnalyticsListener) obj);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onLoadStarted$26((AnalyticsListener.EventTime) this.f11840b, (LoadEventInfo) this.f11842d, (MediaLoadData) this.f11843e, this.f11841c, (AnalyticsListener) obj);
                break;
        }
    }

    public /* synthetic */ oi0(Object obj, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i, int i2) {
        this.f11839a = i2;
        this.f11840b = obj;
        this.f11842d = loadEventInfo;
        this.f11843e = mediaLoadData;
        this.f11841c = i;
    }
}
