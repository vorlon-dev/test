package okhttp3.internal.platform;

import android.content.Context;
import java.util.List;
import p000.mr0;
import p000.uw1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PlatformInitializer implements uw1 {
    @Override // p000.uw1
    /* JADX INFO: renamed from: a */
    public final List mo527a() {
        return mr0.f10746a;
    }

    @Override // p000.uw1
    /* JADX INFO: renamed from: b */
    public final Object mo528b(Context context) {
        context.getClass();
        Platform.Companion.getClass();
        Object obj = Platform.f12639a;
        ContextAwarePlatform contextAwarePlatform = obj != null ? (ContextAwarePlatform) obj : null;
        if (contextAwarePlatform != null) {
            contextAwarePlatform.mo8488b(context);
        }
        return Platform.f12639a;
    }
}
