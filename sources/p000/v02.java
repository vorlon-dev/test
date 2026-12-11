package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v02 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public static final v02 f17391a = new v02();

    public v02() {
        super(1);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // p000.n91
    public final Object invoke(Object obj) {
        g94 g94Var;
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.getClass();
        g94.C1472a c1472a = g94.Companion;
        String string = jSONObject.getString("type");
        string.getClass();
        c1472a.getClass();
        for (g94 g94Var2 : g94.values()) {
            if (v74.m10599M0(g94Var2.m4080a(), string, true)) {
                g94Var = g94Var2;
                if (g94Var != null) {
                    return new e94(jSONObject.getString(TtmlNode.ATTR_ID), g94Var, gk5.m4190D(Constants.TOKEN, jSONObject), gk5.m4221y("enabled", jSONObject), gk5.m4187A("notification_types", jSONObject), gk5.m4190D("sdk", jSONObject), gk5.m4190D("device_model", jSONObject), gk5.m4190D("device_os", jSONObject), gk5.m4221y("rooted", jSONObject), gk5.m4187A("net_type", jSONObject), gk5.m4190D("carrier", jSONObject), gk5.m4190D("app_version", jSONObject));
                }
                return null;
            }
        }
        g94Var = null;
        if (g94Var != null) {
            return new e94(jSONObject.getString(TtmlNode.ATTR_ID), g94Var, gk5.m4190D(Constants.TOKEN, jSONObject), gk5.m4221y("enabled", jSONObject), gk5.m4187A("notification_types", jSONObject), gk5.m4190D("sdk", jSONObject), gk5.m4190D("device_model", jSONObject), gk5.m4190D("device_os", jSONObject), gk5.m4221y("rooted", jSONObject), gk5.m4187A("net_type", jSONObject), gk5.m4190D("carrier", jSONObject), gk5.m4190D("app_version", jSONObject));
        }
        return null;
    }
}
