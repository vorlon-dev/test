package p000;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ky5 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9541a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ x94 f9542b;

    public /* synthetic */ ky5(x94 x94Var, int i) {
        this.f9541a = i;
        this.f9542b = x94Var;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f9541a;
        x94 x94Var = this.f9542b;
        switch (i) {
            case 0:
                Object obj = ay5.f1212j;
                return (f56) ((t63) x94Var.get()).mo4755c();
            default:
                um2 um2Var = (um2) x94Var.get();
                um2Var.getClass();
                ql4 ql4Var = new ql4(wo5.f18488c);
                return new sm2(ql4Var, um2Var.f17078b.schedule(ql4Var, 10000L, TimeUnit.MILLISECONDS));
        }
    }
}
