package p000;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class za6 {

    /* JADX INFO: renamed from: a */
    public static final WeakHashMap f20402a = new WeakHashMap();

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f20403b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public static void m11909a(Throwable th) {
        Throwable cause;
        t06 t06Var;
        Closeable closeable;
        WeakHashMap weakHashMap = f20403b;
        synchronized (weakHashMap) {
            cause = th;
            while (cause != null) {
                try {
                    if (weakHashMap.containsKey(cause)) {
                        break;
                    } else {
                        cause = cause.getCause();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            weakHashMap.put(th, Boolean.valueOf(cause != null));
        }
        if (cause != null) {
            return;
        }
        WeakHashMap weakHashMap2 = f20402a;
        synchronized (weakHashMap2) {
            Throwable cause2 = th;
            while (cause2 != null) {
                try {
                    if (weakHashMap2.containsKey(cause2)) {
                        break;
                    } else {
                        cause2 = cause2.getCause();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (cause2 == null) {
                t06Var = null;
            } else {
                weakHashMap2.put(th, (sa6) weakHashMap2.get(cause2));
                t06Var = new t06(6);
            }
        }
        if (t06Var != null || (closeable = fb6.m3593c().f9796b) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (closeable = fb6.m3593c().f9796b; closeable != null; closeable = ((pa6) closeable).f13291a) {
            arrayList.add(closeable);
        }
        UUID uuid = ((pa6) ((nc6) arrayList.get(0))).f13292b;
        if (uuid == null) {
            C0522cg.m1954n("Null rootTraceId");
            return;
        }
        ((nc6) arrayList.get(0)).getClass();
        er1 er1VarM5733j = ir1.m5733j(arrayList.size());
        er1 er1VarM5733j2 = ir1.m5733j(arrayList.size());
        for (nc6 nc6Var : w95.m10959u(arrayList)) {
            er1VarM5733j2.m12027c(((pa6) nc6Var).f13294d);
            er1VarM5733j.m12027c(nc6Var.zzh());
        }
        WeakHashMap weakHashMap3 = f20402a;
        synchronized (weakHashMap3) {
            try {
                um3 um3VarM3438g = er1VarM5733j2.m3438g();
                if (um3VarM3438g == null) {
                    throw new NullPointerException("Null spansNames");
                }
                um3 um3VarM3438g2 = er1VarM5733j.m3438g();
                if (um3VarM3438g2 == null) {
                    throw new NullPointerException("Null extras");
                }
                weakHashMap3.put(th, new sa6(um3VarM3438g, um3VarM3438g2, uuid));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
