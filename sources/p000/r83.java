package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r83 extends p92 {
    /* JADX INFO: renamed from: d */
    public static jr2 m9477d(Map map) {
        lb4 lb4Var;
        by3 by3Var;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4 = 5;
        Integer num5 = 100;
        Long lM2989e0 = dc0.m2989e0("interval", map);
        Long lM2989e1 = dc0.m2989e0("baseEjectionTime", map);
        Long lM2989e2 = dc0.m2989e0("maxEjectionTime", map);
        Integer numM2985a0 = dc0.m2985a0("maxEjectionPercentage", map);
        Long l = lM2989e0 != null ? lM2989e0 : 10000000000L;
        Long l2 = lM2989e1 != null ? lM2989e1 : 30000000000L;
        Long l3 = lM2989e2 != null ? lM2989e2 : 300000000000L;
        Integer num6 = numM2985a0 != null ? numM2985a0 : 10;
        Map mapM2986b0 = dc0.m2986b0("successRateEjection", map);
        List list = null;
        if (mapM2986b0 != null) {
            Integer numM2985a1 = dc0.m2985a0("stdevFactor", mapM2986b0);
            Integer numM2985a2 = dc0.m2985a0("enforcementPercentage", mapM2986b0);
            Integer numM2985a3 = dc0.m2985a0("minimumHosts", mapM2986b0);
            Integer numM2985a4 = dc0.m2985a0("requestVolume", mapM2986b0);
            Integer num7 = numM2985a1 != null ? numM2985a1 : 1900;
            if (numM2985a2 != null) {
                jd1.m6441n(numM2985a2.intValue() >= 0 && numM2985a2.intValue() <= 100);
                num = numM2985a2;
            } else {
                num = num5;
            }
            if (numM2985a3 != null) {
                jd1.m6441n(numM2985a3.intValue() >= 0);
                num2 = numM2985a3;
            } else {
                num2 = num4;
            }
            if (numM2985a4 != null) {
                jd1.m6441n(numM2985a4.intValue() >= 0);
                num3 = numM2985a4;
            } else {
                num3 = num5;
            }
            lb4Var = new lb4(num7, num, num2, num3, 6);
        } else {
            lb4Var = null;
        }
        Map mapM2986b1 = dc0.m2986b0("failurePercentageEjection", map);
        if (mapM2986b1 != null) {
            Integer num8 = 85;
            Integer num9 = 50;
            Integer numM2985a5 = dc0.m2985a0("threshold", mapM2986b1);
            Integer numM2985a6 = dc0.m2985a0("enforcementPercentage", mapM2986b1);
            Integer numM2985a7 = dc0.m2985a0("minimumHosts", mapM2986b1);
            Integer numM2985a8 = dc0.m2985a0("requestVolume", mapM2986b1);
            if (numM2985a5 != null) {
                jd1.m6441n(numM2985a5.intValue() >= 0 && numM2985a5.intValue() <= 100);
                num8 = numM2985a5;
            }
            if (numM2985a6 != null) {
                jd1.m6441n(numM2985a6.intValue() >= 0 && numM2985a6.intValue() <= 100);
                num5 = numM2985a6;
            }
            if (numM2985a7 != null) {
                jd1.m6441n(numM2985a7.intValue() >= 0);
                num4 = numM2985a7;
            }
            if (numM2985a8 != null) {
                jd1.m6441n(numM2985a8.intValue() >= 0);
                num9 = numM2985a8;
            }
            by3Var = new by3(num8, num5, num4, num9);
        } else {
            by3Var = null;
        }
        List listM2982X = dc0.m2982X("childPolicy", map);
        if (listM2982X != null) {
            dc0.m2971L(listM2982X);
            list = listM2982X;
        }
        List listM10167E = tx3.m10167E(list);
        if (listM10167E == null || listM10167E.isEmpty()) {
            return new jr2(j64.f8226n.m6334h("No child policy in outlier_detection_experimental LB policy: " + map));
        }
        jr2 jr2VarM10165C = tx3.m10165C(listM10167E, q92.m9169a());
        if (jr2VarM10165C.f8631a != null) {
            return jr2VarM10165C;
        }
        sx3 sx3Var = (sx3) jr2VarM10165C.f8632b;
        jd1.m6454z(sx3Var != null);
        jd1.m6454z(sx3Var != null);
        return new jr2(new l83(l, l2, l3, num6, lb4Var, by3Var, sx3Var));
    }

    @Override // p000.p92
    /* JADX INFO: renamed from: a */
    public final String mo4726a() {
        return "outlier_detection_experimental";
    }

    @Override // p000.p92
    /* JADX INFO: renamed from: b */
    public final o92 mo4727b(gk5 gk5Var) {
        return new q83(gk5Var);
    }

    @Override // p000.p92
    /* JADX INFO: renamed from: c */
    public final jr2 mo4728c(Map map) {
        try {
            return m9477d(map);
        } catch (RuntimeException e) {
            return new jr2(j64.f8227o.m6333g(e).m6334h("Failed parsing configuration for outlier_detection_experimental"));
        }
    }
}
