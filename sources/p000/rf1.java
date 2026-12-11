package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rf1 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14726a;

    /* JADX INFO: renamed from: b */
    public final Object f14727b;

    public rf1(Looper looper) {
        this.f14726a = 0;
        this.f14727b = new pm2(looper, 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.f14726a;
        Object obj = this.f14727b;
        switch (i) {
            case 0:
                ((pm2) obj).post(runnable);
                break;
            case 1:
                ((Executor) obj).execute(new ss3(0, runnable));
                break;
            case 2:
                ((Handler) ((jf4) obj).f8404c).post(runnable);
                break;
            default:
                au5 au5Var = ((gu5) ((zx5) obj).f19021a).f6171v;
                gu5.m4323m(au5Var);
                au5Var.m1249X(runnable);
                break;
        }
    }

    public /* synthetic */ rf1(Object obj, int i) {
        this.f14726a = i;
        this.f14727b = obj;
    }
}
