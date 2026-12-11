package p000;

import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d60 implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3465a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3466b;

    public /* synthetic */ d60(Object obj, int i) {
        this.f3465a = i;
        this.f3466b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f3465a;
        Object obj2 = this.f3466b;
        switch (i) {
            case 0:
                return ((C2130iu) obj2).invoke(obj);
            case 1:
                C1318dk c1318dk = (C1318dk) obj2;
                cc0 cc0Var = (cc0) obj;
                C0526ck c0526ckM3126a = c1318dk.m3126a();
                nc0 nc0Var = c1318dk.f3747c;
                C1391ek c1391ekMo3659a = nc0Var.mo3659a();
                C1484gk c1484gk = (C1484gk) ((C1444fk) nc0Var).f5103a;
                List list = c1484gk.f5953a;
                hc0 hc0Var = c1484gk.f5954b;
                xb0 xb0Var = c1484gk.f5955c;
                C2369jk c2369jk = c1484gk.f5957e;
                List list2 = c1484gk.f5958f;
                if (list2 != null) {
                    c1391ekMo3659a.f4442a = new C1484gk(list, hc0Var, xb0Var, cc0Var, c2369jk, list2);
                    c0526ckM3126a.f2314c = c1391ekMo3659a.m3419a();
                    return c0526ckM3126a.m1985a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
                return null;
            default:
                return ((Class) obj2).cast((yt2) obj);
        }
    }
}
