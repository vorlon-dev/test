package p000;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qe6 {

    /* JADX INFO: renamed from: a */
    public final String f14120a;

    /* JADX INFO: renamed from: b */
    public final boolean f14121b;

    /* JADX INFO: renamed from: c */
    public final ou5 f14122c;

    /* JADX INFO: renamed from: d */
    public final BitSet f14123d;

    /* JADX INFO: renamed from: e */
    public final BitSet f14124e;

    /* JADX INFO: renamed from: f */
    public final C1478ge f14125f;

    /* JADX INFO: renamed from: g */
    public final C1478ge f14126g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ g95 f14127h;

    public qe6(g95 g95Var, String str, ou5 ou5Var, BitSet bitSet, BitSet bitSet2, C1478ge c1478ge, C1478ge c1478ge2) {
        this.f14127h = g95Var;
        this.f14120a = str;
        this.f14123d = bitSet;
        this.f14124e = bitSet2;
        this.f14125f = c1478ge;
        this.f14126g = new C1478ge(0);
        for (Integer num : (C1312de) c1478ge2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) c1478ge2.get(num));
            this.f14126g.put(num, arrayList);
        }
        this.f14121b = false;
        this.f14122c = ou5Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m9190a(j65 j65Var) {
        int iM3164u;
        switch (j65Var.f8239g) {
            case 0:
                iM3164u = ((dq5) j65Var.f8241i).m3164u();
                break;
            default:
                iM3164u = ((lq5) j65Var.f8241i).m7288u();
                break;
        }
        boolean z = true;
        if (j65Var.f8235c != null) {
            this.f14124e.set(iM3164u, true);
        }
        Boolean bool = j65Var.f8236d;
        if (bool != null) {
            this.f14123d.set(iM3164u, bool.booleanValue());
        }
        if (j65Var.f8237e != null) {
            Integer numValueOf = Integer.valueOf(iM3164u);
            C1478ge c1478ge = this.f14125f;
            Long l = (Long) c1478ge.get(numValueOf);
            long jLongValue = j65Var.f8237e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                c1478ge.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (j65Var.f8238f != null) {
            Integer numValueOf2 = Integer.valueOf(iM3164u);
            C1478ge c1478ge2 = this.f14126g;
            List arrayList = (List) c1478ge2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                c1478ge2.put(numValueOf2, arrayList);
            }
            boolean zM3169z = false;
            switch (j65Var.f8239g) {
                case 0:
                    z = false;
                    break;
            }
            if (z) {
                arrayList.clear();
            }
            ee5.m3374a();
            gu5 gu5Var = (gu5) this.f14127h.f19021a;
            fh5 fh5Var = gu5Var.f6168d;
            sq5 sq5Var = tq5.f16348F0;
            String str = this.f14120a;
            if (fh5Var.m3630Z(str, sq5Var)) {
                switch (j65Var.f8239g) {
                    case 0:
                        zM3169z = ((dq5) j65Var.f8241i).m3169z();
                        break;
                }
                if (zM3169z) {
                    arrayList.clear();
                }
            }
            ee5.m3374a();
            boolean zM3630Z = gu5Var.f6168d.m3630Z(str, sq5Var);
            Long l2 = j65Var.f8238f;
            if (!zM3630Z) {
                arrayList.add(Long.valueOf(l2.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(l2.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    /* JADX INFO: renamed from: b */
    public final zs5 m9191b(int i) {
        ArrayList arrayList;
        List list;
        xs5 xs5VarM12042A = zs5.m12042A();
        xs5VarM12042A.m11220c();
        ((zs5) xs5VarM12042A.f18811b).m12043B(i);
        xs5VarM12042A.m11220c();
        ((zs5) xs5VarM12042A.f18811b).m12046E(this.f14121b);
        ou5 ou5Var = this.f14122c;
        if (ou5Var != null) {
            xs5VarM12042A.m11220c();
            ((zs5) xs5VarM12042A.f18811b).m12045D(ou5Var);
        }
        mu5 mu5VarM8680B = ou5.m8680B();
        ArrayList arrayListM2885u0 = d46.m2885u0(this.f14123d);
        mu5VarM8680B.m11220c();
        ((ou5) mu5VarM8680B.f18811b).m8685F(arrayListM2885u0);
        ArrayList arrayListM2885u1 = d46.m2885u0(this.f14124e);
        mu5VarM8680B.m11220c();
        ((ou5) mu5VarM8680B.f18811b).m8683D(arrayListM2885u1);
        C1478ge c1478ge = this.f14125f;
        if (c1478ge == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(c1478ge.f18035c);
            for (Integer num : (C1312de) c1478ge.keySet()) {
                int iIntValue = num.intValue();
                Long l = (Long) c1478ge.get(num);
                if (l != null) {
                    jt5 jt5VarM7561x = mt5.m7561x();
                    jt5VarM7561x.m11220c();
                    ((mt5) jt5VarM7561x.f18811b).m7566y(iIntValue);
                    long jLongValue = l.longValue();
                    jt5VarM7561x.m11220c();
                    ((mt5) jt5VarM7561x.f18811b).m7567z(jLongValue);
                    arrayList2.add((mt5) jt5VarM7561x.m11222e());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            mu5VarM8680B.m11220c();
            ((ou5) mu5VarM8680B.f18811b).m8687H(arrayList);
        }
        C1478ge c1478ge2 = this.f14126g;
        if (c1478ge2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(c1478ge2.f18035c);
            for (Integer num2 : (C1312de) c1478ge2.keySet()) {
                qu5 qu5VarM9660y = ru5.m9660y();
                int iIntValue2 = num2.intValue();
                qu5VarM9660y.m11220c();
                ((ru5) qu5VarM9660y.f18811b).m9667z(iIntValue2);
                List list2 = (List) c1478ge2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    qu5VarM9660y.m11220c();
                    ((ru5) qu5VarM9660y.f18811b).m9661A(list2);
                }
                arrayList3.add((ru5) qu5VarM9660y.m11222e());
            }
            list = arrayList3;
        }
        mu5VarM8680B.m11220c();
        ((ou5) mu5VarM8680B.f18811b).m8689J(list);
        xs5VarM12042A.m11220c();
        ((zs5) xs5VarM12042A.f18811b).m12044C((ou5) mu5VarM8680B.m11222e());
        return (zs5) xs5VarM12042A.m11222e();
    }

    public qe6(g95 g95Var, String str) {
        this.f14127h = g95Var;
        this.f14120a = str;
        this.f14121b = true;
        this.f14123d = new BitSet();
        this.f14124e = new BitSet();
        this.f14125f = new C1478ge(0);
        this.f14126g = new C1478ge(0);
    }
}
