package p000;

import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.p003ts.TsExtractor;
import androidx.media3.extractor.text.SubtitleParser;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s81 implements ExtractorsFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15241a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SubtitleParser.Factory f15242b;

    public /* synthetic */ s81(SubtitleParser.Factory factory, int i) {
        this.f15241a = i;
        this.f15242b = factory;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        int i = this.f15241a;
        SubtitleParser.Factory factory = this.f15242b;
        switch (i) {
            case 0:
                return FragmentedMp4Extractor.lambda$newFactory$0(factory);
            case 1:
                return MatroskaExtractor.lambda$newFactory$0(factory);
            case 2:
                return Mp4Extractor.lambda$newFactory$0(factory);
            default:
                return TsExtractor.lambda$newFactory$0(factory);
        }
    }
}
