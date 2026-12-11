package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p84 implements ip1 {

    /* JADX INFO: renamed from: a */
    public final il1 f13256a;

    public p84(il1 il1Var) {
        il1Var.getClass();
        this.f13256a = il1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: a */
    public final Object m8798a(String str, String str2, String str3, e94 e94Var, String str4, z80 z80Var) throws JSONException, C2924vm {
        k84 k84Var;
        if (z80Var instanceof k84) {
            k84Var = (k84) z80Var;
            int i = k84Var.f9010c;
            if ((i & Integer.MIN_VALUE) != 0) {
                k84Var.f9010c = i - Integer.MIN_VALUE;
            } else {
                k84Var = new k84(this, z80Var);
            }
        } else {
            k84Var = new k84(this, z80Var);
        }
        Object objM10691g = k84Var.f9008a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = k84Var.f9010c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10691g);
            x02.f18642a.getClass();
            JSONObject jSONObjectPut = new JSONObject().put("subscription", x02.m11149c(e94Var));
            jSONObjectPut.getClass();
            u63 u63Var = new u63(null, null, null, null, str4, 15, null);
            k84Var.f9010c = 1;
            objM10691g = ((vi1) this.f13256a).m10691g("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/subscriptions", jSONObjectPut, u63Var, k84Var);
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
        String str5 = kj1Var.f9265b;
        if (!zM6828a) {
            throw new C2924vm(kj1Var.f9264a, str5, kj1Var.f9266c);
        }
        JSONObject jSONObject = str5 != null ? new JSONObject(str5) : null;
        JSONObject jSONObjectM4188B = jSONObject != null ? gk5.m4188B("subscription", jSONObject) : null;
        if (jSONObjectM4188B == null || !jSONObjectM4188B.has(TtmlNode.ATTR_ID)) {
            return null;
        }
        String strM4190D = gk5.m4190D("ryw_token", jSONObject);
        return new c93(jSONObjectM4188B.getString(TtmlNode.ATTR_ID), strM4190D != null ? new yr3(strM4190D, gk5.m4189C("ryw_delay", jSONObject)) : null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: b */
    public final Object m8799b(String str, String str2, String str3, z80 z80Var) throws C2924vm {
        l84 l84Var;
        if (z80Var instanceof l84) {
            l84Var = (l84) z80Var;
            int i = l84Var.f9736c;
            if ((i & Integer.MIN_VALUE) != 0) {
                l84Var.f9736c = i - Integer.MIN_VALUE;
            } else {
                l84Var = new l84(this, z80Var);
            }
        } else {
            l84Var = new l84(this, z80Var);
        }
        l84 l84Var2 = l84Var;
        Object objM10689e = l84Var2.f9734a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = l84Var2.f9736c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10689e);
            String strM7634j = n32.m7634j("apps/", str, "/subscriptions/", str2);
            u63 u63Var = new u63(null, null, null, null, str3, 15, null);
            l84Var2.f9736c = 1;
            vi1 vi1Var = (vi1) this.f13256a;
            objM10689e = vi1Var.m10689e(strM7634j, "DELETE", null, ((e60) vi1Var.f17713c.m10556a()).getHttpTimeout(), u63Var, l84Var2);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m8800c(String str, String str2, z80 z80Var) throws JSONException, C2924vm {
        m84 m84Var;
        if (z80Var instanceof m84) {
            m84Var = (m84) z80Var;
            int i = m84Var.f10415c;
            if ((i & Integer.MIN_VALUE) != 0) {
                m84Var.f10415c = i - Integer.MIN_VALUE;
            } else {
                m84Var = new m84(this, z80Var);
            }
        } else {
            m84Var = new m84(this, z80Var);
        }
        Object objM10688d = m84Var.f10413a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = m84Var.f10415c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10688d);
            String strM10664q = vc4.m10664q("apps/", str, "/subscriptions/", str2, "/user/identity");
            m84Var.f10415c = 1;
            objM10688d = ((vi1) this.f13256a).m10688d(strM10664q, null, m84Var);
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
        String str3 = kj1Var.f9265b;
        if (!zM6828a) {
            throw new C2924vm(kj1Var.f9264a, str3, kj1Var.f9266c);
        }
        str3.getClass();
        JSONObject jSONObjectM4188B = gk5.m4188B("identity", new JSONObject(str3));
        if (jSONObjectM4188B == null) {
            return nr0.f11321a;
        }
        HashMap mapM4193G = gk5.m4193G(jSONObjectM4188B);
        LinkedHashMap linkedHashMap = new LinkedHashMap(jh2.m6505K(mapM4193G.size()));
        for (Map.Entry entry : mapM4193G.entrySet()) {
            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: d */
    public final Object m8801d(String str, String str2, String str3, String str4, String str5, z80 z80Var) throws JSONException, C2924vm {
        n84 n84Var;
        if (z80Var instanceof n84) {
            n84Var = (n84) z80Var;
            int i = n84Var.f11033c;
            if ((i & Integer.MIN_VALUE) != 0) {
                n84Var.f11033c = i - Integer.MIN_VALUE;
            } else {
                n84Var = new n84(this, z80Var);
            }
        } else {
            n84Var = new n84(this, z80Var);
        }
        Object objM10690f = n84Var.f11031a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = n84Var.f11033c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10690f);
            JSONObject jSONObjectPut = new JSONObject().put("identity", new JSONObject().put(str3, str4));
            String strM10664q = vc4.m10664q("apps/", str, "/subscriptions/", str2, "/owner");
            jSONObjectPut.getClass();
            u63 u63Var = new u63(null, null, null, null, str5, 15, null);
            n84Var.f11033c = 1;
            objM10690f = ((vi1) this.f13256a).m10690f(strM10664q, jSONObjectPut, u63Var, n84Var);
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
        if (kj1Var.m6828a()) {
            return Unit.INSTANCE;
        }
        throw new C2924vm(kj1Var.f9264a, kj1Var.f9265b, kj1Var.f9266c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: e */
    public final Object m8802e(String str, String str2, e94 e94Var, String str3, z80 z80Var) throws JSONException, C2924vm {
        o84 o84Var;
        if (z80Var instanceof o84) {
            o84Var = (o84) z80Var;
            int i = o84Var.f11666c;
            if ((i & Integer.MIN_VALUE) != 0) {
                o84Var.f11666c = i - Integer.MIN_VALUE;
            } else {
                o84Var = new o84(this, z80Var);
            }
        } else {
            o84Var = new o84(this, z80Var);
        }
        Object objM10690f = o84Var.f11664a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = o84Var.f11666c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10690f);
            JSONObject jSONObject = new JSONObject();
            x02.f18642a.getClass();
            JSONObject jSONObjectPut = jSONObject.put("subscription", x02.m11149c(e94Var));
            jSONObjectPut.getClass();
            u63 u63Var = new u63(null, null, null, null, str3, 15, null);
            o84Var.f11666c = 1;
            objM10690f = ((vi1) this.f13256a).m10690f("apps/" + str + "/subscriptions/" + str2, jSONObjectPut, u63Var, o84Var);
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
        String str4 = kj1Var.f9265b;
        if (!zM6828a) {
            throw new C2924vm(kj1Var.f9264a, str4, kj1Var.f9266c);
        }
        JSONObject jSONObject2 = str4 != null ? new JSONObject(str4) : null;
        String strM4190D = jSONObject2 != null ? gk5.m4190D("ryw_token", jSONObject2) : null;
        Long lM4189C = jSONObject2 != null ? gk5.m4189C("ryw_delay", jSONObject2) : null;
        if (strM4190D != null) {
            return new yr3(strM4190D, lM4189C);
        }
        return null;
    }
}
