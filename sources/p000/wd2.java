package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wd2 {

    /* JADX INFO: renamed from: a */
    public static final wd2 f18242a = new wd2();

    private wd2() {
    }

    /* JADX INFO: renamed from: a */
    public static void m10980a(b94 b94Var, boolean z) {
        o94 o94Var = z ? o94.SUBSCRIBED : o94.UNSUBSCRIBE;
        b94Var.m3700z("status", o94Var != null ? o94Var.toString() : null, "HYDRATE", false);
        fm2.m3685v(b94Var, "optedIn", z, 8);
    }

    /* JADX INFO: renamed from: b */
    public static void m10981b(be2 be2Var, md0 md0Var, mq1 mq1Var, xg3 xg3Var) {
        Map mapM6513S;
        be2Var.getClass();
        md0Var.getClass();
        zg3 zg3Var = md0Var.f10512b;
        lq1 lq1Var = (lq1) mq1Var.m10556a();
        for (Map.Entry entry : jh2.m6508N(be2Var.getAliases$com_onesignal_core(), md0Var.f10511a).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            if (!o74.m7986g1(str) && !str.equals("onesignal_id") && !str.equals("external_id")) {
                fm2.m3679E(lq1Var, str, str2, 8);
            }
        }
        wg3 wg3Var = (wg3) xg3Var.m10556a();
        String str3 = zg3Var.f20510b;
        if (str3 != null) {
            fm2.m3679E(wg3Var, "language", str3, 8);
        }
        String str4 = zg3Var.f20512d;
        if (str4 != null) {
            fm2.m3679E(wg3Var, "country", str4, 8);
        }
        Map map = zg3Var.f20509a;
        if (map == null) {
            map = nr0.f11321a;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : map.entrySet()) {
            String str5 = (String) entry2.getKey();
            String str6 = (String) entry2.getValue();
            c93 c93Var = str6 != null ? new c93(str5, str6) : null;
            if (c93Var != null) {
                arrayList.add(c93Var);
            }
        }
        ch2 tags = wg3Var.getTags();
        Map<String, String> tags$com_onesignal_core = be2Var.getTags$com_onesignal_core();
        tags$com_onesignal_core.getClass();
        if (tags$com_onesignal_core.isEmpty()) {
            mapM6513S = jh2.m6513S(arrayList);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(tags$com_onesignal_core);
            jh2.m6511Q(linkedHashMap, arrayList);
            mapM6513S = linkedHashMap;
        }
        for (Map.Entry entry3 : mapM6513S.entrySet()) {
            fm2.m3679E(tags, (String) entry3.getKey(), (String) entry3.getValue(), 8);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m10982c(String str) {
        str.getClass();
        return str.equals("__profile_email") || str.equals("__profile_sms");
    }

    /* JADX INFO: renamed from: d */
    public static void m10983d(e94 e94Var, String str, c94 c94Var, Boolean bool) {
        Object next;
        String str2 = e94Var.f4161a;
        String str3 = e94Var.f4163c;
        if (str3 != null) {
            str = str3;
        }
        p94 p94VarM10984e = m10984e(e94Var.f4162b);
        if (str2 == null || str == null || p94VarM10984e == null) {
            return;
        }
        boolean z = p94VarM10984e == p94.EMAIL;
        u83.f16831a.getClass();
        String strM10335a = u83.m10335a(str);
        Iterator it = c94Var.m7277i().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            b94 b94Var = (b94) next;
            if (b94Var.getType() == p94VarM10984e && (v74.m10599M0(b94Var.getAddress(), str, z) || nz1.m7903b(b94Var.getAddress(), strM10335a))) {
                break;
            }
        }
        b94 b94Var2 = (b94) next;
        if (b94Var2 != null) {
            fm2.m3679E(b94Var2, TtmlNode.ATTR_ID, str2, 8);
            if (bool != null) {
                m10980a(b94Var2, bool.booleanValue());
                return;
            }
            return;
        }
        b94 b94Var3 = new b94();
        fm2.m3679E(b94Var3, TtmlNode.ATTR_ID, str2, 12);
        b94Var3.m1351J(p94VarM10984e);
        fm2.m3679E(b94Var3, "address", str, 12);
        m10980a(b94Var3, bool != null ? bool.booleanValue() : true);
        c94Var.m7273a(b94Var3, "HYDRATE");
    }

    /* JADX INFO: renamed from: e */
    public static p94 m10984e(g94 g94Var) {
        int i = g94Var == null ? -1 : vd2.f17604a[g94Var.ordinal()];
        if (i == 1) {
            return p94.EMAIL;
        }
        if (i != 2) {
            return null;
        }
        return p94.SMS;
    }
}
