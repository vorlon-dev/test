package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bf0 {

    /* JADX INFO: renamed from: a */
    public Context f1496a;

    /* JADX INFO: renamed from: a */
    public cf0 m1443a() {
        Context context = this.f1496a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        cf0 cf0Var = new cf0();
        cf0Var.f2218a = fo0.m3706a(q65.f13903a);
        gr3 gr3Var = new gr3(context, 14);
        cf0Var.f2219b = gr3Var;
        cf0Var.f2220c = fo0.m3706a(new se3(10, gr3Var, new kl5(gr3Var, 7)));
        gr3 gr3Var2 = cf0Var.f2219b;
        cf0Var.f2221d = new gr3(gr3Var2, 20);
        th3 th3VarM3706a = fo0.m3706a(new bm0(cf0Var.f2221d, fo0.m3706a(new kd1(gr3Var2, 10)), 15, false));
        cf0Var.f2222e = th3VarM3706a;
        jc4 jc4Var = new jc4(26);
        gr3 gr3Var3 = cf0Var.f2219b;
        lx4 lx4Var = new lx4(gr3Var3, th3VarM3706a, jc4Var, 26);
        th3 th3Var = cf0Var.f2218a;
        th3 th3Var2 = cf0Var.f2220c;
        cf0Var.f2223f = fo0.m3706a(new jf4(new w92(th3Var, th3Var2, lx4Var, th3VarM3706a, th3VarM3706a, 1), new kz0(gr3Var3, th3Var2, th3VarM3706a, lx4Var, th3Var, th3VarM3706a, th3VarM3706a), new lb4(th3Var, th3VarM3706a, lx4Var, th3VarM3706a, 11), 2));
        return cf0Var;
    }
}
