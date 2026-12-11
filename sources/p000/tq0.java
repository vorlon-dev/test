package p000;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tq0 implements pq0 {

    /* JADX INFO: renamed from: a */
    public final Context f16331a;

    public tq0(Context context, int i) {
        switch (i) {
            case 1:
                new ConcurrentHashMap();
                im4.m4974D(context != null, "Context cannot be null", new Object[0]);
                this.f16331a = context.getApplicationContext();
                break;
            default:
                this.f16331a = context.getApplicationContext();
                break;
        }
    }

    @Override // p000.pq0
    /* JADX INFO: renamed from: a */
    public void mo4047a(vx5 vx5Var) {
        z50 z50Var = new z50("EmojiCompatInitializer", 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), z50Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0473bd(this, vx5Var, threadPoolExecutor, 12));
    }
}
