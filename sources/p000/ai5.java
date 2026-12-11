package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ai5 extends se5 {

    /* JADX INFO: renamed from: c */
    public final ArrayList f370c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f371d;

    /* JADX INFO: renamed from: e */
    public final lb4 f372e;

    public ai5(String str, ArrayList arrayList, List list, lb4 lb4Var) {
        super(str);
        this.f370c = new ArrayList();
        this.f372e = lb4Var;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f370c.add(((mi5) it.next()).zzc());
            }
        }
        this.f371d = new ArrayList(list);
    }

    @Override // p000.se5, p000.mi5
    /* JADX INFO: renamed from: f */
    public final mi5 mo385f() {
        return new ai5(this);
    }

    @Override // p000.se5
    /* JADX INFO: renamed from: g */
    public final mi5 mo386g(lb4 lb4Var, List list) {
        hj5 hj5Var;
        lb4 lb4VarM7135u = this.f372e.m7135u();
        bm0 bm0Var = (bm0) lb4VarM7135u.f9771c;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f370c;
            int size = arrayList.size();
            hj5Var = mi5.f10626n;
            if (i >= size) {
                break;
            }
            if (i < list.size()) {
                lb4VarM7135u.m7140z((String) arrayList.get(i), ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(i)));
            } else {
                lb4VarM7135u.m7140z((String) arrayList.get(i), hj5Var);
            }
            i++;
        }
        for (mi5 mi5Var : this.f371d) {
            mi5 mi5VarM1542S = bm0Var.m1542S(lb4VarM7135u, mi5Var);
            if (mi5VarM1542S instanceof xi5) {
                mi5VarM1542S = bm0Var.m1542S(lb4VarM7135u, mi5Var);
            }
            if (mi5VarM1542S instanceof gc5) {
                return ((gc5) mi5VarM1542S).f5775a;
            }
        }
        return hj5Var;
    }

    public ai5(ai5 ai5Var) {
        super(ai5Var.f15406a);
        ArrayList arrayList = new ArrayList(ai5Var.f370c.size());
        this.f370c = arrayList;
        arrayList.addAll(ai5Var.f370c);
        ArrayList arrayList2 = new ArrayList(ai5Var.f371d.size());
        this.f371d = arrayList2;
        arrayList2.addAll(ai5Var.f371d);
        this.f372e = ai5Var.f372e;
    }
}
