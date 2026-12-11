package p000;

import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.source.SingleSampleMediaSource;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ug3 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17009a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ x94 f17010b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Consumer f17011c;

    public /* synthetic */ ug3(x94 x94Var, Consumer consumer, int i) {
        this.f17009a = i;
        this.f17010b = x94Var;
        this.f17011c = consumer;
    }

    @Override // p000.x94
    public final Object get() {
        switch (this.f17009a) {
            case 0:
                return ProgressiveMediaSource.Factory.lambda$setDownloadExecutor$1(this.f17010b, this.f17011c);
            default:
                return SingleSampleMediaSource.Factory.lambda$setDownloadExecutor$0(this.f17010b, this.f17011c);
        }
    }
}
