package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.exoplayer.m */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0246m implements ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f798a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f799b;

    public /* synthetic */ C0246m(int i, int i2) {
        this.f798a = i2;
        this.f799b = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i = this.f798a;
        int i2 = this.f799b;
        Player.Listener listener = (Player.Listener) obj;
        switch (i) {
            case 0:
                listener.onRepeatModeChanged(i2);
                break;
            default:
                listener.onAudioSessionIdChanged(i2);
                break;
        }
    }
}
