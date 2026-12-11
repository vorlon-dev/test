package p000;

import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.exoplayer.upstream.experimental.ExperimentalBandwidthMeter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ri0 implements NetworkTypeObserver.Listener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14777a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14778b;

    public /* synthetic */ ri0(Object obj, int i) {
        this.f14777a = i;
        this.f14778b = obj;
    }

    @Override // androidx.media3.common.util.NetworkTypeObserver.Listener
    public final void onNetworkTypeChanged(int i) throws Throwable {
        int i2 = this.f14777a;
        Object obj = this.f14778b;
        switch (i2) {
            case 0:
                ((DefaultBandwidthMeter) obj).onNetworkTypeChanged(i);
                break;
            default:
                ((ExperimentalBandwidthMeter) obj).onNetworkTypeChanged(i);
                break;
        }
    }
}
