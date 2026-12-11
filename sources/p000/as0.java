package p000;

import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class as0 implements Runnable {

    /* JADX INFO: renamed from: c */
    public static final String f1070c = xc2.m11247j("EnqueueRunnable");

    /* JADX INFO: renamed from: a */
    public final bx4 f1071a;

    /* JADX INFO: renamed from: b */
    public final bm0 f1072b;

    public as0(bx4 bx4Var) {
        bm0 bm0Var = new bm0(12);
        this.f1071a = bx4Var;
        this.f1072b = bm0Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:137:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:155:0x031d  */
    /* JADX WARN: Code duplicated, block: B:192:0x034a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x019c  */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x02a1, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static boolean m1213a(bx4 bx4Var) throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        List<px4> list;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        tx4 tx4Var;
        UUID uuid;
        ix4 ix4Var;
        WorkDatabase_Impl workDatabase_Impl;
        wx4 wx4VarMo1178u;
        String string;
        Iterator it;
        WorkDatabase_Impl workDatabase_Impl2;
        WorkDatabase_Impl workDatabase_Impl3;
        int i;
        WorkDatabase_Impl workDatabase_Impl4;
        String str;
        char c;
        boolean z8;
        bx4Var.getClass();
        HashSet hashSetM1676b = bx4.m1676b(bx4Var);
        ix4 ix4Var2 = bx4Var.f1839a;
        List list2 = bx4Var.f1842d;
        int i2 = 0;
        String[] strArr = (String[]) hashSetM1676b.toArray(new String[0]);
        String str2 = bx4Var.f1840b;
        int i3 = bx4Var.f1841c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase = ix4Var2.f7591c;
        boolean z9 = strArr != null && strArr.length > 0;
        int i4 = 4;
        if (z9) {
            int length = strArr.length;
            z = false;
            z2 = false;
            z3 = true;
            while (true) {
                if (i2 < length) {
                    String str3 = strArr[i2];
                    tx4 tx4VarM10526h = workDatabase.mo1177t().m10526h(str3);
                    if (tx4VarM10526h == null) {
                        xc2.m11246h().m11250d(f1070c, "Prerequisite " + str3 + " doesn't exist; not enqueuing");
                        z7 = false;
                    } else {
                        int i5 = tx4VarM10526h.f16560b;
                        z3 &= i5 == 3;
                        if (i5 == 4) {
                            z2 = true;
                        } else if (i5 == 6) {
                            z = true;
                        }
                        i2++;
                    }
                }
                z8 = true;
                bx4Var.f1845g = z8;
                return z7;
            }
        }
        z = false;
        z2 = false;
        z3 = true;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        if (zIsEmpty || z9) {
            list = list2;
            z4 = zIsEmpty;
            z5 = false;
            z6 = z5;
            for (px4 px4Var : list) {
                tx4Var = px4Var.f13748b;
                uuid = px4Var.f13747a;
                if (z9 || z3) {
                    tx4Var.f16572n = jCurrentTimeMillis;
                } else if (z2) {
                    tx4Var.f16560b = 4;
                } else if (z) {
                    tx4Var.f16560b = 6;
                } else {
                    tx4Var.f16560b = 5;
                }
                if (tx4Var.f16560b == 1) {
                    z6 = true;
                }
                ux4 ux4VarMo1177t = workDatabase.mo1177t();
                ix4Var2.f7593e.getClass();
                try {
                    if (Build.VERSION.SDK_INT < 26) {
                        l70 l70Var = tx4Var.f16568j;
                        str = tx4Var.f16561c;
                        ix4Var = ix4Var2;
                        if (nz1.m7903b(str, ConstraintTrackingWorker.class.getName()) && (l70Var.f9708d || l70Var.f9709e)) {
                            gf0 gf0Var = new gf0(0);
                            gf0Var.m4149a(tx4Var.f16563e.f6586a);
                            HashMap map = gf0Var.f5838a;
                            map.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                            hf0 hf0Var = new hf0(map);
                            hf0.m4507c(hf0Var);
                            String name = ConstraintTrackingWorker.class.getName();
                            String str4 = tx4Var.f16559a;
                            int i6 = tx4Var.f16560b;
                            String str5 = tx4Var.f16562d;
                            hf0 hf0Var2 = tx4Var.f16564f;
                            long j = tx4Var.f16565g;
                            long j2 = tx4Var.f16566h;
                            long j3 = tx4Var.f16567i;
                            l70 l70Var2 = tx4Var.f16568j;
                            int i7 = tx4Var.f16569k;
                            int i8 = tx4Var.f16570l;
                            long j4 = tx4Var.f16571m;
                            long j5 = tx4Var.f16572n;
                            long j6 = tx4Var.f16573o;
                            long j7 = tx4Var.f16574p;
                            boolean z10 = tx4Var.f16575q;
                            int i9 = tx4Var.f16576r;
                            int i10 = tx4Var.f16577s;
                            int i11 = tx4Var.f16578t;
                            str4.getClass();
                            if (i6 == 0) {
                                throw null;
                            }
                            hf0Var2.getClass();
                            l70Var2.getClass();
                            if (i8 == 0) {
                                throw null;
                            }
                            if (i9 == 0) {
                                throw null;
                            }
                            tx4Var = new tx4(str4, i6, name, str5, hf0Var, hf0Var2, j, j2, j3, l70Var2, i7, i8, j4, j5, j6, j7, z10, i9, i10, i11);
                        }
                        workDatabase_Impl = ux4VarMo1177t.f17334a;
                        workDatabase_Impl.m1615b();
                        workDatabase_Impl.m1616c();
                        ux4VarMo1177t.f17335b.m403e(tx4Var);
                        workDatabase_Impl.m1621m();
                        workDatabase_Impl.m1618j();
                        if (z9) {
                            for (String str6 : strArr) {
                                String string2 = uuid.toString();
                                string2.getClass();
                                yl0 yl0Var = new yl0(string2, str6);
                                bm0 bm0VarMo1172o = workDatabase.mo1172o();
                                workDatabase_Impl4 = (WorkDatabase_Impl) bm0VarMo1172o.f1636b;
                                workDatabase_Impl4.m1615b();
                                workDatabase_Impl4.m1616c();
                                try {
                                    ((am0) bm0VarMo1172o.f1637c).m403e(yl0Var);
                                    workDatabase_Impl4.m1621m();
                                    workDatabase_Impl4.m1618j();
                                } catch (Throwable th) {
                                    workDatabase_Impl4.m1618j();
                                    throw th;
                                }
                            }
                        }
                        wx4VarMo1178u = workDatabase.mo1178u();
                        string = uuid.toString();
                        string.getClass();
                        Set set = px4Var.f13749c;
                        wx4VarMo1178u.getClass();
                        set.getClass();
                        it = set.iterator();
                        while (it.hasNext()) {
                            vx4 vx4Var = new vx4((String) it.next(), string);
                            workDatabase_Impl3 = (WorkDatabase_Impl) wx4VarMo1178u.f18595b;
                            workDatabase_Impl3.m1615b();
                            workDatabase_Impl3.m1616c();
                            try {
                                ((am0) wx4VarMo1178u.f18596c).m403e(vx4Var);
                                workDatabase_Impl3.m1621m();
                                workDatabase_Impl3.m1618j();
                            } catch (Throwable th2) {
                                workDatabase_Impl3.m1618j();
                                throw th2;
                            }
                        }
                        if (!z4) {
                            kx4 kx4VarMo1175r = workDatabase.mo1175r();
                            String string3 = uuid.toString();
                            string3.getClass();
                            jx4 jx4Var = new jx4(str2, string3);
                            workDatabase_Impl2 = (WorkDatabase_Impl) kx4VarMo1175r.f9527a;
                            workDatabase_Impl2.m1615b();
                            workDatabase_Impl2.m1616c();
                            try {
                                ((am0) kx4VarMo1175r.f9528b).m403e(jx4Var);
                                workDatabase_Impl2.m1621m();
                                workDatabase_Impl2.m1618j();
                            } catch (Throwable th3) {
                                workDatabase_Impl2.m1618j();
                                throw th3;
                            }
                        }
                        ix4Var2 = ix4Var;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                    } else {
                        ix4Var = ix4Var2;
                    }
                    ux4VarMo1177t.f17335b.m403e(tx4Var);
                    workDatabase_Impl.m1621m();
                    workDatabase_Impl.m1618j();
                    if (z9) {
                        while (i < r2) {
                            String string4 = uuid.toString();
                            string4.getClass();
                            yl0 yl0Var2 = new yl0(string4, str6);
                            bm0 bm0VarMo1172o2 = workDatabase.mo1172o();
                            workDatabase_Impl4 = (WorkDatabase_Impl) bm0VarMo1172o2.f1636b;
                            workDatabase_Impl4.m1615b();
                            workDatabase_Impl4.m1616c();
                            ((am0) bm0VarMo1172o2.f1637c).m403e(yl0Var2);
                            workDatabase_Impl4.m1621m();
                            workDatabase_Impl4.m1618j();
                        }
                    }
                    wx4VarMo1178u = workDatabase.mo1178u();
                    string = uuid.toString();
                    string.getClass();
                    Set set2 = px4Var.f13749c;
                    wx4VarMo1178u.getClass();
                    set2.getClass();
                    it = set2.iterator();
                    while (it.hasNext()) {
                        vx4 vx4Var2 = new vx4((String) it.next(), string);
                        workDatabase_Impl3 = (WorkDatabase_Impl) wx4VarMo1178u.f18595b;
                        workDatabase_Impl3.m1615b();
                        workDatabase_Impl3.m1616c();
                        ((am0) wx4VarMo1178u.f18596c).m403e(vx4Var2);
                        workDatabase_Impl3.m1621m();
                        workDatabase_Impl3.m1618j();
                    }
                    if (!z4) {
                        kx4 kx4VarMo1175r2 = workDatabase.mo1175r();
                        String string5 = uuid.toString();
                        string5.getClass();
                        jx4 jx4Var2 = new jx4(str2, string5);
                        workDatabase_Impl2 = (WorkDatabase_Impl) kx4VarMo1175r2.f9527a;
                        workDatabase_Impl2.m1615b();
                        workDatabase_Impl2.m1616c();
                        ((am0) kx4VarMo1175r2.f9528b).m403e(jx4Var2);
                        workDatabase_Impl2.m1621m();
                        workDatabase_Impl2.m1618j();
                    }
                    ix4Var2 = ix4Var;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                } catch (Throwable th4) {
                    workDatabase_Impl.m1618j();
                    throw th4;
                }
                workDatabase_Impl = ux4VarMo1177t.f17334a;
                workDatabase_Impl.m1615b();
                workDatabase_Impl.m1616c();
            }
            z7 = z6;
            z8 = true;
        } else {
            ArrayList<sx4> arrayListM10527i = workDatabase.mo1177t().m10527i(str2);
            if (arrayListM10527i.isEmpty()) {
                list = list2;
                z4 = zIsEmpty;
            } else if (i3 == 3 || i3 == 4) {
                bm0 bm0VarMo1172o3 = workDatabase.mo1172o();
                ArrayList arrayList = new ArrayList();
                for (sx4 sx4Var : arrayListM10527i) {
                    String str7 = sx4Var.f15747a;
                    WorkDatabase_Impl workDatabase_Impl5 = (WorkDatabase_Impl) bm0VarMo1172o3.f1636b;
                    List list3 = list2;
                    boolean z11 = zIsEmpty;
                    fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                    if (str7 == null) {
                        fr3VarM3858o.mo3862N(1);
                    } else {
                        fr3VarM3858o.mo3859B(1, str7);
                    }
                    workDatabase_Impl5.m1615b();
                    Cursor cursorM1619k = workDatabase_Impl5.m1619k(fr3VarM3858o);
                    try {
                        boolean z12 = cursorM1619k.moveToFirst() && cursorM1619k.getInt(0) != 0;
                        cursorM1619k.close();
                        fr3VarM3858o.m3866p();
                        if (z12) {
                            c = 3;
                        } else {
                            int i12 = sx4Var.f15748b;
                            c = 3;
                            boolean z13 = z3 & (i12 == 3);
                            if (i12 == 4) {
                                z2 = true;
                            } else if (i12 == 6) {
                                z = true;
                            }
                            arrayList.add(sx4Var.f15747a);
                            z3 = z13;
                        }
                        list2 = list3;
                        zIsEmpty = z11;
                        i4 = 4;
                    } catch (Throwable th5) {
                        cursorM1619k.close();
                        fr3VarM3858o.m3866p();
                        throw th5;
                    }
                }
                list = list2;
                z4 = zIsEmpty;
                List list4 = arrayList;
                list4 = arrayList;
                if (i3 == i4 && (z || z2)) {
                    ux4 ux4VarMo1177t2 = workDatabase.mo1177t();
                    Iterator it2 = ux4VarMo1177t2.m10527i(str2).iterator();
                    while (it2.hasNext()) {
                        ux4VarMo1177t2.m10519a(((sx4) it2.next()).f15747a);
                    }
                    z = false;
                    z2 = false;
                    list4 = Collections.EMPTY_LIST;
                }
                strArr = (String[]) list4.toArray(strArr);
                z9 = strArr.length > 0;
            } else {
                if (i3 == 2) {
                    Iterator it3 = arrayListM10527i.iterator();
                    while (it3.hasNext()) {
                        int i13 = ((sx4) it3.next()).f15748b;
                        z8 = true;
                        if (i13 == 1 || i13 == 2) {
                            z7 = false;
                        }
                    }
                }
                new C2717qv(ix4Var2, str2, 1).run();
                ux4 ux4VarMo1177t3 = workDatabase.mo1177t();
                Iterator it4 = arrayListM10527i.iterator();
                while (it4.hasNext()) {
                    ux4VarMo1177t3.m10519a(((sx4) it4.next()).f15747a);
                }
                list = list2;
                z4 = zIsEmpty;
                z5 = true;
                z6 = z5;
                while (r4.hasNext()) {
                    tx4Var = px4Var.f13748b;
                    uuid = px4Var.f13747a;
                    if (z9) {
                        tx4Var.f16572n = jCurrentTimeMillis;
                    } else {
                        tx4Var.f16572n = jCurrentTimeMillis;
                    }
                    if (tx4Var.f16560b == 1) {
                        z6 = true;
                    }
                    ux4 ux4VarMo1177t4 = workDatabase.mo1177t();
                    ix4Var2.f7593e.getClass();
                    if (Build.VERSION.SDK_INT < 26) {
                        l70 l70Var3 = tx4Var.f16568j;
                        str = tx4Var.f16561c;
                        ix4Var = ix4Var2;
                        if (nz1.m7903b(str, ConstraintTrackingWorker.class.getName())) {
                        }
                        workDatabase_Impl = ux4VarMo1177t4.f17334a;
                        workDatabase_Impl.m1615b();
                        workDatabase_Impl.m1616c();
                        ux4VarMo1177t4.f17335b.m403e(tx4Var);
                        workDatabase_Impl.m1621m();
                        workDatabase_Impl.m1618j();
                        if (z9) {
                            while (i < r2) {
                                String string6 = uuid.toString();
                                string6.getClass();
                                yl0 yl0Var3 = new yl0(string6, str6);
                                bm0 bm0VarMo1172o4 = workDatabase.mo1172o();
                                workDatabase_Impl4 = (WorkDatabase_Impl) bm0VarMo1172o4.f1636b;
                                workDatabase_Impl4.m1615b();
                                workDatabase_Impl4.m1616c();
                                ((am0) bm0VarMo1172o4.f1637c).m403e(yl0Var3);
                                workDatabase_Impl4.m1621m();
                                workDatabase_Impl4.m1618j();
                            }
                        }
                        wx4VarMo1178u = workDatabase.mo1178u();
                        string = uuid.toString();
                        string.getClass();
                        Set set3 = px4Var.f13749c;
                        wx4VarMo1178u.getClass();
                        set3.getClass();
                        it = set3.iterator();
                        while (it.hasNext()) {
                            vx4 vx4Var3 = new vx4((String) it.next(), string);
                            workDatabase_Impl3 = (WorkDatabase_Impl) wx4VarMo1178u.f18595b;
                            workDatabase_Impl3.m1615b();
                            workDatabase_Impl3.m1616c();
                            ((am0) wx4VarMo1178u.f18596c).m403e(vx4Var3);
                            workDatabase_Impl3.m1621m();
                            workDatabase_Impl3.m1618j();
                        }
                        if (!z4) {
                            kx4 kx4VarMo1175r3 = workDatabase.mo1175r();
                            String string7 = uuid.toString();
                            string7.getClass();
                            jx4 jx4Var3 = new jx4(str2, string7);
                            workDatabase_Impl2 = (WorkDatabase_Impl) kx4VarMo1175r3.f9527a;
                            workDatabase_Impl2.m1615b();
                            workDatabase_Impl2.m1616c();
                            ((am0) kx4VarMo1175r3.f9528b).m403e(jx4Var3);
                            workDatabase_Impl2.m1621m();
                            workDatabase_Impl2.m1618j();
                        }
                        ix4Var2 = ix4Var;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                    } else {
                        ix4Var = ix4Var2;
                    }
                    workDatabase_Impl = ux4VarMo1177t4.f17334a;
                    workDatabase_Impl.m1615b();
                    workDatabase_Impl.m1616c();
                    ux4VarMo1177t4.f17335b.m403e(tx4Var);
                    workDatabase_Impl.m1621m();
                    workDatabase_Impl.m1618j();
                    if (z9) {
                        while (i < r2) {
                            String string8 = uuid.toString();
                            string8.getClass();
                            yl0 yl0Var4 = new yl0(string8, str6);
                            bm0 bm0VarMo1172o5 = workDatabase.mo1172o();
                            workDatabase_Impl4 = (WorkDatabase_Impl) bm0VarMo1172o5.f1636b;
                            workDatabase_Impl4.m1615b();
                            workDatabase_Impl4.m1616c();
                            ((am0) bm0VarMo1172o5.f1637c).m403e(yl0Var4);
                            workDatabase_Impl4.m1621m();
                            workDatabase_Impl4.m1618j();
                        }
                    }
                    wx4VarMo1178u = workDatabase.mo1178u();
                    string = uuid.toString();
                    string.getClass();
                    Set set4 = px4Var.f13749c;
                    wx4VarMo1178u.getClass();
                    set4.getClass();
                    it = set4.iterator();
                    while (it.hasNext()) {
                        vx4 vx4Var4 = new vx4((String) it.next(), string);
                        workDatabase_Impl3 = (WorkDatabase_Impl) wx4VarMo1178u.f18595b;
                        workDatabase_Impl3.m1615b();
                        workDatabase_Impl3.m1616c();
                        ((am0) wx4VarMo1178u.f18596c).m403e(vx4Var4);
                        workDatabase_Impl3.m1621m();
                        workDatabase_Impl3.m1618j();
                    }
                    if (!z4) {
                        kx4 kx4VarMo1175r4 = workDatabase.mo1175r();
                        String string9 = uuid.toString();
                        string9.getClass();
                        jx4 jx4Var4 = new jx4(str2, string9);
                        workDatabase_Impl2 = (WorkDatabase_Impl) kx4VarMo1175r4.f9527a;
                        workDatabase_Impl2.m1615b();
                        workDatabase_Impl2.m1616c();
                        ((am0) kx4VarMo1175r4.f9528b).m403e(jx4Var4);
                        workDatabase_Impl2.m1621m();
                        workDatabase_Impl2.m1618j();
                    }
                    ix4Var2 = ix4Var;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                }
                z7 = z6;
                z8 = true;
            }
            z5 = false;
            z6 = z5;
            while (r4.hasNext()) {
                tx4Var = px4Var.f13748b;
                uuid = px4Var.f13747a;
                if (z9) {
                    tx4Var.f16572n = jCurrentTimeMillis;
                } else {
                    tx4Var.f16572n = jCurrentTimeMillis;
                }
                if (tx4Var.f16560b == 1) {
                    z6 = true;
                }
                ux4 ux4VarMo1177t5 = workDatabase.mo1177t();
                ix4Var2.f7593e.getClass();
                if (Build.VERSION.SDK_INT < 26) {
                    l70 l70Var4 = tx4Var.f16568j;
                    str = tx4Var.f16561c;
                    ix4Var = ix4Var2;
                    if (nz1.m7903b(str, ConstraintTrackingWorker.class.getName())) {
                    }
                    workDatabase_Impl = ux4VarMo1177t5.f17334a;
                    workDatabase_Impl.m1615b();
                    workDatabase_Impl.m1616c();
                    ux4VarMo1177t5.f17335b.m403e(tx4Var);
                    workDatabase_Impl.m1621m();
                    workDatabase_Impl.m1618j();
                    if (z9) {
                        while (i < r2) {
                            String string10 = uuid.toString();
                            string10.getClass();
                            yl0 yl0Var5 = new yl0(string10, str6);
                            bm0 bm0VarMo1172o6 = workDatabase.mo1172o();
                            workDatabase_Impl4 = (WorkDatabase_Impl) bm0VarMo1172o6.f1636b;
                            workDatabase_Impl4.m1615b();
                            workDatabase_Impl4.m1616c();
                            ((am0) bm0VarMo1172o6.f1637c).m403e(yl0Var5);
                            workDatabase_Impl4.m1621m();
                            workDatabase_Impl4.m1618j();
                        }
                    }
                    wx4VarMo1178u = workDatabase.mo1178u();
                    string = uuid.toString();
                    string.getClass();
                    Set set5 = px4Var.f13749c;
                    wx4VarMo1178u.getClass();
                    set5.getClass();
                    it = set5.iterator();
                    while (it.hasNext()) {
                        vx4 vx4Var5 = new vx4((String) it.next(), string);
                        workDatabase_Impl3 = (WorkDatabase_Impl) wx4VarMo1178u.f18595b;
                        workDatabase_Impl3.m1615b();
                        workDatabase_Impl3.m1616c();
                        ((am0) wx4VarMo1178u.f18596c).m403e(vx4Var5);
                        workDatabase_Impl3.m1621m();
                        workDatabase_Impl3.m1618j();
                    }
                    if (!z4) {
                        kx4 kx4VarMo1175r5 = workDatabase.mo1175r();
                        String string11 = uuid.toString();
                        string11.getClass();
                        jx4 jx4Var5 = new jx4(str2, string11);
                        workDatabase_Impl2 = (WorkDatabase_Impl) kx4VarMo1175r5.f9527a;
                        workDatabase_Impl2.m1615b();
                        workDatabase_Impl2.m1616c();
                        ((am0) kx4VarMo1175r5.f9528b).m403e(jx4Var5);
                        workDatabase_Impl2.m1621m();
                        workDatabase_Impl2.m1618j();
                    }
                    ix4Var2 = ix4Var;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                } else {
                    ix4Var = ix4Var2;
                }
                workDatabase_Impl = ux4VarMo1177t5.f17334a;
                workDatabase_Impl.m1615b();
                workDatabase_Impl.m1616c();
                ux4VarMo1177t5.f17335b.m403e(tx4Var);
                workDatabase_Impl.m1621m();
                workDatabase_Impl.m1618j();
                if (z9) {
                    while (i < r2) {
                        String string12 = uuid.toString();
                        string12.getClass();
                        yl0 yl0Var6 = new yl0(string12, str6);
                        bm0 bm0VarMo1172o7 = workDatabase.mo1172o();
                        workDatabase_Impl4 = (WorkDatabase_Impl) bm0VarMo1172o7.f1636b;
                        workDatabase_Impl4.m1615b();
                        workDatabase_Impl4.m1616c();
                        ((am0) bm0VarMo1172o7.f1637c).m403e(yl0Var6);
                        workDatabase_Impl4.m1621m();
                        workDatabase_Impl4.m1618j();
                    }
                }
                wx4VarMo1178u = workDatabase.mo1178u();
                string = uuid.toString();
                string.getClass();
                Set set6 = px4Var.f13749c;
                wx4VarMo1178u.getClass();
                set6.getClass();
                it = set6.iterator();
                while (it.hasNext()) {
                    vx4 vx4Var6 = new vx4((String) it.next(), string);
                    workDatabase_Impl3 = (WorkDatabase_Impl) wx4VarMo1178u.f18595b;
                    workDatabase_Impl3.m1615b();
                    workDatabase_Impl3.m1616c();
                    ((am0) wx4VarMo1178u.f18596c).m403e(vx4Var6);
                    workDatabase_Impl3.m1621m();
                    workDatabase_Impl3.m1618j();
                }
                if (!z4) {
                    kx4 kx4VarMo1175r6 = workDatabase.mo1175r();
                    String string13 = uuid.toString();
                    string13.getClass();
                    jx4 jx4Var6 = new jx4(str2, string13);
                    workDatabase_Impl2 = (WorkDatabase_Impl) kx4VarMo1175r6.f9527a;
                    workDatabase_Impl2.m1615b();
                    workDatabase_Impl2.m1616c();
                    ((am0) kx4VarMo1175r6.f9528b).m403e(jx4Var6);
                    workDatabase_Impl2.m1621m();
                    workDatabase_Impl2.m1618j();
                }
                ix4Var2 = ix4Var;
                jCurrentTimeMillis = jCurrentTimeMillis;
            }
            z7 = z6;
            z8 = true;
        }
        bx4Var.f1845g = z8;
        return z7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        bm0 bm0Var = this.f1072b;
        bx4 bx4Var = this.f1071a;
        try {
            bx4Var.getClass();
            ix4 ix4Var = bx4Var.f1839a;
            HashSet hashSet = new HashSet();
            hashSet.addAll(bx4Var.f1843e);
            HashSet hashSetM1676b = bx4.m1676b(bx4Var);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(bx4Var.f1843e);
                    z = false;
                    break;
                } else if (hashSetM1676b.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + bx4Var + ")");
            }
            WorkDatabase workDatabase = ix4Var.f7591c;
            workDatabase.m1616c();
            try {
                boolean zM1213a = m1213a(bx4Var);
                workDatabase.m1621m();
                workDatabase.m1618j();
                if (zM1213a) {
                    x83.m11186a(ix4Var.f7589a, RescheduleReceiver.class, true);
                    vt3.m10736a(ix4Var.f7590b, ix4Var.f7591c, ix4Var.f7593e);
                }
                bm0Var.m1563s(w53.f18066i);
            } catch (Throwable th) {
                workDatabase.m1618j();
                throw th;
            }
        } catch (Throwable th2) {
            bm0Var.m1563s(new s53(th2));
        }
    }
}
