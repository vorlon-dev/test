package p000;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b93 {

    /* JADX INFO: renamed from: a */
    public static final Set f1387a;

    /* JADX INFO: renamed from: b */
    public static final Set f1388b;

    /* JADX INFO: renamed from: c */
    public static final LinkedHashSet f1389c;

    static {
        Set setM4789u = i15.m4789u("LIBRARY_ADD", "BOOKMARK_BORDER");
        f1387a = setM4789u;
        Set setM4789u2 = i15.m4789u("LIBRARY_SAVED", "BOOKMARK", "LIBRARY_REMOVE");
        f1388b = setM4789u2;
        f1389c = i15.m4784p(setM4789u, setM4789u2);
    }

    /* JADX INFO: renamed from: a */
    public static a93 m1347a(List list) {
        ux0 ux0Var;
        if (list == null) {
            return new a93(null, null);
        }
        Iterator it = list.iterator();
        String str = null;
        String str2 = null;
        while (it.hasNext()) {
            zi2 zi2Var = ((aj2) it.next()).f390c;
            if (zi2Var != null) {
                String str3 = zi2Var.f20562a.f3861a;
                if (!nz1.m7903b(str3, "KEEP") && !nz1.m7903b(str3, "KEEP_OFF") && str3 != null && !str3.equals("KEEP") && !str3.equals("KEEP_OFF") && (f1389c.contains(str3) || v74.m10604R0(str3, "LIBRARY_", false))) {
                    ux0 ux0Var2 = zi2Var.f20563b.f13488c;
                    String str4 = ux0Var2 != null ? ux0Var2.f17327b : null;
                    qf4 qf4Var = zi2Var.f20564c;
                    String str5 = (qf4Var == null || (ux0Var = qf4Var.f14129b) == null) ? null : ux0Var.f17327b;
                    if (h10.m4394x0(f1387a, str3)) {
                        if (str == null) {
                            str = str4;
                        }
                        if (str2 == null) {
                            str2 = str5;
                        }
                    } else if (h10.m4394x0(f1388b, str3)) {
                        if (str2 == null) {
                            str2 = str4;
                        }
                        if (str == null) {
                            str = str5;
                        }
                    }
                }
            }
        }
        return new a93(str, str2);
    }
}
