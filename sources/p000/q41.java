package p000;

import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.image.FlutterImageDecoder;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q41 implements FlutterImageDecoder.HeaderListener, SimpleBasePlayer.PositionSupplier, SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f13835a;

    public /* synthetic */ q41(long j) {
        this.f13835a = j;
    }

    @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
    public long get() {
        return SimpleBasePlayer.PositionSupplier.lambda$getConstant$0(this.f13835a);
    }

    @Override // io.flutter.embedding.engine.image.FlutterImageDecoder.HeaderListener
    public void onImageHeader(int i, int i2) {
        FlutterJNI.nativeImageHeaderCallback(this.f13835a, i, i2);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction
    public boolean shouldEvictSample(Deque deque) {
        return SlidingWeightedAverageBandwidthStatistic.lambda$getMaxCountEvictionFunction$0(this.f13835a, deque);
    }
}
