package p000;

import androidx.media3.common.SimpleBasePlayer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z24 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20234a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SimpleBasePlayer.State f20235b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f20236c;

    public /* synthetic */ z24(SimpleBasePlayer.State state, boolean z, int i) {
        this.f20234a = i;
        this.f20235b = state;
        this.f20236c = z;
    }

    @Override // p000.x94
    public final Object get() {
        switch (this.f20234a) {
            case 0:
                return SimpleBasePlayer.lambda$setPlayWhenReady$1(this.f20235b, this.f20236c);
            case 1:
                return SimpleBasePlayer.lambda$setShuffleModeEnabled$9(this.f20235b, this.f20236c);
            case 2:
                return SimpleBasePlayer.lambda$setDeviceMuted$30(this.f20235b, this.f20236c);
            default:
                return SimpleBasePlayer.lambda$setDeviceMuted$31(this.f20235b, this.f20236c);
        }
    }
}
