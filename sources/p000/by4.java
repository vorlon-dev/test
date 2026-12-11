package p000;

import android.content.Context;
import android.database.Cursor;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class by4 implements Runnable {

    /* JADX INFO: renamed from: G */
    public static final String f1867G = xc2.m11247j("WorkerWrapper");

    /* JADX INFO: renamed from: A */
    public final bm0 f1868A;

    /* JADX INFO: renamed from: B */
    public final ArrayList f1869B;

    /* JADX INFO: renamed from: C */
    public String f1870C;

    /* JADX INFO: renamed from: F */
    public volatile boolean f1873F;

    /* JADX INFO: renamed from: a */
    public final Context f1874a;

    /* JADX INFO: renamed from: b */
    public final String f1875b;

    /* JADX INFO: renamed from: c */
    public final List f1876c;

    /* JADX INFO: renamed from: d */
    public final tx4 f1877d;

    /* JADX INFO: renamed from: e */
    public v82 f1878e;

    /* JADX INFO: renamed from: f */
    public final jf4 f1879f;

    /* JADX INFO: renamed from: w */
    public final k04 f1881w;

    /* JADX INFO: renamed from: x */
    public final lg3 f1882x;

    /* JADX INFO: renamed from: y */
    public final WorkDatabase f1883y;

    /* JADX INFO: renamed from: z */
    public final ux4 f1884z;

    /* JADX INFO: renamed from: v */
    public u82 f1880v = new r82();

    /* JADX INFO: renamed from: D */
    public final b04 f1871D = new b04();

    /* JADX INFO: renamed from: E */
    public final b04 f1872E = new b04();

    public by4(ay4 ay4Var) {
        this.f1874a = ay4Var.f1204a;
        this.f1879f = (jf4) ay4Var.f1206c;
        this.f1882x = (lg3) ay4Var.f1205b;
        tx4 tx4Var = (tx4) ay4Var.f1209f;
        this.f1877d = tx4Var;
        this.f1875b = tx4Var.f16559a;
        this.f1876c = (List) ay4Var.f1210g;
        this.f1878e = null;
        this.f1881w = (k04) ay4Var.f1207d;
        WorkDatabase workDatabase = (WorkDatabase) ay4Var.f1208e;
        this.f1883y = workDatabase;
        this.f1884z = workDatabase.mo1177t();
        this.f1868A = workDatabase.mo1172o();
        this.f1869B = (ArrayList) ay4Var.f1211h;
    }

    /* JADX INFO: renamed from: a */
    public final void m1710a(u82 u82Var) {
        boolean z = u82Var instanceof t82;
        tx4 tx4Var = this.f1877d;
        String str = f1867G;
        if (!z) {
            if (u82Var instanceof s82) {
                xc2.m11246h().m11252i(str, "Worker result RETRY for " + this.f1870C);
                m1712c();
                return;
            }
            xc2.m11246h().m11252i(str, "Worker result FAILURE for " + this.f1870C);
            if (tx4Var.m10199c()) {
                m1713d();
                return;
            } else {
                m1716g();
                return;
            }
        }
        xc2.m11246h().m11252i(str, "Worker result SUCCESS for " + this.f1870C);
        if (tx4Var.m10199c()) {
            m1713d();
            return;
        }
        bm0 bm0Var = this.f1868A;
        String str2 = this.f1875b;
        ux4 ux4Var = this.f1884z;
        WorkDatabase workDatabase = this.f1883y;
        workDatabase.m1616c();
        try {
            ux4Var.m10531m(3, str2);
            ux4Var.m10530l(str2, ((t82) this.f1880v).f15945a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str3 : bm0Var.m1558n(str2)) {
                if (ux4Var.m10524f(str3) == 5) {
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) bm0Var.f1636b;
                    fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    if (str3 == null) {
                        fr3VarM3858o.mo3862N(1);
                    } else {
                        fr3VarM3858o.mo3859B(1, str3);
                    }
                    workDatabase_Impl.m1615b();
                    Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
                    try {
                        boolean z2 = cursorM1619k.moveToFirst() && cursorM1619k.getInt(0) != 0;
                        cursorM1619k.close();
                        fr3VarM3858o.m3866p();
                        if (z2) {
                            xc2.m11246h().m11252i(str, "Setting status to enqueued for " + str3);
                            ux4Var.m10531m(1, str3);
                            ux4Var.m10529k(jCurrentTimeMillis, str3);
                        }
                    } catch (Throwable th) {
                        cursorM1619k.close();
                        fr3VarM3858o.m3866p();
                        throw th;
                    }
                }
            }
            workDatabase.m1621m();
            workDatabase.m1618j();
            m1714e(false);
        } catch (Throwable th2) {
            workDatabase.m1618j();
            m1714e(false);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1711b() {
        boolean zM1717h = m1717h();
        String str = this.f1875b;
        WorkDatabase workDatabase = this.f1883y;
        if (!zM1717h) {
            workDatabase.m1616c();
            try {
                int iM10524f = this.f1884z.m10524f(str);
                lx4 lx4VarMo1176s = workDatabase.mo1176s();
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) lx4VarMo1176s.f10255b;
                workDatabase_Impl.m1615b();
                kb4 kb4Var = (kb4) lx4VarMo1176s.f10256c;
                j91 j91VarM9714a = kb4Var.m9714a();
                if (str == null) {
                    j91VarM9714a.mo3862N(1);
                } else {
                    j91VarM9714a.mo3859B(1, str);
                }
                workDatabase_Impl.m1616c();
                try {
                    j91VarM9714a.m6365b();
                    workDatabase_Impl.m1621m();
                    workDatabase_Impl.m1618j();
                    kb4Var.m9715c(j91VarM9714a);
                    if (iM10524f == 0) {
                        m1714e(false);
                    } else if (iM10524f == 2) {
                        m1710a(this.f1880v);
                    } else if (!vc4.m10648a(iM10524f)) {
                        m1712c();
                    }
                    workDatabase.m1621m();
                    workDatabase.m1618j();
                } catch (Throwable th) {
                    workDatabase_Impl.m1618j();
                    kb4Var.m9715c(j91VarM9714a);
                    throw th;
                }
            } catch (Throwable th2) {
                workDatabase.m1618j();
                throw th2;
            }
        }
        List list = this.f1876c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((tt3) it.next()).mo7712a(str);
            }
            vt3.m10736a(this.f1881w, workDatabase, list);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1712c() {
        String str = this.f1875b;
        ux4 ux4Var = this.f1884z;
        WorkDatabase workDatabase = this.f1883y;
        workDatabase.m1616c();
        try {
            ux4Var.m10531m(1, str);
            ux4Var.m10529k(System.currentTimeMillis(), str);
            ux4Var.m10528j(-1L, str);
            workDatabase.m1621m();
        } finally {
            workDatabase.m1618j();
            m1714e(true);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1713d() {
        String str = this.f1875b;
        ux4 ux4Var = this.f1884z;
        WorkDatabase workDatabase = this.f1883y;
        workDatabase.m1616c();
        try {
            ux4Var.m10529k(System.currentTimeMillis(), str);
            WorkDatabase_Impl workDatabase_Impl = ux4Var.f17334a;
            ux4Var.m10531m(1, str);
            workDatabase_Impl.m1615b();
            kb4 kb4Var = ux4Var.f17342i;
            j91 j91VarM9714a = kb4Var.m9714a();
            if (str == null) {
                j91VarM9714a.mo3862N(1);
            } else {
                j91VarM9714a.mo3859B(1, str);
            }
            workDatabase_Impl.m1616c();
            try {
                j91VarM9714a.m6365b();
                workDatabase_Impl.m1621m();
                workDatabase_Impl.m1618j();
                kb4Var.m9715c(j91VarM9714a);
                workDatabase_Impl.m1615b();
                kb4 kb4Var2 = ux4Var.f17338e;
                j91 j91VarM9714a2 = kb4Var2.m9714a();
                if (str == null) {
                    j91VarM9714a2.mo3862N(1);
                } else {
                    j91VarM9714a2.mo3859B(1, str);
                }
                workDatabase_Impl.m1616c();
                try {
                    j91VarM9714a2.m6365b();
                    workDatabase_Impl.m1621m();
                    workDatabase_Impl.m1618j();
                    kb4Var2.m9715c(j91VarM9714a2);
                    ux4Var.m10528j(-1L, str);
                    workDatabase.m1621m();
                    workDatabase.m1618j();
                    m1714e(false);
                } catch (Throwable th) {
                    workDatabase_Impl.m1618j();
                    kb4Var2.m9715c(j91VarM9714a2);
                    throw th;
                }
            } catch (Throwable th2) {
                workDatabase_Impl.m1618j();
                kb4Var.m9715c(j91VarM9714a);
                throw th2;
            }
        } catch (Throwable th3) {
            workDatabase.m1618j();
            m1714e(false);
            throw th3;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1714e(boolean z) {
        boolean zContainsKey;
        this.f1883y.m1616c();
        try {
            ux4 ux4VarMo1177t = this.f1883y.mo1177t();
            ux4VarMo1177t.getClass();
            fr3 fr3VarM3858o = fr3.m3858o(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase_Impl workDatabase_Impl = ux4VarMo1177t.f17334a;
            workDatabase_Impl.m1615b();
            Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
            try {
                boolean z2 = cursorM1619k.moveToFirst() && cursorM1619k.getInt(0) != 0;
                cursorM1619k.close();
                fr3VarM3858o.m3866p();
                if (!z2) {
                    x83.m11186a(this.f1874a, RescheduleReceiver.class, false);
                }
                if (z) {
                    this.f1884z.m10531m(1, this.f1875b);
                    this.f1884z.m10528j(-1L, this.f1875b);
                }
                if (this.f1877d != null && this.f1878e != null) {
                    lg3 lg3Var = this.f1882x;
                    String str = this.f1875b;
                    synchronized (lg3Var.f9897A) {
                        zContainsKey = lg3Var.f9903f.containsKey(str);
                    }
                    if (zContainsKey) {
                        lg3 lg3Var2 = this.f1882x;
                        String str2 = this.f1875b;
                        synchronized (lg3Var2.f9897A) {
                            lg3Var2.f9903f.remove(str2);
                            lg3Var2.m7199g();
                        }
                    }
                }
                this.f1883y.m1621m();
                this.f1883y.m1618j();
                this.f1871D.m1304i(Boolean.valueOf(z));
            } catch (Throwable th) {
                cursorM1619k.close();
                fr3VarM3858o.m3866p();
                throw th;
            }
        } catch (Throwable th2) {
            this.f1883y.m1618j();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1715f() {
        ux4 ux4Var = this.f1884z;
        String str = this.f1875b;
        int iM10524f = ux4Var.m10524f(str);
        String str2 = f1867G;
        if (iM10524f == 2) {
            xc2.m11246h().m11249c(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            m1714e(true);
            return;
        }
        xc2 xc2VarM11246h = xc2.m11246h();
        StringBuilder sbM7642r = n32.m7642r("Status for ", str, " is ");
        sbM7642r.append(vc4.m10645A(iM10524f));
        sbM7642r.append(" ; not doing any work");
        xc2VarM11246h.m11249c(str2, sbM7642r.toString());
        m1714e(false);
    }

    /* JADX INFO: renamed from: g */
    public final void m1716g() {
        String str = this.f1875b;
        WorkDatabase workDatabase = this.f1883y;
        workDatabase.m1616c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean zIsEmpty = linkedList.isEmpty();
                ux4 ux4Var = this.f1884z;
                if (zIsEmpty) {
                    ux4Var.m10530l(str, ((r82) this.f1880v).f14652a);
                    workDatabase.m1621m();
                    return;
                } else {
                    String str2 = (String) linkedList.remove();
                    if (ux4Var.m10524f(str2) != 6) {
                        ux4Var.m10531m(4, str2);
                    }
                    linkedList.addAll(this.f1868A.m1558n(str2));
                }
            }
        } finally {
            workDatabase.m1618j();
            m1714e(false);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1717h() {
        if (!this.f1873F) {
            return false;
        }
        xc2.m11246h().m11249c(f1867G, "Work interrupted for " + this.f1870C);
        int iM10524f = this.f1884z.m10524f(this.f1875b);
        if (iM10524f == 0) {
            m1714e(false);
            return true;
        }
        m1714e(!vc4.m10648a(iM10524f));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0090 A[Catch: all -> 0x007c, TryCatch #3 {all -> 0x007c, blocks: (B:14:0x0050, B:17:0x005a, B:22:0x007f, B:24:0x0085, B:35:0x00be, B:30:0x0090, B:32:0x009c), top: B:108:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:14:0x0050, B:17:0x005a, B:22:0x007f, B:24:0x0085, B:35:0x00be, B:30:0x0090, B:32:0x009c), top: B:108:0x0050 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x009c, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        hx1 hx1Var;
        hf0 hf0VarMo1166a;
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder("Work [ id=");
        String str = this.f1875b;
        sb.append(str);
        sb.append(", tags={ ");
        ArrayList<String> arrayList = this.f1869B;
        boolean z3 = true;
        for (String str2 : arrayList) {
            if (z3) {
                z3 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str2);
        }
        sb.append(" } ]");
        this.f1870C = sb.toString();
        tx4 tx4Var = this.f1877d;
        if (m1717h()) {
            return;
        }
        WorkDatabase workDatabase = this.f1883y;
        workDatabase.m1616c();
        try {
            int i = tx4Var.f16560b;
            int i2 = tx4Var.f16569k;
            String str3 = tx4Var.f16561c;
            String str4 = f1867G;
            if (i != 1) {
                m1715f();
                workDatabase.m1621m();
                xc2.m11246h().m11249c(str4, str3 + " is not in ENQUEUED state. Nothing more to do");
                workDatabase.m1618j();
                return;
            }
            if (!tx4Var.m10199c()) {
                if (tx4Var.f16560b == 1 && i2 > 0) {
                    if (System.currentTimeMillis() < tx4Var.m10197a()) {
                        xc2.m11246h().m11249c(str4, "Delaying execution for " + str3 + " because it is being executed before schedule.");
                        m1714e(true);
                        workDatabase.m1621m();
                        workDatabase.m1618j();
                        return;
                    }
                }
            } else if (System.currentTimeMillis() < tx4Var.m10197a()) {
                xc2.m11246h().m11249c(str4, "Delaying execution for " + str3 + " because it is being executed before schedule.");
                m1714e(true);
                workDatabase.m1621m();
                workDatabase.m1618j();
                return;
            }
            workDatabase.m1621m();
            workDatabase.m1618j();
            boolean zM10199c = tx4Var.m10199c();
            ux4 ux4Var = this.f1884z;
            k04 k04Var = this.f1881w;
            if (zM10199c) {
                hf0VarMo1166a = tx4Var.f16563e;
            } else {
                sn5 sn5Var = (sn5) k04Var.f8836g;
                String str5 = tx4Var.f16562d;
                sn5Var.getClass();
                String str6 = hx1.f6841a;
                try {
                    hx1Var = (hx1) Class.forName(str5).getDeclaredConstructor(null).newInstance(null);
                } catch (Exception e) {
                    xc2.m11246h().m11251f(hx1.f6841a, "Trouble instantiating + " + str5, e);
                    hx1Var = null;
                }
                if (hx1Var == null) {
                    xc2.m11246h().m11250d(str4, "Could not create Input Merger " + tx4Var.f16562d);
                    m1716g();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(tx4Var.f16563e);
                WorkDatabase_Impl workDatabase_Impl = ux4Var.f17334a;
                fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                if (str == null) {
                    fr3VarM3858o.mo3862N(1);
                } else {
                    fr3VarM3858o.mo3859B(1, str);
                }
                workDatabase_Impl.m1615b();
                Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
                try {
                    ArrayList arrayList3 = new ArrayList(cursorM1619k.getCount());
                    while (cursorM1619k.moveToNext()) {
                        arrayList3.add(hf0.m4506a(cursorM1619k.isNull(0) ? null : cursorM1619k.getBlob(0)));
                    }
                    cursorM1619k.close();
                    fr3VarM3858o.m3866p();
                    arrayList2.addAll(arrayList3);
                    hf0VarMo1166a = hx1Var.mo1166a(arrayList2);
                } catch (Throwable th) {
                    cursorM1619k.close();
                    fr3VarM3858o.m3866p();
                    throw th;
                }
            }
            UUID uuidFromString = UUID.fromString(str);
            ExecutorService executorService = (ExecutorService) k04Var.f8833d;
            zx4 zx4Var = (zx4) k04Var.f8835f;
            lg3 lg3Var = this.f1882x;
            jf4 jf4Var = this.f1879f;
            fx4 fx4Var = new fx4(workDatabase, lg3Var, jf4Var);
            WorkerParameters workerParameters = new WorkerParameters();
            workerParameters.f991a = uuidFromString;
            workerParameters.f992b = hf0VarMo1166a;
            new HashSet(arrayList);
            workerParameters.f993c = i2;
            workerParameters.f994d = executorService;
            workerParameters.f995e = jf4Var;
            workerParameters.f996f = zx4Var;
            if (this.f1878e == null) {
                zx4Var.getClass();
                this.f1878e = zx4.m12094a(this.f1874a, str3, workerParameters);
            }
            v82 v82Var = this.f1878e;
            if (v82Var == null) {
                xc2.m11246h().m11250d(str4, "Could not create Worker " + str3);
                m1716g();
                return;
            }
            if (v82Var.f17532d) {
                xc2.m11246h().m11250d(str4, "Received an already-used Worker " + str3 + "; Worker Factory should return new instances");
                m1716g();
                return;
            }
            v82Var.f17532d = true;
            workDatabase.m1616c();
            try {
                if (ux4Var.m10524f(str) == 1) {
                    ux4Var.m10531m(2, str);
                    WorkDatabase_Impl workDatabase_Impl2 = ux4Var.f17334a;
                    workDatabase_Impl2.m1615b();
                    kb4 kb4Var = ux4Var.f17341h;
                    j91 j91VarM9714a = kb4Var.m9714a();
                    if (str == null) {
                        z2 = true;
                        j91VarM9714a.mo3862N(1);
                    } else {
                        z2 = true;
                        j91VarM9714a.mo3859B(1, str);
                    }
                    workDatabase_Impl2.m1616c();
                    try {
                        j91VarM9714a.m6365b();
                        workDatabase_Impl2.m1621m();
                        workDatabase_Impl2.m1618j();
                        kb4Var.m9715c(j91VarM9714a);
                        z = z2;
                    } catch (Throwable th2) {
                        workDatabase_Impl2.m1618j();
                        kb4Var.m9715c(j91VarM9714a);
                        throw th2;
                    }
                } else {
                    z = false;
                }
                workDatabase.m1621m();
                workDatabase.m1618j();
                if (!z) {
                    m1715f();
                    return;
                }
                if (m1717h()) {
                    return;
                }
                ex4 ex4Var = new ex4(this.f1874a, this.f1877d, this.f1878e, fx4Var, this.f1879f);
                ((rf1) jf4Var.f8405d).execute(ex4Var);
                b04 b04Var = ex4Var.f4649a;
                ul2 ul2Var = new ul2(21, this, b04Var);
                wm0 wm0Var = new wm0(2);
                b04 b04Var2 = this.f1872E;
                b04Var2.mo2193a(ul2Var, wm0Var);
                boolean z4 = false;
                b04Var.mo2193a(new eo3(this, b04Var, 11, z4), (rf1) jf4Var.f8405d);
                b04Var2.mo2193a(new eo3(this, this.f1870C, 12, z4), (ExecutorC2514ma) jf4Var.f8403b);
            } catch (Throwable th3) {
                workDatabase.m1618j();
                throw th3;
            }
        } catch (Throwable th4) {
            workDatabase.m1618j();
            throw th4;
        }
    }
}
