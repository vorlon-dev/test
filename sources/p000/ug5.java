package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface ug5 {
    /* JADX INFO: renamed from: d */
    static mi5 m10392d(ug5 ug5Var, ej5 ej5Var, lb4 lb4Var, ArrayList arrayList) {
        String str = ej5Var.f4441a;
        if (ug5Var.mo3411e(str)) {
            mi5 mi5VarMo3408a = ug5Var.mo3408a(str);
            if (mi5VarMo3408a instanceof se5) {
                return ((se5) mi5VarMo3408a).mo386g(lb4Var, arrayList);
            }
            C0522cg.m1952l(ba0.m1374m(str, " is not a function"));
            return null;
        }
        if ("hasOwnProperty".equals(str)) {
            yk3.m11658u("hasOwnProperty", 1, arrayList);
            return ug5Var.mo3411e(((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzc()) ? mi5.f10631s : mi5.f10632t;
        }
        C0522cg.m1952l(n32.m7632h("Object has no function ", str));
        return null;
    }

    /* JADX INFO: renamed from: a */
    mi5 mo3408a(String str);

    /* JADX INFO: renamed from: c */
    void mo3410c(String str, mi5 mi5Var);

    /* JADX INFO: renamed from: e */
    boolean mo3411e(String str);
}
