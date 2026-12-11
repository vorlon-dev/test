package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0211g implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f746b;

    public /* synthetic */ C0211g(boolean z, int i) {
        this.f745a = i;
        this.f746b = z;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i = this.f745a;
        boolean z = this.f746b;
        Player.Listener listener = (Player.Listener) obj;
        switch (i) {
            case 0:
                listener.onSkipSilenceEnabledChanged(z);
                break;
            case 1:
                listener.onShuffleModeEnabledChanged(z);
                break;
            default:
                listener.onSkipSilenceEnabledChanged(z);
                break;
        }
    }
}
