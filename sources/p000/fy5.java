package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fy5 implements x94 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5462a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5463b;

    public /* synthetic */ fy5(Object obj, int i) {
        this.f5462a = i;
        this.f5463b = obj;
    }

    @Override // p000.x94
    public final Object get() {
        int i = this.f5462a;
        Object obj = this.f5463b;
        switch (i) {
            case 0:
                Object obj2 = ay5.f1212j;
                return new l66((ArrayList) obj);
            default:
                y56 y56Var = (y56) obj;
                um2 um2Var = (um2) y56Var.f19434c.get();
                um2Var.getClass();
                uz5 uz5Var = (uz5) y56Var.f19433b.get();
                uz5Var.getClass();
                tw5 tw5Var = uz5Var.f17378a;
                nc4 nc4VarM7717b = nc4.m7717b();
                nc4VarM7717b.f11100d = new m75(tw5Var, 10);
                nc4VarM7717b.f11097a = new sw0[]{im4.f7317h};
                nc4VarM7717b.f11098b = false;
                C2502m c2502mM10542b = uz5.m10542b(tw5Var.m1432b(0, nc4VarM7717b.m7718a()));
                wc5 wc5Var = wc5.f18230e;
                int i2 = AbstractRunnableC2584o.f11495A;
                C2544n c2544n = new C2544n(c2502mM10542b, pz5.class, wc5Var);
                c2502mM10542b.mo2193a(c2544n, gk5.m4220x(um2Var, c2544n));
                C2547n2 c2547n2M10628f = va1.m10628f(c2544n, new eh2(y56Var, 4), um2Var);
                c2547n2M10628f.mo2193a(new k35(c2547n2M10628f, 13), um2Var);
                return c2547n2M10628f;
        }
    }
}
