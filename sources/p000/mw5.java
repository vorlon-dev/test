package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mw5 extends se5 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f10851c = 0;

    /* JADX INFO: renamed from: d */
    public final Object f10852d;

    public mw5(v45 v45Var) {
        super("internal.logger");
        this.f10852d = v45Var;
        this.f15407b.put("log", new q66(this, false, true));
        this.f15407b.put("silent", new k06("silent", 1));
        ((se5) this.f15407b.get("silent")).mo3410c("log", new q66(this, true, true));
        this.f15407b.put("unmonitored", new k06("unmonitored", 2));
        ((se5) this.f15407b.get("unmonitored")).mo3410c("log", new q66(this, false, false));
    }

    @Override // p000.se5
    /* JADX INFO: renamed from: g */
    public final mi5 mo386g(lb4 lb4Var, List list) {
        TreeMap treeMap;
        int i = this.f10851c;
        String str = this.f15406a;
        hj5 hj5Var = mi5.f10626n;
        Object obj = this.f10852d;
        String str2 = null;
        switch (i) {
            case 0:
                yk3.m11658u(str, 3, list);
                String strZzc = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(0)).zzc();
                mi5 mi5Var = (mi5) list.get(1);
                bm0 bm0Var = (bm0) lb4Var.f9771c;
                long jM11636B = (long) yk3.m11636B(bm0Var.m1542S(lb4Var, mi5Var).zzd().doubleValue());
                mi5 mi5VarM1542S = bm0Var.m1542S(lb4Var, (mi5) list.get(2));
                HashMap mapM11638D = mi5VarM1542S instanceof eh5 ? yk3.m11638D((eh5) mi5VarM1542S) : new HashMap();
                jf4 jf4Var = (jf4) obj;
                jf4Var.getClass();
                HashMap map = new HashMap();
                for (String str3 : mapM11638D.keySet()) {
                    HashMap map2 = ((i65) jf4Var.f8403b).f7015c;
                    map.put(str3, i65.m4824b(map2.containsKey(str3) ? map2.get(str3) : null, mapM11638D.get(str3), str3));
                }
                ((ArrayList) jf4Var.f8405d).add(new i65(strZzc, jM11636B, map));
                return hj5Var;
            case 1:
                yk3.m11658u("getValue", 2, list);
                mi5 mi5VarM1542S2 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(0));
                mi5 mi5VarM1542S3 = ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(1));
                String strZzc2 = mi5VarM1542S2.zzc();
                se3 se3Var = (se3) obj;
                Map map3 = (Map) ((pt5) se3Var.f15405c).f13674d.get((String) se3Var.f15404b);
                if (map3 != null && map3.containsKey(strZzc2)) {
                    str2 = (String) map3.get(strZzc2);
                }
                return str2 != null ? new ej5(str2) : mi5VarM1542S3;
            case 2:
                return hj5Var;
            case 3:
                try {
                    return im4.m4973C(((kt5) obj).call());
                } catch (Exception unused) {
                    return hj5Var;
                }
            default:
                yk3.m11658u(str, 3, list);
                ((bm0) lb4Var.f9771c).m1542S(lb4Var, (mi5) list.get(0)).zzc();
                mi5 mi5Var2 = (mi5) list.get(1);
                bm0 bm0Var2 = (bm0) lb4Var.f9771c;
                mi5 mi5VarM1542S4 = bm0Var2.m1542S(lb4Var, mi5Var2);
                if (mi5VarM1542S4 instanceof ai5) {
                    mi5 mi5VarM1542S5 = bm0Var2.m1542S(lb4Var, (mi5) list.get(2));
                    if (mi5VarM1542S5 instanceof eh5) {
                        eh5 eh5Var = (eh5) mi5VarM1542S5;
                        HashMap map4 = eh5Var.f4410a;
                        if (map4.containsKey("type")) {
                            String strZzc3 = eh5Var.mo3408a("type").zzc();
                            int iM11635A = map4.containsKey("priority") ? yk3.m11635A(eh5Var.mo3408a("priority").zzd().doubleValue()) : 1000;
                            o76 o76Var = (o76) obj;
                            ai5 ai5Var = (ai5) mi5VarM1542S4;
                            o76Var.getClass();
                            if ("create".equals(strZzc3)) {
                                treeMap = (TreeMap) o76Var.f11655b;
                            } else if ("edit".equals(strZzc3)) {
                                treeMap = (TreeMap) o76Var.f11654a;
                            } else {
                                C0522cg.m1953m("Unknown callback type: ".concat(String.valueOf(strZzc3)));
                            }
                            if (treeMap.containsKey(Integer.valueOf(iM11635A))) {
                                iM11635A = ((Integer) treeMap.lastKey()).intValue() + 1;
                            }
                            treeMap.put(Integer.valueOf(iM11635A), ai5Var);
                            return hj5Var;
                        }
                        C0522cg.m1952l("Undefined rule type");
                    } else {
                        C0522cg.m1952l("Invalid callback params");
                    }
                } else {
                    C0522cg.m1952l("Invalid callback type");
                }
                return null;
        }
    }

    public mw5(jf4 jf4Var) {
        super("internal.eventLogger");
        this.f10852d = jf4Var;
    }

    public mw5(kt5 kt5Var) {
        super("internal.appMetadata");
        this.f10852d = kt5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw5(k06 k06Var, se3 se3Var) {
        super("getValue");
        this.f10852d = se3Var;
    }

    public mw5(o76 o76Var) {
        super("internal.registerCallback");
        this.f10852d = o76Var;
    }
}
