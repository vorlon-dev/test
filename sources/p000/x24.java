package p000;

import androidx.media3.common.SimpleBasePlayer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x24 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18678a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SimpleBasePlayer.State f18679b;

    public /* synthetic */ x24(SimpleBasePlayer.State state, int i) {
        this.f18678a = i;
        this.f18679b = state;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f18678a;
        SimpleBasePlayer.State state = this.f18679b;
        switch (i) {
            case 0:
                return SimpleBasePlayer.lambda$unmute$18(state);
            case 1:
                return SimpleBasePlayer.lambda$mute$17(state);
            case 2:
                return SimpleBasePlayer.lambda$setVideoSurface$19(state);
            case 3:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$27(state);
            case 4:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$28(state);
            case 5:
                return SimpleBasePlayer.lambda$release$13(state);
            case 6:
                return SimpleBasePlayer.lambda$clearVideoOutput$23(state);
            case 7:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$26(state);
            case 8:
                return SimpleBasePlayer.lambda$prepare$7(state);
            default:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$29(state);
        }
    }
}
