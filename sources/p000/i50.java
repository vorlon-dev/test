package p000;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i50 implements uh3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6967a;

    @Override // p000.uh3
    public final Object get() {
        switch (this.f6967a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.m2249a();
            case 2:
                x52 x52Var = ExecutorsRegistrar.f2692a;
                return new pl0(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new ve0("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f2695d.get());
            case 3:
                x52 x52Var2 = ExecutorsRegistrar.f2692a;
                return new pl0(Executors.newCachedThreadPool(new ve0("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f2695d.get());
            case 4:
                x52 x52Var3 = ExecutorsRegistrar.f2692a;
                return Executors.newSingleThreadScheduledExecutor(new ve0("Firebase Scheduler", 0, null));
            default:
                return null;
        }
    }
}
