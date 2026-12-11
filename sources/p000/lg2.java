package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lg2 {

    /* JADX INFO: renamed from: a */
    public final jg2 f9890a;

    /* JADX INFO: renamed from: b */
    public final Map f9891b;

    /* JADX INFO: renamed from: c */
    public final Map f9892c;

    /* JADX INFO: renamed from: d */
    public final kq3 f9893d;

    /* JADX INFO: renamed from: e */
    public final Object f9894e;

    /* JADX INFO: renamed from: f */
    public final Map f9895f;

    public lg2(jg2 jg2Var, HashMap map, HashMap map2, kq3 kq3Var, Object obj, Map map3) {
        this.f9890a = jg2Var;
        this.f9891b = ba0.m1383v(map);
        this.f9892c = ba0.m1383v(map2);
        this.f9893d = kq3Var;
        this.f9894e = obj;
        this.f9895f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    /* JADX INFO: renamed from: a */
    public static lg2 m7191a(Map map, boolean z, int i, int i2, Object obj) {
        kq3 kq3Var;
        Map mapM2986b0;
        kq3 kq3Var2;
        if (z) {
            if (map == null || (mapM2986b0 = dc0.m2986b0("retryThrottling", map)) == null) {
                kq3Var2 = null;
            } else {
                float fFloatValue = dc0.m2984Z("maxTokens", mapM2986b0).floatValue();
                float fFloatValue2 = dc0.m2984Z("tokenRatio", mapM2986b0).floatValue();
                jd1.m6401A(fFloatValue > 0.0f, "maxToken should be greater than zero");
                jd1.m6401A(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
                kq3Var2 = new kq3(fFloatValue, fFloatValue2);
            }
            kq3Var = kq3Var2;
        } else {
            kq3Var = null;
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map mapM2986b1 = map == null ? null : dc0.m2986b0("healthCheckConfig", map);
        List<Map> listM2982X = dc0.m2982X("methodConfig", map);
        if (listM2982X == null) {
            listM2982X = null;
        } else {
            dc0.m2971L(listM2982X);
        }
        if (listM2982X == null) {
            return new lg2(null, map2, map3, kq3Var, obj, mapM2986b1);
        }
        jg2 jg2Var = null;
        for (Map map4 : listM2982X) {
            jg2 jg2Var2 = new jg2(map4, z, i, i2);
            List<Map> listM2982X2 = dc0.m2982X("name", map4);
            if (listM2982X2 == null) {
                listM2982X2 = null;
            } else {
                dc0.m2971L(listM2982X2);
            }
            if (listM2982X2 != null && !listM2982X2.isEmpty()) {
                for (Map map5 : listM2982X2) {
                    String strM2988d0 = dc0.m2988d0("service", map5);
                    String strM2988d1 = dc0.m2988d0(Constants.METHOD, map5);
                    if (vx5.m10777r(strM2988d0)) {
                        jd1.m6437l(strM2988d1, "missing service name for method %s", vx5.m10777r(strM2988d1));
                        jd1.m6437l(map, "Duplicate default method config in service config %s", jg2Var == null);
                        jg2Var = jg2Var2;
                    } else if (vx5.m10777r(strM2988d1)) {
                        jd1.m6437l(strM2988d0, "Duplicate service %s", !map3.containsKey(strM2988d0));
                        map3.put(strM2988d0, jg2Var2);
                    } else {
                        String strM9859a = sl2.m9859a(strM2988d0, strM2988d1);
                        jd1.m6437l(strM9859a, "Duplicate method name %s", !map2.containsKey(strM9859a));
                        map2.put(strM9859a, jg2Var2);
                    }
                }
            }
        }
        return new lg2(jg2Var, map2, map3, kq3Var, obj, mapM2986b1);
    }

    /* JADX INFO: renamed from: b */
    public final kg2 m7192b() {
        if (this.f9892c.isEmpty() && this.f9891b.isEmpty() && this.f9890a == null) {
            return null;
        }
        return new kg2(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lg2.class == obj.getClass()) {
            lg2 lg2Var = (lg2) obj;
            if (tx3.m10184l(this.f9890a, lg2Var.f9890a) && tx3.m10184l(this.f9891b, lg2Var.f9891b) && tx3.m10184l(this.f9892c, lg2Var.f9892c) && tx3.m10184l(this.f9893d, lg2Var.f9893d) && tx3.m10184l(this.f9894e, lg2Var.f9894e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9890a, this.f9891b, this.f9892c, this.f9893d, this.f9894e});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f9890a, "defaultMethodConfig");
        u11VarM9565A.m10230b(this.f9891b, "serviceMethodMap");
        u11VarM9565A.m10230b(this.f9892c, "serviceMap");
        u11VarM9565A.m10230b(this.f9893d, "retryThrottling");
        u11VarM9565A.m10230b(this.f9894e, "loadBalancingConfig");
        return u11VarM9565A.toString();
    }
}
