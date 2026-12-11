package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f70 {

    /* JADX INFO: renamed from: a */
    public final g70 f4860a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f4861b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f4862c;

    /* JADX INFO: renamed from: d */
    public Object f4863d;

    /* JADX INFO: renamed from: e */
    public jf4 f4864e;

    public f70(g70 g70Var) {
        g70Var.getClass();
        this.f4860a = g70Var;
        this.f4861b = new ArrayList();
        this.f4862c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo3563a(tx4 tx4Var);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo3564b(Object obj);

    /* JADX INFO: renamed from: c */
    public final void m3565c(Iterable iterable) {
        iterable.getClass();
        this.f4861b.clear();
        this.f4862c.clear();
        ArrayList arrayList = this.f4861b;
        for (Object obj : iterable) {
            if (mo3563a((tx4) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = this.f4861b;
        ArrayList arrayList3 = this.f4862c;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((tx4) it.next()).f16559a);
        }
        boolean zIsEmpty = this.f4861b.isEmpty();
        g70 g70Var = this.f4860a;
        if (zIsEmpty) {
            g70Var.m4060b(this);
        } else {
            g70Var.getClass();
            synchronized (g70Var.f5669c) {
                try {
                    if (g70Var.f5670d.add(this)) {
                        if (g70Var.f5670d.size() == 1) {
                            g70Var.f5671e = g70Var.mo4059a();
                            xc2.m11246h().m11249c(h70.f6402a, g70Var.getClass().getSimpleName() + ": initial state = " + g70Var.f5671e);
                            g70Var.mo4062d();
                        }
                        Object obj2 = g70Var.f5671e;
                        this.f4863d = obj2;
                        m3566d(this.f4864e, obj2);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        m3566d(this.f4864e, this.f4863d);
    }

    /* JADX INFO: renamed from: d */
    public final void m3566d(jf4 jf4Var, Object obj) {
        if (this.f4861b.isEmpty() || jf4Var == null) {
            return;
        }
        if (obj == null || mo3564b(obj)) {
            ArrayList arrayList = this.f4861b;
            arrayList.getClass();
            synchronized (jf4Var.f8405d) {
                zw4 zw4Var = (zw4) jf4Var.f8403b;
                if (zw4Var != null) {
                    zw4Var.mo1187b(arrayList);
                    Unit unit = Unit.INSTANCE;
                }
            }
            return;
        }
        ArrayList arrayList2 = this.f4861b;
        arrayList2.getClass();
        synchronized (jf4Var.f8405d) {
            try {
                ArrayList<tx4> arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (jf4Var.m6476a(((tx4) obj2).f16559a)) {
                        arrayList3.add(obj2);
                    }
                }
                for (tx4 tx4Var : arrayList3) {
                    xc2.m11246h().m11249c(ax4.f1186a, "Constraints met for " + tx4Var);
                }
                zw4 zw4Var2 = (zw4) jf4Var.f8403b;
                if (zw4Var2 != null) {
                    zw4Var2.mo1188e(arrayList3);
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
