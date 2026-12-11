package androidx.media3.exoplayer;

import p000.x91;

/* JADX INFO: renamed from: androidx.media3.exoplayer.e0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0208e0 implements x91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f741a;

    public /* synthetic */ C0208e0(int i) {
        this.f741a = i;
    }

    @Override // p000.x91
    public final Object apply(Object obj) {
        StreamVolumeManager.StreamVolumeState streamVolumeState = (StreamVolumeManager.StreamVolumeState) obj;
        switch (this.f741a) {
            case 0:
                return StreamVolumeManager.lambda$release$11(streamVolumeState);
            case 1:
                return StreamVolumeManager.lambda$increaseVolume$5(streamVolumeState);
            default:
                return StreamVolumeManager.lambda$decreaseVolume$7(streamVolumeState);
        }
    }
}
