package p000;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class do3 implements ThreadFactory {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ do3 f3825b = new do3(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3826a;

    public /* synthetic */ do3(int i) {
        this.f3826a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f3826a) {
            case 0:
                return new co3(runnable);
            default:
                Object obj = ay5.f1212j;
                return new Thread(runnable, "ProcessStablePhenotypeFlag");
        }
    }
}
