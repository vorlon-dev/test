package p000;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q16 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13812a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f13813b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ f26 f13814c;

    public q16(f26 f26Var, long j, int i) {
        this.f13812a = i;
        switch (i) {
            case 1:
                this.f13813b = j;
                Objects.requireNonNull(f26Var);
                this.f13814c = f26Var;
                break;
            default:
                this.f13813b = j;
                Objects.requireNonNull(f26Var);
                this.f13814c = f26Var;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a9  */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13812a;
        f26 f26Var = this.f13814c;
        switch (i) {
            case 0:
                d26 d26Var = f26Var.f4751f;
                f26Var.mo1242N();
                f26Var.m3518S();
                gu5 gu5Var = (gu5) f26Var.f19021a;
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                zr5 zr5Var = cs5Var.f3244C;
                long j = this.f13813b;
                zr5Var.m12036b(Long.valueOf(j), "Activity resumed, time");
                fh5 fh5Var = gu5Var.f6168d;
                if (fh5Var.m3630Z(null, tq5.f16374S0)) {
                    if (fh5Var.m3634d0() || f26Var.f4749d) {
                        d26Var.f3411d.mo1242N();
                        d26Var.f3410c.m11326c();
                        d26Var.f3408a = j;
                        d26Var.f3409b = j;
                    }
                } else if (fh5Var.m3634d0()) {
                    d26Var.f3411d.mo1242N();
                    d26Var.f3410c.m11326c();
                    d26Var.f3408a = j;
                    d26Var.f3409b = j;
                } else {
                    bt5 bt5Var = gu5Var.f6169e;
                    gu5.m4321k(bt5Var);
                    if (bt5Var.f1737H.m10123a()) {
                        d26Var.f3411d.mo1242N();
                        d26Var.f3410c.m11326c();
                        d26Var.f3408a = j;
                        d26Var.f3409b = j;
                    }
                }
                se3 se3Var = f26Var.f4752v;
                f26 f26Var2 = (f26) se3Var.f15405c;
                f26Var2.mo1242N();
                u16 u16Var = (u16) se3Var.f15404b;
                if (u16Var != null) {
                    f26Var2.f4748c.removeCallbacks(u16Var);
                }
                bt5 bt5Var2 = ((gu5) f26Var2.f19021a).f6169e;
                gu5.m4321k(bt5Var2);
                bt5Var2.f1737H.m10124b(false);
                f26Var2.mo1242N();
                f26Var2.f4749d = false;
                v45 v45Var = f26Var.f4750e;
                f26 f26Var3 = (f26) v45Var.f17465b;
                f26Var3.mo1242N();
                gu5 gu5Var2 = (gu5) f26Var3.f19021a;
                boolean zM4325f = gu5Var2.m4325f();
                jc4 jc4Var = gu5Var2.f6175z;
                if (zM4325f) {
                    jc4Var.getClass();
                    v45Var.m10576e(System.currentTimeMillis(), gu5Var2.f6168d.m3630Z(null, tq5.f16403e1) ? SystemClock.elapsedRealtime() : 0L);
                    break;
                }
                break;
            default:
                f26Var.mo1242N();
                f26Var.m3518S();
                gu5 gu5Var3 = (gu5) f26Var.f19021a;
                cs5 cs5Var2 = gu5Var3.f6170f;
                gu5.m4323m(cs5Var2);
                zr5 zr5Var2 = cs5Var2.f3244C;
                long j2 = this.f13813b;
                zr5Var2.m12036b(Long.valueOf(j2), "Activity paused, time");
                se3 se3Var2 = f26Var.f4752v;
                f26 f26Var4 = (f26) se3Var2.f15405c;
                ((gu5) f26Var4.f19021a).f6175z.getClass();
                u16 u16Var2 = new u16(se3Var2, System.currentTimeMillis(), j2);
                se3Var2.f15404b = u16Var2;
                f26Var4.f4748c.postDelayed(u16Var2, 2000L);
                if (gu5Var3.f6168d.m3634d0()) {
                    f26Var.f4751f.f3410c.m11326c();
                }
                break;
        }
    }
}
