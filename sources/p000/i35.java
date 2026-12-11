package p000;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i35 {

    /* JADX INFO: renamed from: a */
    public static final ExecutorService f6947a;

    static {
        b13 b13Var = new b13();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), b13Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f6947a = Executors.unconfigurableExecutorService(threadPoolExecutor);
    }
}
