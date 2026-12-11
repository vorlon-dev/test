package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.auth.Constants;
import io.flutter.plugins.urllauncher.WebViewActivity;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class i53 {
    /* JADX INFO: renamed from: a */
    public static HashMap m4814a(ct1 ct1Var) {
        HashMap map = new HashMap();
        map.put("message", m4815b(ct1Var.f3258a));
        dt1 dt1Var = ct1Var.f3259b;
        HashMap map2 = new HashMap();
        map2.put("action_id", dt1Var.f3892b);
        map2.put(WebViewActivity.URL_EXTRA, dt1Var.f3894d);
        map2.put("closing_message", Boolean.valueOf(dt1Var.f3899i));
        map.put("result", map2);
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m4815b(pl1 pl1Var) {
        HashMap map = new HashMap();
        map.put("message_id", ((at1) pl1Var).f1080a);
        return map;
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList m4816c(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objM4817d = jSONArray.get(i);
            if (objM4817d instanceof JSONArray) {
                objM4817d = m4816c((JSONArray) objM4817d);
            } else if (objM4817d instanceof JSONObject) {
                objM4817d = m4817d((JSONObject) objM4817d);
            }
            arrayList.add(objM4817d);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static HashMap m4817d(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        if (jSONObject != null && jSONObject != JSONObject.NULL) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.isNull(next)) {
                    Object objM4817d = jSONObject.get(next);
                    if (objM4817d instanceof JSONArray) {
                        objM4817d = m4816c((JSONArray) objM4817d);
                    } else if (objM4817d instanceof JSONObject) {
                        objM4817d = m4817d((JSONObject) objM4817d);
                    }
                    map.put(next, objM4817d);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public static HashMap m4818e(vu2 vu2Var) {
        HashMap map = new HashMap();
        map.put("notification", m4819f(vu2Var.f17870a));
        wu2 wu2Var = vu2Var.f17871b;
        HashMap map2 = new HashMap();
        map2.put("action_id", wu2Var.f18554a);
        map2.put(WebViewActivity.URL_EXTRA, wu2Var.f18555b);
        map.put("result", map2);
        return map;
    }

    /* JADX INFO: renamed from: f */
    public static HashMap m4819f(tm1 tm1Var) {
        HashMap map = new HashMap();
        map.put("androidNotificationId", Integer.valueOf(((ou2) tm1Var).f12920c));
        ou2 ou2Var = (ou2) tm1Var;
        if (ou2Var.f12919b != null) {
            map.put("groupKey", ou2Var.f12935r);
            map.put("groupMessage", ou2Var.f12936s);
            ArrayList arrayList = new ArrayList();
            Iterator it = ou2Var.f12919b.iterator();
            while (it.hasNext()) {
                arrayList.add(m4819f((tm1) it.next()));
            }
            map.put("groupedNotifications", arrayList);
        }
        map.put("notificationId", ou2Var.f12921d);
        map.put(LinkHeader.Parameters.Title, ou2Var.f12924g);
        String str = ou2Var.f12925h;
        if (str != null) {
            map.put(TtmlNode.TAG_BODY, str);
        }
        String str2 = ou2Var.f12927j;
        if (str2 != null) {
            map.put("smallIcon", str2);
        }
        String str3 = ou2Var.f12928k;
        if (str3 != null) {
            map.put("largeIcon", str3);
        }
        String str4 = ou2Var.f12929l;
        if (str4 != null) {
            map.put("bigPicture", str4);
        }
        String str5 = ou2Var.f12930m;
        if (str5 != null) {
            map.put("smallIconAccentColor", str5);
        }
        String str6 = ou2Var.f12931n;
        if (str6 != null) {
            map.put("launchUrl", str6);
        }
        String str7 = ou2Var.f12932o;
        if (str7 != null) {
            map.put("sound", str7);
        }
        String str8 = ou2Var.f12933p;
        if (str8 != null) {
            map.put("ledColor", str8);
        }
        map.put("lockScreenVisibility", Integer.valueOf(ou2Var.f12934q));
        String str9 = ou2Var.f12935r;
        if (str9 != null) {
            map.put("groupKey", str9);
        }
        String str10 = ou2Var.f12936s;
        if (str10 != null) {
            map.put("groupMessage", str10);
        }
        String str11 = ou2Var.f12938u;
        if (str11 != null) {
            map.put("fromProjectNumber", str11);
        }
        String str12 = ou2Var.f12940w;
        if (str12 != null) {
            map.put("collapseId", str12);
        }
        map.put("priority", Integer.valueOf(ou2Var.f12941x));
        JSONObject jSONObject = ou2Var.f12926i;
        if (jSONObject != null && jSONObject.length() > 0) {
            map.put("additionalData", m4817d(ou2Var.f12926i));
        }
        ArrayList<yj1> arrayList2 = ou2Var.f12937t;
        if (arrayList2 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (yj1 yj1Var : arrayList2) {
                HashMap map2 = new HashMap();
                map2.put(TtmlNode.ATTR_ID, ((ou2.C2629a) yj1Var).f12944a);
                ou2.C2629a c2629a = (ou2.C2629a) yj1Var;
                map2.put("text", c2629a.f12945b);
                map2.put("icon", c2629a.f12946c);
                arrayList3.add(map2);
            }
            map.put("buttons", arrayList3);
        }
        map.put("rawPayload", ou2Var.f12917A);
        return map;
    }

    /* JADX INFO: renamed from: g */
    public static HashMap m4820g(qp4 qp4Var) {
        HashMap map = new HashMap();
        xp4 xp4Var = qp4Var.f14309a;
        HashMap map2 = new HashMap();
        String str = xp4Var.f19113a;
        if (str.isEmpty()) {
            str = null;
        }
        String str2 = xp4Var.f19114b;
        String str3 = str2.isEmpty() ? null : str2;
        map2.put("onesignalId", str);
        map2.put("externalId", str3);
        map.put("current", map2);
        return map;
    }

    /* JADX INFO: renamed from: h */
    public static HashMap m4821h(fj3 fj3Var) {
        HashMap map = new HashMap();
        map.put(Constants.TOKEN, fj3Var.f5087b);
        map.put(TtmlNode.ATTR_ID, fj3Var.f5086a);
        map.put("optedIn", Boolean.valueOf(fj3Var.f5088c));
        return map;
    }
}
