package p000;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kq1 implements kl1 {

    /* JADX INFO: renamed from: a */
    public final il1 f9406a;

    public kq1(il1 il1Var) {
        il1Var.getClass();
        this.f9406a = il1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public final Object m6901a(String str, String str2, String str3, String str4, String str5, z80 z80Var) throws C2924vm {
        iq1 iq1Var;
        if (z80Var instanceof iq1) {
            iq1Var = (iq1) z80Var;
            int i = iq1Var.f7473c;
            if ((i & Integer.MIN_VALUE) != 0) {
                iq1Var.f7473c = i - Integer.MIN_VALUE;
            } else {
                iq1Var = new iq1(this, z80Var);
            }
        } else {
            iq1Var = new iq1(this, z80Var);
        }
        Object objM10689e = iq1Var.f7471a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = iq1Var.f7473c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10689e);
            StringBuilder sb = new StringBuilder("apps/");
            sb.append(str);
            sb.append("/users/by/");
            sb.append(str2);
            sb.append('/');
            String strM7636l = n32.m7636l(sb, str3, "/identity/", str4);
            u63 u63Var = new u63(null, null, null, null, str5, 15, null);
            iq1Var.f7473c = 1;
            vi1 vi1Var = (vi1) this.f9406a;
            objM10689e = vi1Var.m10689e(strM7636l, "DELETE", null, ((e60) vi1Var.f17713c.m10556a()).getHttpTimeout(), u63Var, iq1Var);
            if (objM10689e == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM10689e);
        }
        kj1 kj1Var = (kj1) objM10689e;
        if (kj1Var.m6828a()) {
            return Unit.INSTANCE;
        }
        throw new C2924vm(kj1Var.f9264a, kj1Var.f9265b, kj1Var.f9266c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public final Object m6902b(String str, String str2, String str3, Map map, String str4, z80 z80Var) throws JSONException, C2924vm {
        jq1 jq1Var;
        if (z80Var instanceof jq1) {
            jq1Var = (jq1) z80Var;
            int i = jq1Var.f8620c;
            if ((i & Integer.MIN_VALUE) != 0) {
                jq1Var.f8620c = i - Integer.MIN_VALUE;
            } else {
                jq1Var = new jq1(this, z80Var);
            }
        } else {
            jq1Var = new jq1(this, z80Var);
        }
        Object objM10690f = jq1Var.f8618a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = jq1Var.f8620c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10690f);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            gk5.m4219v(jSONObject2, map);
            JSONObject jSONObjectPut = jSONObject.put("identity", jSONObject2);
            jSONObjectPut.getClass();
            u63 u63Var = new u63(null, null, null, null, str4, 15, null);
            jq1Var.f8620c = 1;
            objM10690f = ((vi1) this.f9406a).m10690f("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/identity", jSONObjectPut, u63Var, jq1Var);
            if (objM10690f == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM10690f);
        }
        kj1 kj1Var = (kj1) objM10690f;
        boolean zM6828a = kj1Var.m6828a();
        String str5 = kj1Var.f9265b;
        if (!zM6828a) {
            throw new C2924vm(kj1Var.f9264a, str5, kj1Var.f9266c);
        }
        str5.getClass();
        JSONObject jSONObject3 = new JSONObject(str5).getJSONObject("identity");
        jSONObject3.getClass();
        HashMap mapM4193G = gk5.m4193G(jSONObject3);
        LinkedHashMap linkedHashMap = new LinkedHashMap(jh2.m6505K(mapM4193G.size()));
        for (Map.Entry entry : mapM4193G.entrySet()) {
            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return linkedHashMap;
    }
}
