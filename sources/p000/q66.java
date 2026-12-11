package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q66 extends se5 {

    /* JADX INFO: renamed from: c */
    public final boolean f13907c;

    /* JADX INFO: renamed from: d */
    public final boolean f13908d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ mw5 f13909e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q66(mw5 mw5Var, boolean z, boolean z2) {
        super("log");
        this.f13909e = mw5Var;
        this.f13907c = z;
        this.f13908d = z2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1 A[LOOP:0: B:23:0x0097->B:25:0x00a1, LOOP_END] */
    @Override // p000.se5
    /* JADX INFO: renamed from: g */
    public final mi5 mo386g(lb4 lb4Var, List list) {
        int i;
        int i2;
        String strZzc;
        ArrayList arrayList;
        yk3.m11659v("log", 1, list);
        int size = list.size();
        hj5 hj5Var = mi5.f10626n;
        mw5 mw5Var = this.f13909e;
        if (size == 1) {
            ((v45) mw5Var.f10852d).m10575d(3, ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(0)).zzc(), Collections.EMPTY_LIST, this.f13907c, this.f13908d);
            return hj5Var;
        }
        mi5 mi5Var = (mi5) list.get(0);
        bm0 bm0Var = (bm0) lb4Var.f9771c;
        bm0 bm0Var2 = (bm0) lb4Var.f9771c;
        int iM11635A = yk3.m11635A(bm0Var.m1542S(lb4Var, mi5Var).zzd().doubleValue());
        if (iM11635A != 2) {
            i = 3;
            if (iM11635A == 3) {
                i2 = 1;
            } else if (iM11635A == 5) {
                i2 = 5;
            } else if (iM11635A == 6) {
                i2 = 2;
            }
            strZzc = bm0Var2.m1542S(lb4Var, (mi5) list.get(1)).zzc();
            if (list.size() == 2) {
                ((v45) mw5Var.f10852d).m10575d(i2, strZzc, Collections.EMPTY_LIST, this.f13907c, this.f13908d);
                return hj5Var;
            }
            arrayList = new ArrayList();
            for (int i3 = 2; i3 < Math.min(list.size(), 5); i3++) {
                arrayList.add(bm0Var2.m1542S(lb4Var, (mi5) list.get(i3)).zzc());
            }
            ((v45) mw5Var.f10852d).m10575d(i2, strZzc, arrayList, this.f13907c, this.f13908d);
            return hj5Var;
        }
        i = 4;
        i2 = i;
        strZzc = bm0Var2.m1542S(lb4Var, (mi5) list.get(1)).zzc();
        if (list.size() == 2) {
            ((v45) mw5Var.f10852d).m10575d(i2, strZzc, Collections.EMPTY_LIST, this.f13907c, this.f13908d);
            return hj5Var;
        }
        arrayList = new ArrayList();
        while (i3 < Math.min(list.size(), 5)) {
            arrayList.add(bm0Var2.m1542S(lb4Var, (mi5) list.get(i3)).zzc());
        }
        ((v45) mw5Var.f10852d).m10575d(i2, strZzc, arrayList, this.f13907c, this.f13908d);
        return hj5Var;
    }
}
