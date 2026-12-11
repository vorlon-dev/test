package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class db0 {

    /* JADX INFO: renamed from: a */
    public static final db0 f3562a = new db0();

    /* JADX INFO: renamed from: b */
    public static final eb0 f3563b = new eb0(0, 0, 0, 0, null, 31, null);

    private db0() {
    }

    /* JADX INFO: renamed from: a */
    public static Long m2949a(ya0 ya0Var, eb0 eb0Var) {
        ya0Var.getClass();
        eb0Var.getClass();
        Long l = ya0Var.f19548b;
        if (l != null) {
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                return l;
            }
        }
        return m2952d(ya0Var.f19547a, eb0Var);
    }

    /* JADX INFO: renamed from: b */
    public static String m2950b(String str, String str2, List list, long j, eb0 eb0Var) throws IOException {
        String str3;
        eb0Var.getClass();
        if (list.isEmpty()) {
            return vc4.m10664q("OneSignal: Crash storage inventory [", str, "] (", str2, "): empty");
        }
        int i = 0;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                String str4 = ((ya0) it.next()).f19547a;
                f3562a.getClass();
                if (v74.m10598L0(str4, eb0Var.f4216e, false) && (i2 = i2 + 1) < 0) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
            }
            i = i2;
        }
        int size = list.size() - i;
        String strM4367I0 = h10.m4367I0(h10.m4382X0(20, list), "; ", null, null, new za0(eb0Var, j), 30);
        if (list.size() > 20) {
            str3 = " …(+" + (list.size() - 20) + " more)";
        } else {
            str3 = "";
        }
        StringBuilder sbM10666s = vc4.m10666s("OneSignal: Crash storage inventory [", str, "] (", str2, "): total=");
        sbM10666s.append(list.size());
        sbM10666s.append(" otlp=");
        sbM10666s.append(i);
        sbM10666s.append(" legacy=");
        sbM10666s.append(size);
        sbM10666s.append(" [");
        sbM10666s.append(strM4367I0);
        sbM10666s.append(']');
        sbM10666s.append(str3);
        return sbM10666s.toString();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2951c(List list, Set set, eb0 eb0Var) {
        eb0Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((ya0) obj).f19547a;
            f3562a.getClass();
            if (v74.m10598L0(str, eb0Var.f4216e, false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!set.contains(((ya0) obj2).f19547a)) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        long jMin = 0;
        while (it.hasNext()) {
            jMin += Math.min(((ya0) it.next()).f19549c, eb0Var.f4215d);
        }
        return arrayList.size() <= eb0Var.f4213b && jMin <= eb0Var.f4214c;
    }

    /* JADX INFO: renamed from: d */
    public static Long m2952d(String str, eb0 eb0Var) {
        eb0Var.getClass();
        String str2 = eb0Var.f4216e;
        if (!v74.m10598L0(str, str2, false)) {
            if (!v74.m10598L0(str, str2 + ".tmp", false)) {
                Long lM10607U0 = v74.m10607U0(str);
                if (lM10607U0 == null || lM10607U0.longValue() <= 0) {
                    return null;
                }
                return lM10607U0;
            }
        }
        Long lM10607U1 = v74.m10607U0(o74.m7970C1(str, '-'));
        if (lM10607U1 == null || lM10607U1.longValue() <= 0) {
            return null;
        }
        return lM10607U1;
    }

    /* JADX INFO: renamed from: e */
    public static List m2953e(List list, long j, Set set, eb0 eb0Var) {
        eb0Var.getClass();
        long j2 = eb0Var.f4215d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((ya0) obj).f19547a;
            f3562a.getClass();
            if (v74.m10598L0(str, eb0Var.f4216e, false)) {
                arrayList.add(obj);
            }
        }
        List<ya0> listM4381W0 = h10.m4381W0(arrayList, new cb0(new bb0(new ab0(j, eb0Var), eb0Var, j), eb0Var, j));
        HashSet hashSet = new HashSet();
        for (ya0 ya0Var : listM4381W0) {
            if (set.contains(ya0Var.f19547a)) {
                hashSet.add(ya0Var.f19547a);
            }
        }
        long jMin = 0;
        for (ya0 ya0Var2 : listM4381W0) {
            String str2 = ya0Var2.f19547a;
            long j3 = ya0Var2.f19549c;
            if (!hashSet.contains(str2)) {
                if (hashSet.size() >= eb0Var.f4213b) {
                    break;
                }
                if (Math.min(j3, j2) + jMin <= eb0Var.f4214c) {
                    hashSet.add(ya0Var2.f19547a);
                    jMin += Math.min(j3, j2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM4381W0) {
            if (!hashSet.contains(((ya0) obj2).f19547a)) {
                arrayList2.add(obj2);
            }
        }
        return h10.m4376R0(arrayList2);
    }

    /* JADX INFO: renamed from: f */
    public static ArrayList m2954f(List list, long j, long j2, eb0 eb0Var) {
        eb0Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ya0 ya0Var = (ya0) obj;
            f3562a.getClass();
            Long lM2949a = m2949a(ya0Var, eb0Var);
            if (!v74.m10598L0(ya0Var.f19547a, eb0Var.f4216e, false) && lM2949a != null && j - lM2949a.longValue() >= j2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
