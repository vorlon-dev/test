package p000;

import kotlin.AbstractC2425a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r93 implements ho1 {

    /* JADX INFO: renamed from: a */
    public final il1 f14661a;

    public r93(il1 il1Var) {
        il1Var.getClass();
        this.f14661a = il1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: a */
    public final Object m9481a(String str, String str2, z80 z80Var) throws JSONException, C2924vm {
        i93 i93Var;
        r93 r93Var = this;
        if (z80Var instanceof i93) {
            i93Var = (i93) z80Var;
            int i = i93Var.f7073d;
            if ((i & Integer.MIN_VALUE) != 0) {
                i93Var.f7073d = i - Integer.MIN_VALUE;
            } else {
                i93Var = new i93(r93Var, z80Var);
            }
        } else {
            i93Var = new i93(r93Var, z80Var);
        }
        Object objM10688d = i93Var.f7071b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = i93Var.f7073d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10688d);
            qd2.m9187b(gc2.DEBUG, "ParamsBackendService.fetchParams(appId: " + str + ", subscriptionId: " + str2 + ')');
            StringBuilder sb = new StringBuilder("apps/");
            sb.append(str);
            sb.append("/android_params.js");
            String string = sb.toString();
            if (str2 != null) {
                tk1.f16166a.getClass();
                if (!v74.m10604R0(str2, "local-", false)) {
                    string = ba0.m1375n(string, "?player_id=", str2);
                }
            }
            u63 u63Var = new u63("CACHE_KEY_REMOTE_PARAMS", null, null, null, null, 30, null);
            i93Var.f7070a = r93Var;
            i93Var.f7073d = 1;
            objM10688d = ((vi1) r93Var.f14661a).m10688d(string, u63Var, i93Var);
            if (objM10688d == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r93Var = i93Var.f7070a;
            AbstractC2425a.m6890b(objM10688d);
        }
        kj1 kj1Var = (kj1) objM10688d;
        boolean zM6828a = kj1Var.m6828a();
        Integer num = kj1Var.f9266c;
        String str3 = kj1Var.f9265b;
        int i3 = kj1Var.f9264a;
        if (!zM6828a) {
            throw new C2924vm(i3, str3, num);
        }
        try {
            JSONObject jSONObject = new JSONObject(str3 == null ? "" : str3);
            bm3 bm3Var = new bm3();
            gk5.m4211j(jSONObject, "outcomes", new j93(bm3Var, r93Var));
            bm3 bm3Var2 = new bm3();
            gk5.m4211j(jSONObject, "fcm", new k93(bm3Var2));
            bm3 bm3Var3 = new bm3();
            gk5.m4211j(jSONObject, "logging_config", new l93(bm3Var3));
            String strM4190D = gk5.m4190D("android_sender_id", jSONObject);
            Boolean boolM4221y = gk5.m4221y("enterp", jSONObject);
            Boolean boolM4221y2 = gk5.m4221y("jwt_required", jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("chnl_lst");
            Boolean boolM4221y3 = gk5.m4221y("fba", jSONObject);
            Boolean boolM4221y4 = gk5.m4221y("restore_ttl_filter", jSONObject);
            Boolean boolM4221y5 = gk5.m4221y("clear_group_on_summary_click", jSONObject);
            Boolean boolM4221y6 = gk5.m4221y("receive_receipts_enable", jSONObject);
            Boolean boolM4221y7 = gk5.m4221y("disable_gms_missing_prompt", jSONObject);
            Boolean boolM4221y8 = gk5.m4221y("unsubscribe_on_notifications_disabled", jSONObject);
            Boolean boolM4221y9 = gk5.m4221y("location_shared", jSONObject);
            Boolean boolM4221y10 = gk5.m4221y("requires_user_privacy_consent", jSONObject);
            Long lM4189C = gk5.m4189C("oprepo_execution_interval", jSONObject);
            pw1 pw1Var = (pw1) bm3Var.f1638a;
            pw1 pw1Var2 = pw1Var == null ? new pw1(null, null, null, null, null, null, null, 127, null) : pw1Var;
            xv0 xv0Var = (xv0) bm3Var2.f1638a;
            xv0 xv0Var2 = xv0Var == null ? new xv0(null, null, null, 7, null) : xv0Var;
            mn3 mn3Var = (mn3) bm3Var3.f1638a;
            if (mn3Var == null) {
                mn3Var = new mn3(null, false, 3, null);
            }
            return new s93(strM4190D, boolM4221y, boolM4221y2, jSONArrayOptJSONArray, boolM4221y3, boolM4221y4, boolM4221y5, boolM4221y6, boolM4221y7, boolM4221y8, boolM4221y9, boolM4221y10, lM4189C, pw1Var2, xv0Var2, mn3Var);
        } catch (JSONException e) {
            String strM7629e = n32.m7629e(i3, "ParamsBackendService.fetchParams: malformed (non-JSON) response payload, will retry. status=");
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, strM7629e, e);
            throw new C2924vm(i3, str3, num);
        }
    }
}
