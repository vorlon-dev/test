package p000;

import androidx.media3.datasource.DataSourceBitmapLoader;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tf0 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16069a;

    public /* synthetic */ tf0(int i) {
        this.f16069a = i;
    }

    @Override // p000.x94
    public final Object get() {
        switch (this.f16069a) {
            case 0:
                return DataSourceBitmapLoader.lambda$static$0();
            case 1:
                return DefaultPlaybackSessionManager.generateDefaultSessionId();
            case 2:
                return new DefaultLoadControl();
            default:
                throw new IllegalStateException();
        }
    }
}
