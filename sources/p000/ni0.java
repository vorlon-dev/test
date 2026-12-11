package p000;

import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ni0 implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11167a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsListener.EventTime f11168b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaMetadata f11169c;

    public /* synthetic */ ni0(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata, int i) {
        this.f11167a = i;
        this.f11168b = eventTime;
        this.f11169c = mediaMetadata;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f11167a) {
            case 0:
                ((AnalyticsListener) obj).onPlaylistMetadataChanged(this.f11168b, this.f11169c);
                break;
            default:
                ((AnalyticsListener) obj).onMediaMetadataChanged(this.f11168b, this.f11169c);
                break;
        }
    }
}
