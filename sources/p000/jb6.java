package p000;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jb6 extends se5 {

    /* JADX INFO: renamed from: c */
    public final gf0 f8326c;

    /* JADX INFO: renamed from: d */
    public final HashMap f8327d;

    public jb6(gf0 gf0Var) {
        super("require");
        this.f8327d = new HashMap();
        this.f8326c = gf0Var;
    }

    @Override // p000.se5
    /* JADX INFO: renamed from: g */
    public final mi5 mo386g(lb4 lb4Var, List list) {
        mi5 mi5Var;
        yk3.m11658u("require", 1, list);
        String strZzc = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(0)).zzc();
        HashMap map = this.f8327d;
        if (map.containsKey(strZzc)) {
            return (mi5) map.get(strZzc);
        }
        HashMap map2 = this.f8326c.f5838a;
        if (map2.containsKey(strZzc)) {
            try {
                mi5Var = (mi5) ((Callable) map2.get(strZzc)).call();
            } catch (Exception unused) {
                C0522cg.m1953m("Failed to create API implementation: ".concat(String.valueOf(strZzc)));
                return null;
            }
        } else {
            mi5Var = mi5.f10626n;
        }
        if (mi5Var instanceof se5) {
            map.put(strZzc, (se5) mi5Var);
        }
        return mi5Var;
    }
}
