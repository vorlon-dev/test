package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.exoplayer.l */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0245l implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f796a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f797b;

    public /* synthetic */ C0245l(long j, int i) {
        this.f796a = i;
        this.f797b = j;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f796a) {
            case 0:
                ((Player.Listener) obj).onSeekBackIncrementChanged(this.f797b);
                break;
            case 1:
                ((Player.Listener) obj).onMaxSeekToPreviousPositionChanged(this.f797b);
                break;
            default:
                ((Player.Listener) obj).onSeekForwardIncrementChanged(this.f797b);
                break;
        }
    }
}
