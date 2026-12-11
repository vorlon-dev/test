package p000;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vt3 {

    /* JADX INFO: renamed from: a */
    public static final String f17858a = xc2.m11247j("Schedulers");

    /* JADX INFO: renamed from: a */
    public static void m10736a(k04 k04Var, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        ux4 ux4VarMo1177t = workDatabase.mo1177t();
        workDatabase.m1616c();
        try {
            ArrayList arrayListM10521c = ux4VarMo1177t.m10521c(k04Var.f8832c);
            ArrayList arrayListM10520b = ux4VarMo1177t.m10520b();
            if (arrayListM10521c.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = arrayListM10521c.iterator();
                while (it.hasNext()) {
                    ux4VarMo1177t.m10528j(jCurrentTimeMillis, ((tx4) it.next()).f16559a);
                }
            }
            workDatabase.m1621m();
            workDatabase.m1618j();
            if (arrayListM10521c.size() > 0) {
                tx4[] tx4VarArr = (tx4[]) arrayListM10521c.toArray(new tx4[arrayListM10521c.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    tt3 tt3Var = (tt3) it2.next();
                    if (tt3Var.mo7714d()) {
                        tt3Var.mo7713c(tx4VarArr);
                    }
                }
            }
            if (arrayListM10520b.size() > 0) {
                tx4[] tx4VarArr2 = (tx4[]) arrayListM10520b.toArray(new tx4[arrayListM10520b.size()]);
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    tt3 tt3Var2 = (tt3) it3.next();
                    if (!tt3Var2.mo7714d()) {
                        tt3Var2.mo7713c(tx4VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.m1618j();
            throw th;
        }
    }
}
