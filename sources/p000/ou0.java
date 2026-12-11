package p000;

import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ou0 implements x91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12913a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AnalyticsCollector f12914b;

    public /* synthetic */ ou0(AnalyticsCollector analyticsCollector, int i) {
        this.f12913a = i;
        this.f12914b = analyticsCollector;
    }

    @Override // p000.x91
    public final Object apply(Object obj) {
        int i = this.f12913a;
        AnalyticsCollector analyticsCollector = this.f12914b;
        Clock clock = (Clock) obj;
        switch (i) {
            case 0:
                return ExoPlayer.Builder.lambda$setAnalyticsCollector$21(analyticsCollector, clock);
            default:
                return ExoPlayer.Builder.lambda$new$13(analyticsCollector, clock);
        }
    }
}
