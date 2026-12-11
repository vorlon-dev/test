package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wc5 implements x91 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ wc5 f18227b = new wc5(0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ wc5 f18228c = new wc5(1);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ wc5 f18229d = new wc5(2);

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ wc5 f18230e = new wc5(3);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18231a;

    public /* synthetic */ wc5(int i) {
        this.f18231a = i;
    }

    @Override // p000.x91
    public final Object apply(Object obj) {
        switch (this.f18231a) {
            case 0:
                Context context = (Context) obj;
                String strM11137b = yc5.f19584b;
                if (strM11137b == null) {
                    synchronized (yc5.class) {
                        try {
                            strM11137b = yc5.f19584b;
                            if (strM11137b == null) {
                                strM11137b = wx5.m11137b(context, "com.google.android.gms.measurement");
                                yc5.f19584b = strM11137b;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return strM11137b;
            case 1:
                v45 v45Var = z36.f20279i;
                return "";
            case 2:
                iz5 iz5Var = (iz5) obj;
                l56 l56VarM7658z = n56.m7658z();
                if (iz5Var == null) {
                    return (n56) l56VarM7658z.m11222e();
                }
                for (nz5 nz5Var : iz5Var.m5825x()) {
                    o56 o56VarM8740z = p56.m8740z();
                    String strM7930t = nz5Var.m7930t();
                    o56VarM8740z.m11220c();
                    ((p56) o56VarM8740z.f18811b).m8741A(strM7930t);
                    int iM7929H = nz5Var.m7929H();
                    int i = iM7929H - 1;
                    if (iM7929H == 0) {
                        throw null;
                    }
                    if (i == 0) {
                        long jM7931u = nz5Var.m7931u();
                        o56VarM8740z.m11220c();
                        ((p56) o56VarM8740z.f18811b).m8742B(jM7931u);
                    } else if (i == 1) {
                        boolean zM7932v = nz5Var.m7932v();
                        o56VarM8740z.m11220c();
                        ((p56) o56VarM8740z.f18811b).m8743C(zM7932v);
                    } else if (i == 2) {
                        double dM7933w = nz5Var.m7933w();
                        o56VarM8740z.m11220c();
                        ((p56) o56VarM8740z.f18811b).m8744D(dM7933w);
                    } else if (i == 3) {
                        String strM7934x = nz5Var.m7934x();
                        o56VarM8740z.m11220c();
                        ((p56) o56VarM8740z.f18811b).m8745E(strM7934x);
                    } else {
                        if (i != 4) {
                            C0522cg.m1953m("No known flag type");
                            return null;
                        }
                        v85 v85VarM7935y = nz5Var.m7935y();
                        o56VarM8740z.m11220c();
                        ((p56) o56VarM8740z.f18811b).m8746F(v85VarM7935y);
                    }
                    p56 p56Var = (p56) o56VarM8740z.m11222e();
                    l56VarM7658z.m11220c();
                    ((n56) l56VarM7658z.f18811b).m7663F(p56Var);
                }
                String strM5824w = iz5Var.m5824w();
                l56VarM7658z.m11220c();
                ((n56) l56VarM7658z.f18811b).m7661D(strM5824w);
                String strM5821t = iz5Var.m5821t();
                l56VarM7658z.m11220c();
                ((n56) l56VarM7658z.f18811b).m7659B(strM5821t);
                long jM5826y = iz5Var.m5826y();
                l56VarM7658z.m11220c();
                ((n56) l56VarM7658z.f18811b).m7662E(jM5826y);
                if (iz5Var.m5822u()) {
                    v85 v85VarM5823v = iz5Var.m5823v();
                    l56VarM7658z.m11220c();
                    ((n56) l56VarM7658z.f18811b).m7660C(v85VarM5823v);
                }
                return (n56) l56VarM7658z.m11222e();
            default:
                pz5 pz5Var = (pz5) obj;
                if (pz5Var.f13784a != 29514) {
                    throw pz5Var;
                }
                e16 e16VarM3512w = f16.m3512w();
                u06 u06VarM10796G = w06.m10796G();
                long jCurrentTimeMillis = System.currentTimeMillis();
                u06VarM10796G.m11220c();
                ((w06) u06VarM10796G.f18811b).m10804I(jCurrentTimeMillis);
                e16VarM3512w.m11220c();
                ((f16) e16VarM3512w.f18811b).m3515x((w06) u06VarM10796G.m11222e());
                return (f16) e16VarM3512w.m11222e();
        }
    }
}
