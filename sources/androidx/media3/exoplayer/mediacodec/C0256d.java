package androidx.media3.exoplayer.mediacodec;

/* JADX INFO: renamed from: androidx.media3.exoplayer.mediacodec.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0256d implements MediaCodecUtil.ScoreProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f805a;

    public /* synthetic */ C0256d(int i) {
        this.f805a = i;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
    public final int getScore(Object obj) {
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
        switch (this.f805a) {
            case 0:
                return MediaCodecUtil.lambda$getDecoderInfosSortedBySoftwareOnly$2(mediaCodecInfo);
            default:
                return MediaCodecUtil.lambda$applyWorkarounds$3(mediaCodecInfo);
        }
    }
}
