package androidx.media3.exoplayer;

import p000.x91;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0212g0 implements x91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f747a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f748b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f749c;

    public /* synthetic */ C0212g0(Object obj, int i, int i2) {
        this.f747a = i2;
        this.f748b = obj;
        this.f749c = i;
    }

    @Override // p000.x91
    public final Object apply(Object obj) {
        int i = this.f747a;
        int i2 = this.f749c;
        Object obj2 = this.f748b;
        switch (i) {
            case 0:
                return ((StreamVolumeManager) obj2).lambda$increaseVolume$6(i2, (StreamVolumeManager.StreamVolumeState) obj);
            case 1:
                return ((StreamVolumeManager) obj2).lambda$decreaseVolume$8(i2, (StreamVolumeManager.StreamVolumeState) obj);
            case 2:
                return ((StreamVolumeManager) obj2).lambda$setStreamType$2(i2, (StreamVolumeManager.StreamVolumeState) obj);
            default:
                return ((ExoPlayerImpl) obj2).lambda$setAudioSessionId$14(i2, (Integer) obj);
        }
    }
}
