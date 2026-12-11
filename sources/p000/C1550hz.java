package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: hz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1550hz {

    /* JADX INFO: renamed from: a */
    public final HashMap f6862a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f6863b;

    public C1550hz(HashMap map) {
        this.f6863b = map;
        for (Map.Entry entry : map.entrySet()) {
            u62 u62Var = (u62) entry.getValue();
            List arrayList = (List) this.f6862a.get(u62Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f6862a.put(u62Var, arrayList);
            }
            arrayList.add((C2138iz) entry.getKey());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4748a(List list, f72 f72Var, u62 u62Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C2138iz c2138iz = (C2138iz) list.get(size);
                Method method = c2138iz.f7640b;
                try {
                    int i = c2138iz.f7639a;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, f72Var);
                    } else if (i == 2) {
                        method.invoke(obj, f72Var, u62Var);
                    }
                } catch (IllegalAccessException e) {
                    qg1.m9205m(e);
                    return;
                } catch (InvocationTargetException e2) {
                    xh2.m11308n("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
