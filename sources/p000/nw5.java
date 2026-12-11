package p000;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nw5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11429a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f11430b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ zx5 f11431c;

    public nw5(zx5 zx5Var, long j, int i) {
        this.f11429a = i;
        switch (i) {
            case 1:
                this.f11430b = j;
                this.f11431c = zx5Var;
                break;
            default:
                this.f11430b = j;
                Objects.requireNonNull(zx5Var);
                this.f11431c = zx5Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11429a;
        long j = this.f11430b;
        zx5 zx5Var = this.f11431c;
        switch (i) {
            case 0:
                gu5 gu5Var = (gu5) zx5Var.f19021a;
                bt5 bt5Var = gu5Var.f6169e;
                gu5.m4321k(bt5Var);
                bt5Var.f1752z.m11091b(j);
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3243B.m12036b(Long.valueOf(j), "Session timeout duration set");
                break;
            default:
                zx5Var.mo1242N();
                zx5Var.m11056P();
                gu5 gu5Var2 = (gu5) zx5Var.f19021a;
                cs5 cs5Var2 = gu5Var2.f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3243B.m12035a("Resetting analytics data (FE)");
                f26 f26Var = gu5Var2.f6172w;
                gu5.m4322l(f26Var);
                f26Var.mo1242N();
                d26 d26Var = f26Var.f4751f;
                d26Var.f3410c.m11326c();
                ((gu5) d26Var.f3411d.f19021a).f6175z.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                d26Var.f3408a = jElapsedRealtime;
                d26Var.f3409b = jElapsedRealtime;
                gu5Var2.m4333r().m6578T();
                boolean z = !gu5Var2.m4325f();
                bt5 bt5Var2 = gu5Var2.f6169e;
                gu5.m4321k(bt5Var2);
                bt5Var2.f1747f.m11091b(j);
                gu5 gu5Var3 = (gu5) bt5Var2.f19021a;
                bt5 bt5Var3 = gu5Var3.f6169e;
                gu5.m4321k(bt5Var3);
                if (!TextUtils.isEmpty(bt5Var3.f1740K.m10237i())) {
                    bt5Var2.f1740K.m10238j(null);
                }
                bt5Var2.f1734E.m11091b(0L);
                bt5Var2.f1735F.m11091b(0L);
                if (!gu5Var3.f6168d.m3633c0()) {
                    bt5Var2.m1644W(z);
                }
                bt5Var2.f1741L.m10238j(null);
                bt5Var2.f1742M.m11091b(0L);
                bt5Var2.f1743N.m1683B(null);
                a16 a16VarM4331p = gu5Var2.m4331p();
                a16VarM4331p.mo1242N();
                a16VarM4331p.m11056P();
                t56 t56VarM106e0 = a16VarM4331p.m106e0(false);
                a16VarM4331p.m102a0();
                ((gu5) a16VarM4331p.f19021a).m4330o().m8933S();
                a16VarM4331p.m104c0(new lz5(a16VarM4331p, t56VarM106e0, 0));
                gu5.m4322l(f26Var);
                f26Var.f4750e.m10574b();
                zx5Var.f20818G = z;
                gu5Var2.m4331p().m94S(new AtomicReference());
                break;
        }
    }
}
