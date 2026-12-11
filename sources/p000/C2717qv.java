package p000;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: renamed from: qv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2717qv extends AbstractRunnableC0521cf {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f14411c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ix4 f14412d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f14413e;

    public /* synthetic */ C2717qv(ix4 ix4Var, Object obj, int i) {
        this.f14411c = i;
        this.f14412d = ix4Var;
        this.f14413e = obj;
    }

    @Override // p000.AbstractRunnableC0521cf
    /* JADX INFO: renamed from: d */
    public final void mo1940d() {
        int i = this.f14411c;
        Object obj = this.f14413e;
        ix4 ix4Var = this.f14412d;
        switch (i) {
            case 0:
                WorkDatabase workDatabase = ix4Var.f7591c;
                workDatabase.m1616c();
                try {
                    AbstractRunnableC0521cf.m1937a(ix4Var, ((UUID) obj).toString());
                    workDatabase.m1621m();
                    workDatabase.m1618j();
                    vt3.m10736a(ix4Var.f7590b, ix4Var.f7591c, ix4Var.f7593e);
                    return;
                } catch (Throwable th) {
                    workDatabase.m1618j();
                    throw th;
                }
            default:
                WorkDatabase workDatabase2 = ix4Var.f7591c;
                workDatabase2.m1616c();
                try {
                    Iterator it = workDatabase2.mo1177t().m10525g((String) obj).iterator();
                    while (it.hasNext()) {
                        AbstractRunnableC0521cf.m1937a(ix4Var, (String) it.next());
                    }
                    workDatabase2.m1621m();
                    return;
                } finally {
                    workDatabase2.m1618j();
                }
        }
    }
}
