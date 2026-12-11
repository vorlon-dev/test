package p000;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lx5 extends eh5 {

    /* JADX INFO: renamed from: b */
    public final jf4 f10258b;

    public lx5(jf4 jf4Var) {
        this.f10258b = jf4Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.eh5, p000.mi5
    /* JADX INFO: renamed from: b */
    public final mi5 mo3409b(String str, lb4 lb4Var, ArrayList arrayList) {
        int iHashCode = str.hashCode();
        jf4 jf4Var = this.f10258b;
        switch (iHashCode) {
            case 21624207:
                if (str.equals("getEventName")) {
                    yk3.m11658u("getEventName", 0, arrayList);
                    return new ej5(((i65) jf4Var.f8404c).f7013a);
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    yk3.m11658u("getTimestamp", 0, arrayList);
                    return new jd5(Double.valueOf(((i65) jf4Var.f8404c).f7014b));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    yk3.m11658u("getParamValue", 1, arrayList);
                    String strZzc = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzc();
                    HashMap map = ((i65) jf4Var.f8404c).f7015c;
                    return im4.m4973C(map.containsKey(strZzc) ? map.get(strZzc) : null);
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    yk3.m11658u("getParams", 0, arrayList);
                    HashMap map2 = ((i65) jf4Var.f8404c).f7015c;
                    eh5 eh5Var = new eh5();
                    for (String str2 : map2.keySet()) {
                        eh5Var.mo3410c(str2, im4.m4973C(map2.get(str2)));
                    }
                    return eh5Var;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    yk3.m11658u("setParamValue", 2, arrayList);
                    String strZzc2 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0)).zzc();
                    mi5 mi5VarM1542S = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(1));
                    i65 i65Var = (i65) jf4Var.f8404c;
                    Object objM11637C = yk3.m11637C(mi5VarM1542S);
                    HashMap map3 = i65Var.f7015c;
                    if (objM11637C == null) {
                        map3.remove(strZzc2);
                        return mi5VarM1542S;
                    }
                    map3.put(strZzc2, i65.m4824b(map3.get(strZzc2), objM11637C, strZzc2));
                    return mi5VarM1542S;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    yk3.m11658u("setEventName", 1, arrayList);
                    mi5 mi5VarM1542S2 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) arrayList.get(0));
                    if (mi5.f10626n.equals(mi5VarM1542S2) || mi5.f10627o.equals(mi5VarM1542S2)) {
                        C0522cg.m1952l("Illegal event name");
                        return null;
                    }
                    ((i65) jf4Var.f8404c).f7013a = mi5VarM1542S2.zzc();
                    return new ej5(mi5VarM1542S2.zzc());
                }
                break;
        }
        return super.mo3409b(str, lb4Var, arrayList);
    }
}
