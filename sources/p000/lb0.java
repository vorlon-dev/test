package p000;

import android.os.Bundle;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lb0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f9763a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ mb0 f9764b;

    public lb0(mb0 mb0Var, long j) {
        this.f9764b = mb0Var;
        this.f9763a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle = new Bundle();
        bundle.putInt(Constants.FATAL, 1);
        bundle.putLong(Constants.TIMESTAMP, this.f9763a);
        this.f9764b.f10449k.mo4444m(bundle);
        return null;
    }
}
