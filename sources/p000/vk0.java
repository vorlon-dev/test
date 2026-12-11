package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vk0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17732a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f17733b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17734c;

    public vk0(zx5 zx5Var, boolean z) {
        this.f17732a = 3;
        this.f17733b = z;
        Objects.requireNonNull(zx5Var);
        this.f17734c = zx5Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17732a) {
            case 0:
                ((ag2) this.f17734c).f288f.setMessageCompression(this.f17733b);
                break;
            case 1:
                ((gl0) this.f17734c).f5992c.mo3242b(this.f17733b);
                break;
            case 2:
                rn0 rn0Var = (rn0) ((t45) this.f17734c).f15865c;
                if (this.f17733b) {
                    rn0Var.f14909g0 = true;
                    if (rn0Var.f14906d0 > 0) {
                        p64 p64Var = rn0Var.f14908f0;
                        p64Var.f13188b = false;
                        p64Var.m8757b();
                    }
                }
                rn0Var.f14914l0 = false;
                break;
            default:
                zx5 zx5Var = (zx5) this.f17734c;
                gu5 gu5Var = (gu5) zx5Var.f19021a;
                boolean zM4325f = gu5Var.m4325f();
                boolean z = gu5Var.f6158N != null && gu5Var.f6158N.booleanValue();
                boolean z2 = this.f17733b;
                gu5Var.f6158N = Boolean.valueOf(z2);
                if (z == z2) {
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3244C.m12036b(Boolean.valueOf(z2), "Default data collection state already set to");
                }
                if (gu5Var.m4325f() != zM4325f) {
                    if (gu5Var.m4325f() != (gu5Var.f6158N != null && gu5Var.f6158N.booleanValue())) {
                        cs5 cs5Var2 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3253z.m12037c(Boolean.valueOf(z2), Boolean.valueOf(zM4325f), "Default data collection is different than actual status");
                    }
                } else {
                    cs5 cs5Var3 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3253z.m12037c(Boolean.valueOf(z2), Boolean.valueOf(zM4325f), "Default data collection is different than actual status");
                }
                zx5Var.m12109g0();
                break;
        }
    }

    public /* synthetic */ vk0(int i, Object obj, boolean z) {
        this.f17732a = i;
        this.f17734c = obj;
        this.f17733b = z;
    }
}
