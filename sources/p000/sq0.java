package p000;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sq0 extends vx5 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ vx5 f15632n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ThreadPoolExecutor f15633o;

    public sq0(vx5 vx5Var, ThreadPoolExecutor threadPoolExecutor) {
        this.f15632n = vx5Var;
        this.f15633o = threadPoolExecutor;
    }

    @Override // p000.vx5
    /* JADX INFO: renamed from: j */
    public final void mo7810j(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f15633o;
        try {
            this.f15632n.mo7810j(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p000.vx5
    /* JADX INFO: renamed from: k */
    public final void mo7811k(lb4 lb4Var) {
        ThreadPoolExecutor threadPoolExecutor = this.f15633o;
        try {
            this.f15632n.mo7811k(lb4Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
