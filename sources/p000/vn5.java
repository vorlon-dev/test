package p000;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vn5 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f17776a = 0;

    static {
        Charset.forName("UTF-8");
    }

    /* JADX INFO: renamed from: a */
    public static fe6 m10696a(zd6 zd6Var) {
        ee6 ee6VarM3605v = fe6.m3605v();
        int iM11967y = zd6Var.m11967y();
        ee6VarM3605v.m6826e();
        ((fe6) ee6VarM3605v.f9243b).zze = iM11967y;
        for (wd6 wd6Var : zd6Var.m11965A()) {
            ce6 ce6VarM3063x = de6.m3063x();
            String strM4910A = wd6Var.m10994z().m4910A();
            ce6VarM3063x.m6826e();
            de6.m3060u((de6) ce6VarM3063x.f9243b, strM4910A);
            int iM10990A = wd6Var.m10990A();
            ce6VarM3063x.m6826e();
            ((de6) ce6VarM3063x.f9243b).zzf = vc4.m10651d(iM10990A);
            int iM10991C = wd6Var.m10991C();
            ce6VarM3063x.m6826e();
            ((de6) ce6VarM3063x.f9243b).zzh = vc4.m10653f(iM10991C);
            int iM10993u = wd6Var.m10993u();
            ce6VarM3063x.m6826e();
            ((de6) ce6VarM3063x.f9243b).zzg = iM10993u;
            de6 de6Var = (de6) ce6VarM3063x.m6825d();
            ee6VarM3605v.m6826e();
            fe6.m3604u((fe6) ee6VarM3605v.f9243b, de6Var);
        }
        return (fe6) ee6VarM3605v.m6825d();
    }
}
