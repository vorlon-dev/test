package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d73 {

    /* JADX INFO: renamed from: a */
    public static final d73 f3497a = new d73();

    private d73() {
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2919a(Map map, List list) {
        int i;
        map.getClass();
        list.getClass();
        kh3 kh3Var = new kh3();
        d73 d73Var = f3497a;
        d73Var.getClass();
        tg2 tg2Var = new tg2();
        tg2Var.putAll(map);
        tg2Var.put("service.name", "OneSignalDeviceSDK");
        tg2 tg2VarM10025b = tg2Var.m10025b();
        kh3 kh3Var2 = new kh3();
        Iterator it = h10.m4381W0(tg2VarM10025b.entrySet(), new c73()).iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            kh3 kh3Var3 = new kh3();
            str.getClass();
            kh3Var3.m6821d(1, v74.m10597K0(str));
            d73Var.getClass();
            kh3 kh3Var4 = new kh3();
            if (str2.length() > 0) {
                kh3Var4.m6821d(1, v74.m10597K0(str2));
            }
            kh3Var3.m6821d(2, kh3Var4.m6819b());
            kh3Var2.m6821d(1, kh3Var3.m6819b());
        }
        kh3Var.m6821d(1, kh3Var2.m6819b());
        kh3 kh3Var5 = new kh3();
        kh3 kh3Var6 = new kh3();
        kh3Var6.m6821d(1, v74.m10597K0("loggerBuilder"));
        kh3Var5.m6821d(1, kh3Var6.m6819b());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            rr0 rr0Var = (rr0) it2.next();
            kh3 kh3Var7 = new kh3();
            kh3Var7.m6820c(i, rr0Var.f14958d);
            kc2 kc2Var = rr0Var.f14955a;
            long jM6723a = kc2Var.m6723a();
            kh3Var7.m6822e(16L);
            kh3Var7.m6822e(jM6723a);
            String strM6724b = kc2Var.m6724b();
            strM6724b.getClass();
            kh3Var7.m6821d(3, v74.m10597K0(strM6724b));
            String str3 = rr0Var.f14956b;
            kh3 kh3Var8 = new kh3();
            if (str3.length() > 0) {
                kh3Var8.m6821d(i, v74.m10597K0(str3));
            }
            kh3Var7.m6821d(5, kh3Var8.m6819b());
            int i2 = 0;
            for (Map.Entry entry2 : h10.m4381W0(rr0Var.f14959e.entrySet(), new b73())) {
                String str4 = (String) entry2.getKey();
                boolean zBooleanValue = ((Boolean) entry2.getValue()).booleanValue();
                if (i2 >= 128) {
                    break;
                }
                kh3 kh3Var9 = new kh3();
                str4.getClass();
                kh3Var9.m6821d(i, v74.m10597K0(str4));
                kh3 kh3Var10 = new kh3();
                kh3 kh3Var11 = kh3Var7;
                long j = zBooleanValue ? 1L : 0L;
                kh3Var10.m6822e(16L);
                kh3Var10.m6822e(j);
                kh3Var9.m6821d(2, kh3Var10.m6819b());
                kh3Var7 = kh3Var11;
                kh3Var7.m6821d(6, kh3Var9.m6819b());
                i2++;
                i = 1;
            }
            for (Map.Entry entry3 : h10.m4381W0(rr0Var.f14957c.entrySet(), new c73())) {
                String str5 = (String) entry3.getKey();
                String strSubstring = (String) entry3.getValue();
                if (i2 >= 128) {
                    break;
                }
                if (strSubstring.length() > 32000) {
                    strSubstring = strSubstring.substring(0, 32000);
                }
                kh3 kh3Var12 = new kh3();
                str5.getClass();
                kh3Var12.m6821d(1, v74.m10597K0(str5));
                d73Var.getClass();
                kh3 kh3Var13 = new kh3();
                if (strSubstring.length() > 0) {
                    kh3Var13.m6821d(1, v74.m10597K0(strSubstring));
                }
                kh3Var12.m6821d(2, kh3Var13.m6819b());
                kh3Var7.m6821d(6, kh3Var12.m6819b());
                i2++;
            }
            kh3Var7.m6820c(11, rr0Var.f14958d);
            kh3Var5.m6821d(2, kh3Var7.m6819b());
            i = 1;
        }
        kh3Var.m6821d(2, kh3Var5.m6819b());
        byte[] bArrM6819b = kh3Var.m6819b();
        kh3 kh3Var14 = new kh3();
        kh3Var14.m6821d(1, bArrM6819b);
        return kh3Var14.m6819b();
    }
}
