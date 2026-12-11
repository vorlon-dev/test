package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import androidx.media3.common.Format;

/* JADX INFO: renamed from: androidx.media3.exoplayer.mediacodec.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0257e implements MediaCodecUtil.ScoreProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f806a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f807b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Format f808c;

    public /* synthetic */ C0257e(Context context, Format format, int i) {
        this.f806a = i;
        this.f807b = context;
        this.f808c = format;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
    public final int getScore(Object obj) {
        switch (this.f806a) {
            case 0:
                return MediaCodecUtil.lambda$getDecoderInfosSortedByFullFormatSupport$1(this.f807b, this.f808c, (MediaCodecInfo) obj);
            default:
                return MediaCodecUtil.lambda$getDecoderInfosSortedByFormatSupport$0(this.f807b, this.f808c, (MediaCodecInfo) obj);
        }
    }
}
