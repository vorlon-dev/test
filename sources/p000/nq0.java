package p000;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nq0 extends vx5 {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C1560i8 f11302n;

    public nq0(C1560i8 c1560i8) {
        this.f11302n = c1560i8;
    }

    @Override // p000.vx5
    /* JADX INFO: renamed from: j */
    public final void mo7810j(Throwable th) {
        ((qq0) this.f11302n.f7035a).m9319d(th);
    }

    @Override // p000.vx5
    /* JADX INFO: renamed from: k */
    public final void mo7811k(lb4 lb4Var) {
        C1560i8 c1560i8 = this.f11302n;
        c1560i8.f7037c = lb4Var;
        lb4 lb4Var2 = (lb4) c1560i8.f7037c;
        qq0 qq0Var = (qq0) c1560i8.f7035a;
        c1560i8.f7036b = new lx4(lb4Var2, qq0Var.f14326g, qq0Var.f14328i, Build.VERSION.SDK_INT >= 34 ? vq0.m10710a() : g36.m4021g());
        qq0 qq0Var2 = (qq0) c1560i8.f7035a;
        ArrayList arrayList = new ArrayList();
        qq0Var2.f14320a.writeLock().lock();
        try {
            qq0Var2.f14322c = 1;
            arrayList.addAll(qq0Var2.f14321b);
            qq0Var2.f14321b.clear();
            qq0Var2.f14320a.writeLock().unlock();
            qq0Var2.f14323d.post(new RunnableC2350j2(arrayList, qq0Var2.f14322c, (Throwable) null));
        } catch (Throwable th) {
            qq0Var2.f14320a.writeLock().unlock();
            throw th;
        }
    }
}
