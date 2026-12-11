package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wm0 implements Executor {

    /* JADX INFO: renamed from: b */
    public static final wm0 f18453b = new wm0(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ wm0 f18454c = new wm0(3);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ wm0 f18455d = new wm0(4);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ wm0 f18456e = new wm0(5);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18457a;

    public /* synthetic */ wm0(int i) {
        this.f18457a = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f18457a) {
            case 0:
                runnable.run();
                break;
            case 1:
                new Thread(runnable).start();
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                runnable.run();
                break;
            case 4:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
