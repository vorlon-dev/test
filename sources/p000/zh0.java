package p000;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zh0 implements ListenerSet.Event, ab4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20522a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20523b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20524c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f20525d;

    public /* synthetic */ zh0(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        this.f20522a = 1;
        this.f20523b = i;
        this.f20524c = positionInfo;
        this.f20525d = positionInfo2;
    }

    @Override // p000.ab4
    /* JADX INFO: renamed from: a */
    public Object mo311a() {
        C2527ml c2527ml = (C2527ml) this.f20524c;
        ((lx4) c2527ml.f10672c).m7334M((C1393em) this.f20525d, this.f20523b + 1, false);
        return null;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f20522a) {
            case 0:
                ((AnalyticsListener) obj).onMediaItemTransition((AnalyticsListener.EventTime) this.f20524c, (MediaItem) this.f20525d, this.f20523b);
                break;
            default:
                SimpleBasePlayer.lambda$updateStateAndInformListeners$35(this.f20523b, (Player.PositionInfo) this.f20524c, (Player.PositionInfo) this.f20525d, (Player.Listener) obj);
                break;
        }
    }

    public /* synthetic */ zh0(Object obj, int i, int i2, Object obj2) {
        this.f20522a = i2;
        this.f20524c = obj;
        this.f20525d = obj2;
        this.f20523b = i;
    }
}
