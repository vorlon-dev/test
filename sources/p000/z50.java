package p000;

import androidx.media3.common.util.Util;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z50 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20318a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f20319b;

    public /* synthetic */ z50(String str, int i) {
        this.f20318a = i;
        this.f20319b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.f20318a;
        String str = this.f20319b;
        switch (i) {
            case 0:
                Thread thread = new Thread(runnable, str);
                thread.setPriority(10);
                return thread;
            case 1:
                return Util.lambda$newSingleThreadExecutor$3(str, runnable);
            default:
                return Util.lambda$newSingleThreadScheduledExecutor$4(str, runnable);
        }
    }
}
