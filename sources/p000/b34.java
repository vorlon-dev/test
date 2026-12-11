package p000;

import androidx.media3.common.SimpleBasePlayer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b34 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1285a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SimpleBasePlayer.State f1286b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1287c;

    public /* synthetic */ b34(SimpleBasePlayer.State state, int i, int i2) {
        this.f1285a = i2;
        this.f1286b = state;
        this.f1287c = i;
    }

    @Override // p000.x94
    public final Object get() {
        switch (this.f1285a) {
            case 0:
                return SimpleBasePlayer.lambda$setDeviceVolume$24(this.f1286b, this.f1287c);
            case 1:
                return SimpleBasePlayer.lambda$setDeviceVolume$25(this.f1286b, this.f1287c);
            default:
                return SimpleBasePlayer.lambda$setRepeatMode$8(this.f1286b, this.f1287c);
        }
    }
}
