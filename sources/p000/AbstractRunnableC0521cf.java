package p000;

import androidx.work.impl.WorkDatabase;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.Lock;

/* JADX INFO: renamed from: cf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRunnableC0521cf implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2216a;

    /* JADX INFO: renamed from: b */
    public final Object f2217b;

    public AbstractRunnableC0521cf() {
        this.f2216a = 1;
        this.f2217b = new bm0(12);
    }

    /* JADX INFO: renamed from: a */
    public static void m1937a(ix4 ix4Var, String str) {
        by4 by4Var;
        boolean z;
        WorkDatabase workDatabase = ix4Var.f7591c;
        ux4 ux4VarMo1177t = workDatabase.mo1177t();
        bm0 bm0VarMo1172o = workDatabase.mo1172o();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int iM10524f = ux4VarMo1177t.m10524f(str2);
            if (iM10524f != 3 && iM10524f != 4) {
                ux4VarMo1177t.m10531m(6, str2);
            }
            linkedList.addAll(bm0VarMo1172o.m1558n(str2));
        }
        lg3 lg3Var = ix4Var.f7594f;
        synchronized (lg3Var.f9897A) {
            try {
                xc2.m11246h().m11249c(lg3.f9896B, "Processor cancelling " + str);
                lg3Var.f9907y.add(str);
                by4Var = (by4) lg3Var.f9903f.remove(str);
                z = by4Var != null;
                if (by4Var == null) {
                    by4Var = (by4) lg3Var.f9904v.remove(str);
                }
                if (by4Var != null) {
                    lg3Var.f9905w.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        lg3.m7193b(str, by4Var);
        if (z) {
            lg3Var.m7199g();
        }
        Iterator it = ix4Var.f7593e.iterator();
        while (it.hasNext()) {
            ((tt3) it.next()).mo7712a(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1938b();

    /* JADX INFO: renamed from: c */
    public abstract void mo1939c();

    /* JADX INFO: renamed from: d */
    public abstract void mo1940d();

    /* JADX INFO: renamed from: e */
    public abstract void mo1941e();

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2216a;
        Object obj = this.f2217b;
        switch (i) {
            case 0:
                C1313df c1313df = (C1313df) obj;
                try {
                    if (c1313df.f3626x == null) {
                        throw new IOException("Unable to perform write due to unavailable sink.");
                    }
                    mo1938b();
                    return;
                } catch (Exception e) {
                    c1313df.f3621d.m6669o(e);
                    return;
                }
            case 1:
                bm0 bm0Var = (bm0) obj;
                try {
                    mo1940d();
                    bm0Var.m1563s(w53.f18066i);
                    return;
                } catch (Throwable th) {
                    bm0Var.m1563s(new s53(th));
                    return;
                }
            case 2:
                l80 l80Var = (l80) obj;
                l80 l80VarM7110a = l80Var.m7110a();
                try {
                    mo1939c();
                    return;
                } finally {
                    l80Var.m7111c(l80VarM7110a);
                }
            default:
                z25 z25Var = (z25) obj;
                Lock lock = z25Var.f20248b;
                Lock lock2 = z25Var.f20248b;
                lock.lock();
                try {
                    try {
                        if (!Thread.interrupted()) {
                            mo1941e();
                        }
                        break;
                    } catch (RuntimeException e2) {
                        a35 a35Var = z25Var.f20247a.f6326e;
                        a35Var.sendMessage(a35Var.obtainMessage(2, e2));
                        break;
                    }
                    return;
                } finally {
                    lock2.unlock();
                }
        }
    }

    public /* synthetic */ AbstractRunnableC0521cf(Object obj, int i) {
        this.f2216a = i;
        this.f2217b = obj;
    }
}
