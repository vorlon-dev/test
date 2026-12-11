package p000;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qy0 implements gm1 {
    private static final C2722a Companion = new C2722a(null);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f14449c = 0;

    /* JADX INFO: renamed from: a */
    public final String f14450a;

    /* JADX INFO: renamed from: b */
    public final eb0 f14451b;

    public qy0(String str) {
        str.getClass();
        this.f14450a = str;
        db0.f3562a.getClass();
        this.f14451b = db0.f3563b;
    }

    /* JADX INFO: renamed from: a */
    public static final u64 m9413a(qy0 qy0Var, File file) {
        qy0Var.getClass();
        try {
            String name = file.getName();
            name.getClass();
            return new u64(name, ym4.m11711z(file));
        } catch (Throwable th) {
            qd2.m9189d("FileLogStore: failed to read " + file.getName() + ": " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Set m9414b(qy0 qy0Var, List list, long j) {
        int i;
        Long lM2949a;
        Long lM2949a2;
        qy0Var.getClass();
        db0 db0Var = db0.f3562a;
        eb0 eb0Var = qy0Var.f14451b;
        db0Var.getClass();
        eb0Var.getClass();
        long j2 = eb0Var.f4212a;
        ArrayList<ya0> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ya0 ya0Var = (ya0) next;
            db0 db0Var2 = db0.f3562a;
            String str = ya0Var.f19547a;
            db0Var2.getClass();
            if (v74.m10598L0(str, eb0Var.f4216e, false) && (((lM2949a = db0.m2949a(ya0Var, eb0Var)) != null && j - lM2949a.longValue() > j2) || ((lM2949a2 = db0.m2949a(ya0Var, eb0Var)) != null && lM2949a2.longValue() - j > j2))) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return pr0.f13592a;
        }
        for (ya0 ya0Var2 : arrayList) {
            if (new File(qy0Var.m9418e(), ya0Var2.f19547a).delete()) {
                i++;
            } else {
                qd2.m9189d("FileLogStore: failed to reclaim expired record ".concat(ya0Var2.f19547a));
            }
        }
        String str2 = "FileLogStore: reclaimed " + i + '/' + arrayList.size() + " expired record(s) in " + qy0Var.m9418e().getPath() + ": " + h10.m4367I0(h10.m4382X0(10, arrayList), ", ", null, null, oy0.f12999a, 30);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, str2, null);
        HashSet hashSet = new HashSet();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            hashSet.add(((ya0) it2.next()).f19547a);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: c */
    public static final Set m9415c(qy0 qy0Var, ArrayList arrayList, long j) {
        qy0Var.getClass();
        db0 db0Var = db0.f3562a;
        eb0 eb0Var = qy0Var.f14451b;
        db0Var.getClass();
        pr0 pr0Var = pr0.f13592a;
        List<ya0> listM2953e = db0.m2953e(arrayList, j, pr0Var, eb0Var);
        if (listM2953e.isEmpty()) {
            return pr0Var;
        }
        int i = 0;
        for (ya0 ya0Var : listM2953e) {
            if (new File(qy0Var.m9418e(), ya0Var.f19547a).delete()) {
                i++;
            } else {
                qd2.m9189d("FileLogStore: failed to evict over-cap record ".concat(ya0Var.f19547a));
            }
        }
        String str = "FileLogStore: evicted " + i + '/' + listM2953e.size() + " over-cap record(s) in " + qy0Var.m9418e().getPath() + ": " + h10.m4367I0(h10.m4382X0(10, listM2953e), ", ", null, null, py0.f13754a, 30);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, str, null);
        HashSet hashSet = new HashSet();
        Iterator it = listM2953e.iterator();
        while (it.hasNext()) {
            hashSet.add(((ya0) it.next()).f19547a);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: f */
    public static List m9416f(File file) {
        File[] fileArrListFiles = file.listFiles();
        ArrayList arrayList = null;
        if (fileArrListFiles != null) {
            ArrayList<File> arrayList2 = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList2.add(file2);
                }
            }
            ArrayList arrayList3 = new ArrayList(j10.m6215t0(arrayList2, 10));
            for (File file3 : arrayList2) {
                String name = file3.getName();
                name.getClass();
                long jLastModified = file3.lastModified();
                Long lValueOf = Long.valueOf(jLastModified);
                if (jLastModified <= 0) {
                    lValueOf = null;
                }
                arrayList3.add(new ya0(name, lValueOf, file3.length()));
            }
            arrayList = arrayList3;
        }
        return arrayList == null ? mr0.f10746a : arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final void m9417d(File file, Set set) {
        eb0 eb0Var = this.f14451b;
        try {
            List listM9416f = m9416f(file);
            db0.f3562a.getClass();
            if (db0.m2951c(listM9416f, set, eb0Var)) {
                return;
            }
            List listM2953e = db0.m2953e(listM9416f, System.currentTimeMillis(), set, eb0Var);
            if (listM2953e.isEmpty()) {
                return;
            }
            Iterator it = listM2953e.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (new File(file, ((ya0) it.next()).f19547a).delete()) {
                    i++;
                }
            }
            Log.i("OneSignal", "FileLogStore: evicted " + i + '/' + listM2953e.size() + " over-cap record(s) in " + file.getPath() + ": " + h10.m4367I0(h10.m4382X0(10, listM2953e), ", ", null, null, my0.f10871a, 30));
        } catch (Throwable th) {
            Log.w("OneSignal", "FileLogStore: cap enforcement failed: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public final File m9418e() {
        return new File(this.f14450a);
    }

    /* JADX INFO: renamed from: qy0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2722a {
        public /* synthetic */ C2722a(si0 si0Var) {
            this();
        }

        private C2722a() {
        }
    }
}
