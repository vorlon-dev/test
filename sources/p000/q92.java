package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q92 {

    /* JADX INFO: renamed from: c */
    public static final Logger f13996c;

    /* JADX INFO: renamed from: d */
    public static q92 f13997d;

    /* JADX INFO: renamed from: e */
    public static final List f13998e;

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f13999a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f14000b = new LinkedHashMap();

    static {
        Logger logger = Logger.getLogger(q92.class.getName());
        f13996c = logger;
        ArrayList arrayList = new ArrayList();
        try {
            boolean z = lb3.f9766a;
            arrayList.add(lb3.class);
        } catch (ClassNotFoundException e) {
            logger.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e);
        }
        try {
            arrayList.add(hv3.class);
        } catch (ClassNotFoundException e2) {
            logger.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e2);
        }
        f13998e = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized q92 m9169a() {
        try {
            if (f13997d == null) {
                List<p92> listM11705t = ym4.m11705t(p92.class, f13998e, p92.class.getClassLoader(), new xp0(20));
                f13997d = new q92();
                for (p92 p92Var : listM11705t) {
                    f13996c.fine("Service loader found " + p92Var);
                    q92 q92Var = f13997d;
                    synchronized (q92Var) {
                        p92Var.getClass();
                        q92Var.f13999a.add(p92Var);
                    }
                }
                f13997d.m9171c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f13997d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized p92 m9170b(String str) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.f14000b;
        jd1.m6448t(str, "policy");
        return (p92) linkedHashMap.get(str);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m9171c() {
        this.f14000b.clear();
        for (p92 p92Var : this.f13999a) {
            String strMo4726a = p92Var.mo4726a();
            if (((p92) this.f14000b.get(strMo4726a)) == null) {
                this.f14000b.put(strMo4726a, p92Var);
            }
        }
    }
}
