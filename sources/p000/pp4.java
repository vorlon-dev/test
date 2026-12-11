package p000;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.AbstractC2425a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pp4 implements xp1 {

    /* JADX INFO: renamed from: a */
    public final il1 f13583a;

    public pp4(il1 il1Var) {
        il1Var.getClass();
        this.f13583a = il1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: a */
    public final Object m8922a(String str, LinkedHashMap linkedHashMap, ArrayList arrayList, zg3 zg3Var, String str2, z80 z80Var) throws JSONException, C2924vm {
        mp4 mp4Var;
        if (z80Var instanceof mp4) {
            mp4Var = (mp4) z80Var;
            int i = mp4Var.f10730c;
            if ((i & Integer.MIN_VALUE) != 0) {
                mp4Var.f10730c = i - Integer.MIN_VALUE;
            } else {
                mp4Var = new mp4(this, z80Var);
            }
        } else {
            mp4Var = new mp4(this, z80Var);
        }
        Object objM10691g = mp4Var.f10728a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = mp4Var.f10730c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10691g);
            JSONObject jSONObject = new JSONObject();
            if (!linkedHashMap.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                gk5.m4219v(jSONObject2, linkedHashMap);
                jSONObject.put("identity", jSONObject2);
            }
            if (!arrayList.isEmpty()) {
                x02.f18642a.getClass();
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(x02.m11149c((e94) it.next()));
                }
                jSONObject.put("subscriptions", jSONArray);
            }
            if (zg3Var.f20509a != null || zg3Var.f20510b != null || zg3Var.f20511c != null || zg3Var.f20512d != null || zg3Var.f20513e != null || zg3Var.f20514f != null) {
                x02.f18642a.getClass();
                jSONObject.put("properties", x02.m11148b(zg3Var));
            }
            jSONObject.put("refresh_device_metadata", true);
            String strM7633i = n32.m7633i("apps/", str, "/users");
            u63 u63Var = new u63(null, null, null, null, str2, 15, null);
            mp4Var.f10730c = 1;
            objM10691g = ((vi1) this.f13583a).m10691g(strM7633i, jSONObject, u63Var, mp4Var);
            if (objM10691g == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM10691g);
        }
        kj1 kj1Var = (kj1) objM10691g;
        boolean zM6828a = kj1Var.m6828a();
        String str3 = kj1Var.f9265b;
        if (!zM6828a) {
            throw new C2924vm(kj1Var.f9264a, str3, kj1Var.f9266c);
        }
        x02 x02Var = x02.f18642a;
        str3.getClass();
        JSONObject jSONObject3 = new JSONObject(str3);
        x02Var.getClass();
        return x02.m11147a(jSONObject3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public final Object m8923b(String str, String str2, String str3, String str4, z80 z80Var) throws C2924vm {
        np4 np4Var;
        if (z80Var instanceof np4) {
            np4Var = (np4) z80Var;
            int i = np4Var.f11297c;
            if ((i & Integer.MIN_VALUE) != 0) {
                np4Var.f11297c = i - Integer.MIN_VALUE;
            } else {
                np4Var = new np4(this, z80Var);
            }
        } else {
            np4Var = new np4(this, z80Var);
        }
        Object objM10688d = np4Var.f11295a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = np4Var.f11297c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10688d);
            u63 u63Var = new u63(null, null, null, null, str4, 15, null);
            np4Var.f11297c = 1;
            objM10688d = ((vi1) this.f13583a).m10688d("apps/" + str + "/users/by/" + str2 + '/' + str3, u63Var, np4Var);
            if (objM10688d == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM10688d);
        }
        kj1 kj1Var = (kj1) objM10688d;
        boolean zM6828a = kj1Var.m6828a();
        String str5 = kj1Var.f9265b;
        if (!zM6828a) {
            throw new C2924vm(kj1Var.f9264a, str5, kj1Var.f9266c);
        }
        x02 x02Var = x02.f18642a;
        JSONObject jSONObject = new JSONObject(str5);
        x02Var.getClass();
        return x02.m11147a(jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: c */
    public final Object m8924c(String str, String str2, String str3, zg3 zg3Var, boolean z, vg3 vg3Var, String str4, z80 z80Var) throws JSONException, C2924vm {
        op4 op4Var;
        if (z80Var instanceof op4) {
            op4Var = (op4) z80Var;
            int i = op4Var.f12829c;
            if ((i & Integer.MIN_VALUE) != 0) {
                op4Var.f12829c = i - Integer.MIN_VALUE;
            } else {
                op4Var = new op4(this, z80Var);
            }
        } else {
            op4Var = new op4(this, z80Var);
        }
        Object objM10690f = op4Var.f12827a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = op4Var.f12829c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10690f);
            JSONObject jSONObjectPut = new JSONObject().put("refresh_device_metadata", z);
            if (zg3Var.f20509a != null || zg3Var.f20510b != null || zg3Var.f20511c != null || zg3Var.f20512d != null || zg3Var.f20513e != null || zg3Var.f20514f != null) {
                x02.f18642a.getClass();
                jSONObjectPut.put("properties", x02.m11148b(zg3Var));
            }
            Long l = vg3Var.f17672a;
            List list = vg3Var.f17675d;
            BigDecimal bigDecimal = vg3Var.f17674c;
            Integer num = vg3Var.f17673b;
            if (l != null || num != null || bigDecimal != null || list != null) {
                x02.f18642a.getClass();
                JSONObject jSONObject = new JSONObject();
                Long l2 = vg3Var.f17672a;
                if (l2 != null) {
                    jSONObject.put("session_time", l2);
                }
                if (num != null) {
                    jSONObject.put("session_count", num);
                }
                String string = bigDecimal != null ? bigDecimal.toString() : null;
                if (string != null) {
                    jSONObject.put("amount_spent", string);
                }
                w02 w02Var = w02.f18003a;
                w02Var.getClass();
                if (list != null) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObject2 = (JSONObject) w02Var.invoke(it.next());
                        if (jSONObject2 != null) {
                            jSONArray.put(jSONObject2);
                        }
                    }
                    jSONObject.put("purchases", jSONArray);
                }
                jSONObjectPut.put("deltas", jSONObject);
            }
            jSONObjectPut.getClass();
            u63 u63Var = new u63(null, null, null, null, str4, 15, null);
            op4Var.f12829c = 1;
            objM10690f = ((vi1) this.f13583a).m10690f("apps/" + str + "/users/by/" + str2 + '/' + str3, jSONObjectPut, u63Var, op4Var);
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
        JSONObject jSONObject3 = str5 != null ? new JSONObject(str5) : null;
        String strM4190D = jSONObject3 != null ? gk5.m4190D("ryw_token", jSONObject3) : null;
        Long lM4189C = jSONObject3 != null ? gk5.m4189C("ryw_delay", jSONObject3) : null;
        if (strM4190D != null) {
            return new yr3(strM4190D, lM4189C);
        }
        return null;
    }
}
