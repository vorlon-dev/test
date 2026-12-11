package p000;

import java.util.ArrayList;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qs1 implements ll1 {

    /* JADX INFO: renamed from: a */
    public final il1 f14369a;

    /* JADX INFO: renamed from: b */
    public final xk1 f14370b;

    /* JADX INFO: renamed from: c */
    public final zs1 f14371c;

    /* JADX INFO: renamed from: d */
    public int f14372d;

    public qs1(il1 il1Var, xk1 xk1Var, zs1 zs1Var) {
        il1Var.getClass();
        xk1Var.getClass();
        zs1Var.getClass();
        this.f14369a = il1Var;
        this.f14370b = xk1Var;
        this.f14371c = zs1Var;
    }

    /* JADX INFO: renamed from: h */
    public static void m9348h(int i, String str, String str2) {
        String str3 = "Encountered a " + i + " error while attempting in-app message " + str + " request: " + str2;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.INFO, str3, null);
    }

    /* JADX INFO: renamed from: i */
    public static void m9349i(String str, String str2) {
        String strM7634j = n32.m7634j("Successful post for in-app message ", str, " request: ", str2);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM7634j, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x0110  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0143  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x015a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String, l91, qs1, yr3] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0134 -> B:53:0x0137). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x013d -> B:53:0x0137). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m9350a(java.lang.String r19, p000.yr3 r20, p000.l91 r21, java.lang.String r22, p000.z80 r23) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qs1.m9350a(java.lang.String, yr3, l91, java.lang.String, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public final Object m9351b(String str, l91 l91Var, String str2, z80 z80Var) throws C2924vm {
        fs1 fs1Var;
        if (z80Var instanceof fs1) {
            fs1Var = (fs1) z80Var;
            int i = fs1Var.f5361d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fs1Var.f5361d = i - Integer.MIN_VALUE;
            } else {
                fs1Var = new fs1(this, z80Var);
            }
        } else {
            fs1Var = new fs1(this, z80Var);
        }
        Object objM10688d = fs1Var.f5359b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = fs1Var.f5361d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10688d);
            u63 u63Var = new u63(null, null, null, (Long) l91Var.invoke(), str2, 7, null);
            fs1Var.f5358a = this;
            fs1Var.f5361d = 1;
            objM10688d = ((vi1) this.f14369a).m10688d(str, u63Var, fs1Var);
            if (objM10688d == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = fs1Var.f5358a;
            AbstractC2425a.m6890b(objM10688d);
        }
        kj1 kj1Var = (kj1) objM10688d;
        boolean zM6828a = kj1Var.m6828a();
        int i3 = kj1Var.f9264a;
        String str3 = kj1Var.f9265b;
        if (zM6828a) {
            JSONObject jSONObject = str3 != null ? new JSONObject(str3) : null;
            if (jSONObject != null) {
                return this.m9354e(jSONObject);
            }
        } else {
            ss2.f15676a.getClass();
            if (ss2.m9906a(i3) == ss2.EnumC2806a.UNAUTHORIZED) {
                throw new C2924vm(i3, str3, kj1Var.f9266c);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m9352c(String str, String str2, String str3, z80 z80Var) {
        gs1 gs1Var;
        String string;
        int i;
        if (z80Var instanceof gs1) {
            gs1Var = (gs1) z80Var;
            int i2 = gs1Var.f6109d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gs1Var.f6109d = i2 - Integer.MIN_VALUE;
            } else {
                gs1Var = new gs1(this, z80Var);
            }
        } else {
            gs1Var = new gs1(this, z80Var);
        }
        Object objM10688d = gs1Var.f6107b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = gs1Var.f6109d;
        if (i3 == 0) {
            AbstractC2425a.m6890b(objM10688d);
            if (str3 == null) {
                String strM7632h = n32.m7632h("Unable to find a variant for in-app message ", str2);
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, strM7632h, null);
                string = null;
            } else {
                StringBuilder sbM10666s = vc4.m10666s("in_app_messages/", str2, "/variants/", str3, "/html?app_id=");
                sbM10666s.append(str);
                string = sbM10666s.toString();
            }
            if (string == null) {
                return new pb1(null, false);
            }
            gs1Var.f6106a = this;
            gs1Var.f6109d = 1;
            objM10688d = ((vi1) this.f14369a).m10688d(string, null, gs1Var);
            if (objM10688d == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = gs1Var.f6106a;
            AbstractC2425a.m6890b(objM10688d);
        }
        kj1 kj1Var = (kj1) objM10688d;
        boolean zM6828a = kj1Var.m6828a();
        int i4 = kj1Var.f9264a;
        String str4 = kj1Var.f9265b;
        if (zM6828a) {
            this.f14372d = 0;
            str4.getClass();
            return new pb1(this.f14371c.m12039a(new JSONObject(str4)), false);
        }
        this.getClass();
        m9348h(i4, "html", str4);
        ss2.f15676a.getClass();
        if (ss2.m9906a(i4) != ss2.EnumC2806a.RETRYABLE || (i = this.f14372d) >= ss2.f15677b) {
            this.f14372d = 0;
            return new pb1(null, false);
        }
        this.f14372d = i + 1;
        return new pb1(null, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m9353d(String str, String str2, z80 z80Var) {
        hs1 hs1Var;
        if (z80Var instanceof hs1) {
            hs1Var = (hs1) z80Var;
            int i = hs1Var.f6773d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hs1Var.f6773d = i - Integer.MIN_VALUE;
            } else {
                hs1Var = new hs1(this, z80Var);
            }
        } else {
            hs1Var = new hs1(this, z80Var);
        }
        Object objM10688d = hs1Var.f6771b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = hs1Var.f6773d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10688d);
            hs1Var.f6770a = this;
            hs1Var.f6773d = 1;
            objM10688d = ((vi1) this.f14369a).m10688d("in_app_messages/device_preview?preview_id=" + str2 + "&app_id=" + str, null, hs1Var);
            if (objM10688d == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = hs1Var.f6770a;
            AbstractC2425a.m6890b(objM10688d);
        }
        kj1 kj1Var = (kj1) objM10688d;
        boolean zM6828a = kj1Var.m6828a();
        String str3 = kj1Var.f9265b;
        if (zM6828a) {
            str3.getClass();
            return this.f14371c.m12039a(new JSONObject(str3));
        }
        int i3 = kj1Var.f9264a;
        this.getClass();
        m9348h(i3, "html", str3);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m9354e(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("in_app_messages")) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("in_app_messages");
        jSONArray.getClass();
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            jSONObject2.getClass();
            at1 at1Var = new at1(jSONObject2, this.f14371c.f20718a);
            if (at1Var.f1080a != null) {
                arrayList.add(at1Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: f */
    public final Object m9355f(String str, String str2, yr3 yr3Var, nu1 nu1Var, z80 z80Var) {
        is1 is1Var;
        if (z80Var instanceof is1) {
            is1Var = (is1) z80Var;
            int i = is1Var.f7512w;
            if ((i & Integer.MIN_VALUE) != 0) {
                is1Var.f7512w = i - Integer.MIN_VALUE;
            } else {
                is1Var = new is1(this, z80Var);
            }
        } else {
            is1Var = new is1(this, z80Var);
        }
        is1 is1Var2 = is1Var;
        Object obj = is1Var2.f7510f;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = is1Var2.f7512w;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            Long l = yr3Var.f19955b;
            long jLongValue = l != null ? l.longValue() : 500L;
            is1Var2.f7505a = this;
            is1Var2.f7506b = str;
            is1Var2.f7507c = str2;
            is1Var2.f7508d = yr3Var;
            is1Var2.f7509e = nu1Var;
            is1Var2.f7512w = 1;
            if (t93.m9976k(jLongValue, is1Var2) != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        nu1Var = is1Var2.f7509e;
        yr3Var = is1Var2.f7508d;
        str2 = is1Var2.f7507c;
        str = is1Var2.f7506b;
        this = is1Var2.f7505a;
        AbstractC2425a.m6890b(obj);
        String strM10664q = vc4.m10664q("apps/", str, "/subscriptions/", str2, "/iams");
        is1Var2.f7505a = null;
        is1Var2.f7506b = null;
        is1Var2.f7507c = null;
        is1Var2.f7508d = null;
        is1Var2.f7509e = null;
        is1Var2.f7512w = 2;
        Object objM9350a = this.m9350a(strM10664q, yr3Var, nu1Var, null, is1Var2);
        return objM9350a == coroutine_suspended ? coroutine_suspended : objM9350a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m9356g(String str, String str2, String str3, String str4, yr3 yr3Var, l91 l91Var, String str5, z80 z80Var) {
        js1 js1Var;
        String str6;
        if (z80Var instanceof js1) {
            js1Var = (js1) z80Var;
            int i = js1Var.f8670w;
            if ((i & Integer.MIN_VALUE) != 0) {
                js1Var.f8670w = i - Integer.MIN_VALUE;
            } else {
                js1Var = new js1(this, z80Var);
            }
        } else {
            js1Var = new js1(this, z80Var);
        }
        Object obj = js1Var.f8668f;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = js1Var.f8670w;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            str6 = "apps/" + str + "/users/by/" + str2 + '/' + str3 + "/subscriptions/" + str4 + "/iams";
            if (yr3Var == null) {
                js1Var.f8670w = 1;
                Object objM9351b = m9351b(str6, l91Var, str5, js1Var);
                if (objM9351b != coroutine_suspended) {
                    return objM9351b;
                }
            } else {
                Long l = yr3Var.f19955b;
                long jLongValue = l != null ? l.longValue() : 500L;
                js1Var.f8663a = this;
                js1Var.f8664b = yr3Var;
                js1Var.f8665c = l91Var;
                js1Var.f8666d = str5;
                js1Var.f8667e = str6;
                js1Var.f8670w = 2;
                if (t93.m9976k(jLongValue, js1Var) != coroutine_suspended) {
                }
            }
        }
        if (i2 == 1) {
            AbstractC2425a.m6890b(obj);
            return obj;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str7 = js1Var.f8667e;
        str5 = js1Var.f8666d;
        l91Var = js1Var.f8665c;
        yr3Var = js1Var.f8664b;
        qs1 qs1Var = js1Var.f8663a;
        AbstractC2425a.m6890b(obj);
        str6 = str7;
        this = qs1Var;
        yr3 yr3Var2 = yr3Var;
        l91 l91Var2 = l91Var;
        String str8 = str5;
        js1Var.f8663a = null;
        js1Var.f8664b = null;
        js1Var.f8665c = null;
        js1Var.f8666d = null;
        js1Var.f8667e = null;
        js1Var.f8670w = 3;
        Object objM9350a = this.m9350a(str6, yr3Var2, l91Var2, str8, js1Var);
        return objM9350a == coroutine_suspended ? coroutine_suspended : objM9350a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: j */
    public final Object m9357j(String str, String str2, String str3, String str4, String str5, boolean z, z80 z80Var) throws C2924vm {
        ks1 ks1Var;
        qs1 qs1Var;
        if (z80Var instanceof ks1) {
            ks1Var = (ks1) z80Var;
            int i = ks1Var.f9432d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ks1Var.f9432d = i - Integer.MIN_VALUE;
            } else {
                ks1Var = new ks1(this, z80Var);
            }
        } else {
            ks1Var = new ks1(this, z80Var);
        }
        ks1 ks1Var2 = ks1Var;
        Object objM10691g = ks1Var2.f9430b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ks1Var2.f9432d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10691g);
            ls1 ls1Var = new ls1(str, this, str2, str5, str3, z);
            String strM7633i = n32.m7633i("in_app_messages/", str4, "/click");
            ks1Var2.f9429a = this;
            ks1Var2.f9432d = 1;
            objM10691g = ((vi1) this.f14369a).m10691g(strM7633i, ls1Var, null, ks1Var2);
            if (objM10691g == coroutine_suspended) {
                return coroutine_suspended;
            }
            qs1Var = this;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qs1Var = ks1Var2.f9429a;
            AbstractC2425a.m6890b(objM10691g);
        }
        kj1 kj1Var = (kj1) objM10691g;
        boolean zM6828a = kj1Var.m6828a();
        int i3 = kj1Var.f9264a;
        String str6 = kj1Var.f9265b;
        if (!zM6828a) {
            qs1Var.getClass();
            m9348h(i3, "engagement", str6);
            throw new C2924vm(i3, str6, kj1Var.f9266c);
        }
        str6.getClass();
        qs1Var.getClass();
        m9349i("engagement", str6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m9358k(String str, String str2, String str3, String str4, z80 z80Var) throws C2924vm {
        ms1 ms1Var;
        if (z80Var instanceof ms1) {
            ms1Var = (ms1) z80Var;
            int i = ms1Var.f10780d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ms1Var.f10780d = i - Integer.MIN_VALUE;
            } else {
                ms1Var = new ms1(this, z80Var);
            }
        } else {
            ms1Var = new ms1(this, z80Var);
        }
        Object objM10691g = ms1Var.f10778b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ms1Var.f10780d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10691g);
            ns1 ns1Var = new ns1(str, str2, str3, this);
            String strM7633i = n32.m7633i("in_app_messages/", str4, "/impression");
            ms1Var.f10777a = this;
            ms1Var.f10780d = 1;
            objM10691g = ((vi1) this.f14369a).m10691g(strM7633i, ns1Var, null, ms1Var);
            if (objM10691g == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = ms1Var.f10777a;
            AbstractC2425a.m6890b(objM10691g);
        }
        kj1 kj1Var = (kj1) objM10691g;
        boolean zM6828a = kj1Var.m6828a();
        int i3 = kj1Var.f9264a;
        String str5 = kj1Var.f9265b;
        if (!zM6828a) {
            this.getClass();
            m9348h(i3, "impression", str5);
            throw new C2924vm(i3, str5, kj1Var.f9266c);
        }
        str5.getClass();
        this.getClass();
        m9349i("impression", str5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: l */
    public final Object m9359l(String str, String str2, String str3, String str4, String str5, z80 z80Var) throws C2924vm {
        os1 os1Var;
        qs1 qs1Var;
        if (z80Var instanceof os1) {
            os1Var = (os1) z80Var;
            int i = os1Var.f12889d;
            if ((i & Integer.MIN_VALUE) != 0) {
                os1Var.f12889d = i - Integer.MIN_VALUE;
            } else {
                os1Var = new os1(this, z80Var);
            }
        } else {
            os1Var = new os1(this, z80Var);
        }
        os1 os1Var2 = os1Var;
        Object objM10691g = os1Var2.f12887b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = os1Var2.f12889d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10691g);
            ps1 ps1Var = new ps1(str, str2, str3, this, str5);
            String strM7633i = n32.m7633i("in_app_messages/", str4, "/pageImpression");
            os1Var2.f12886a = this;
            os1Var2.f12889d = 1;
            objM10691g = ((vi1) this.f14369a).m10691g(strM7633i, ps1Var, null, os1Var2);
            if (objM10691g == coroutine_suspended) {
                return coroutine_suspended;
            }
            qs1Var = this;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qs1Var = os1Var2.f12886a;
            AbstractC2425a.m6890b(objM10691g);
        }
        kj1 kj1Var = (kj1) objM10691g;
        boolean zM6828a = kj1Var.m6828a();
        int i3 = kj1Var.f9264a;
        String str6 = kj1Var.f9265b;
        if (!zM6828a) {
            qs1Var.getClass();
            m9348h(i3, "page impression", str6);
            throw new C2924vm(i3, str6, kj1Var.f9266c);
        }
        str6.getClass();
        qs1Var.getClass();
        m9349i("page impression", str6);
        return Unit.INSTANCE;
    }
}
