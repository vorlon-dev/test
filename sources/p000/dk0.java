package p000;

import android.os.Handler;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.BackgroundThreadStateHandler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dk0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3752b;

    public /* synthetic */ dk0(Object obj, int i) {
        this.f3751a = i;
        this.f3752b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.f3751a;
        Object obj = this.f3752b;
        switch (i) {
            case 0:
                ((BackgroundThreadStateHandler) obj).runInBackground(runnable);
                break;
            case 1:
                ((Handler) obj).post(runnable);
                break;
            default:
                ((SimpleBasePlayer) obj).postOrRunOnApplicationHandler(runnable);
                break;
        }
    }
}
