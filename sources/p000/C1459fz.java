package p000;

import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;

/* JADX INFO: renamed from: fz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1459fz implements ix3, h93 {

    /* JADX INFO: renamed from: a */
    public final C1501gz f5464a = new C1501gz();

    /* JADX INFO: renamed from: b */
    public final ca1 f5465b;

    public C1459fz(n91 n91Var) {
        this.f5465b = n91Var;
    }

    @Override // p000.ix3
    /* JADX INFO: renamed from: b */
    public r42 mo1548b(d42 d42Var) {
        Object obj = this.f5464a.get(lh0.m7202A(d42Var));
        obj.getClass();
        br2 br2Var = (br2) obj;
        Object c2673pu = br2Var.f1687a.get();
        if (c2673pu == null) {
            synchronized (br2Var) {
                c2673pu = br2Var.f1687a.get();
                if (c2673pu == null) {
                    c2673pu = new C2673pu((r42) ((n91) this.f5465b).invoke(d42Var));
                    br2Var.f1687a = new SoftReference(c2673pu);
                }
            }
        }
        return ((C2673pu) c2673pu).f13682a;
    }

    @Override // p000.h93
    /* JADX INFO: renamed from: c */
    public Object mo3982c(d42 d42Var, ArrayList arrayList) {
        Object objM1370i;
        Object obj = this.f5464a.get(lh0.m7202A(d42Var));
        obj.getClass();
        br2 br2Var = (br2) obj;
        Object g93Var = br2Var.f1687a.get();
        if (g93Var == null) {
            synchronized (br2Var) {
                g93Var = br2Var.f1687a.get();
                if (g93Var == null) {
                    g93Var = new g93();
                    br2Var.f1687a = new SoftReference(g93Var);
                }
            }
        }
        g93 g93Var2 = (g93) g93Var;
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new w42((s42) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = g93Var2.f5704a;
        Object obj2 = concurrentHashMap.get(arrayList2);
        if (obj2 == null) {
            try {
                objM1370i = Result.m12273constructorimpl((r42) ((ba1) this.f5465b).invoke(d42Var, arrayList));
            } catch (Throwable th) {
                objM1370i = ba0.m1370i(th);
            }
            Result resultM12272boximpl = Result.m12272boximpl(objM1370i);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(arrayList2, resultM12272boximpl);
            obj2 = objPutIfAbsent == null ? resultM12272boximpl : objPutIfAbsent;
        }
        obj2.getClass();
        return ((Result) obj2).m12282unboximpl();
    }

    public C1459fz(ba1 ba1Var) {
        this.f5465b = ba1Var;
    }
}
