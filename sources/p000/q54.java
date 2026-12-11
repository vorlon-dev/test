package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q54 {

    /* JADX INFO: renamed from: a */
    public final Object f13858a = new Object();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f13859b = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final boolean m9045a(gx4 gx4Var) {
        boolean zContainsKey;
        synchronized (this.f13858a) {
            zContainsKey = this.f13859b.containsKey(gx4Var);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: b */
    public final p54 m9046b(gx4 gx4Var) {
        p54 p54Var;
        gx4Var.getClass();
        synchronized (this.f13858a) {
            p54Var = (p54) this.f13859b.remove(gx4Var);
        }
        return p54Var;
    }

    /* JADX INFO: renamed from: c */
    public final List m9047c(String str) {
        List listM4386b1;
        str.getClass();
        synchronized (this.f13858a) {
            try {
                LinkedHashMap linkedHashMap = this.f13859b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (nz1.m7903b(((gx4) entry.getKey()).f6232a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    this.f13859b.remove((gx4) it.next());
                }
                listM4386b1 = h10.m4386b1(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM4386b1;
    }

    /* JADX INFO: renamed from: d */
    public final p54 m9048d(gx4 gx4Var) {
        p54 p54Var;
        synchronized (this.f13858a) {
            try {
                LinkedHashMap linkedHashMap = this.f13859b;
                Object p54Var2 = linkedHashMap.get(gx4Var);
                if (p54Var2 == null) {
                    p54Var2 = new p54(gx4Var);
                    linkedHashMap.put(gx4Var, p54Var2);
                }
                p54Var = (p54) p54Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p54Var;
    }
}
