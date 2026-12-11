package p000;

import com.google.android.gms.measurement.internal.C0538b;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kt5 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9456a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pt5 f9457b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f9458c;

    public /* synthetic */ kt5(pt5 pt5Var, String str, int i) {
        this.f9456a = i;
        this.f9457b = pt5Var;
        this.f9458c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f9456a;
        String str = this.f9458c;
        pt5 pt5Var = this.f9457b;
        switch (i) {
            case 0:
                return new mw5(new kt5(pt5Var, str, 1));
            case 1:
                qj5 qj5Var = pt5Var.f17438b.f2485c;
                C0538b.m2059U(qj5Var);
                ps5 ps5VarM9249S0 = qj5Var.m9249S0(str);
                HashMap map = new HashMap();
                map.put("platform", "android");
                map.put("package_name", str);
                ((gu5) pt5Var.f19021a).f6168d.m3625U();
                map.put("gmp_version", 161000L);
                if (ps5VarM9249S0 != null) {
                    String strM8955O = ps5VarM9249S0.m8955O();
                    if (strM8955O != null) {
                        map.put("app_version", strM8955O);
                    }
                    map.put("app_version_int", Long.valueOf(ps5VarM9249S0.m8957Q()));
                    map.put("dynamite_version", Long.valueOf(ps5VarM9249S0.m8962b()));
                }
                return map;
            default:
                se3 se3Var = new se3(pt5Var, str, 22, false);
                k06 k06Var = new k06("internal.remoteConfig", 0);
                k06Var.f15407b.put("getValue", new mw5(k06Var, se3Var));
                return k06Var;
        }
    }
}
