package androidx.media3.exoplayer;

import p000.x91;

/* JADX INFO: renamed from: androidx.media3.exoplayer.j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0242j implements x91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f791a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f792b;

    public /* synthetic */ C0242j(int i, int i2) {
        this.f791a = i2;
        this.f792b = i;
    }

    @Override // p000.x91
    public final Object apply(Object obj) {
        int i = this.f791a;
        int i2 = this.f792b;
        switch (i) {
            case 0:
                return ExoPlayerImpl.lambda$setAudioSessionId$13(i2, (Integer) obj);
            case 1:
                return ExoPlayerImpl.ComponentListener.lambda$onAudioSessionIdChanged$2(i2, (Integer) obj);
            case 2:
                return ExoPlayerImpl.ComponentListener.lambda$onAudioSessionIdChanged$3(i2, (Integer) obj);
            case 3:
                return StreamVolumeManager.lambda$setVolume$3(i2, (StreamVolumeManager.StreamVolumeState) obj);
            default:
                return StreamVolumeManager.lambda$setStreamType$1(i2, (StreamVolumeManager.StreamVolumeState) obj);
        }
    }
}
