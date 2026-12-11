package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ru2 implements vm1 {

    /* JADX INFO: renamed from: a */
    public final il1 f15022a;

    public ru2(il1 il1Var) {
        il1Var.getClass();
        this.f15022a = il1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m9658a(String str, String str2, String str3, vk1 vk1Var, z80 z80Var) throws JSONException, C2924vm {
        pu2 pu2Var;
        if (z80Var instanceof pu2) {
            pu2Var = (pu2) z80Var;
            int i = pu2Var.f13692c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pu2Var.f13692c = i - Integer.MIN_VALUE;
            } else {
                pu2Var = new pu2(this, z80Var);
            }
        } else {
            pu2Var = new pu2(this, z80Var);
        }
        Object objM11789t = pu2Var.f13690a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = pu2Var.f13692c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM11789t);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("app_id", str);
            jSONObject.put("player_id", str3);
            jSONObject.put("opened", true);
            jSONObject.put("device_type", vk1Var.m10694a());
            String strM7632h = n32.m7632h("notifications/", str2);
            pu2Var.f13692c = 1;
            objM11789t = AbstractC3062yw.m11789t(this.f15022a, strM7632h, jSONObject, pu2Var);
            if (objM11789t == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM11789t);
        }
        kj1 kj1Var = (kj1) objM11789t;
        if (kj1Var.m6828a()) {
            return Unit.INSTANCE;
        }
        throw new C2924vm(kj1Var.f9264a, kj1Var.f9265b, kj1Var.f9266c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m9659b(String str, String str2, String str3, vk1 vk1Var, z80 z80Var) throws JSONException, C2924vm {
        qu2 qu2Var;
        if (z80Var instanceof qu2) {
            qu2Var = (qu2) z80Var;
            int i = qu2Var.f14407c;
            if ((i & Integer.MIN_VALUE) != 0) {
                qu2Var.f14407c = i - Integer.MIN_VALUE;
            } else {
                qu2Var = new qu2(this, z80Var);
            }
        } else {
            qu2Var = new qu2(this, z80Var);
        }
        Object objM11789t = qu2Var.f14405a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = qu2Var.f14407c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM11789t);
            JSONObject jSONObjectPut = new JSONObject().put("app_id", str).put("player_id", str3).put("device_type", vk1Var.m10694a());
            jSONObjectPut.getClass();
            String strM7633i = n32.m7633i("notifications/", str2, "/report_received");
            qu2Var.f14407c = 1;
            objM11789t = AbstractC3062yw.m11789t(this.f15022a, strM7633i, jSONObjectPut, qu2Var);
            if (objM11789t == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM11789t);
        }
        kj1 kj1Var = (kj1) objM11789t;
        if (kj1Var.m6828a()) {
            return Unit.INSTANCE;
        }
        throw new C2924vm(kj1Var.f9264a, kj1Var.f9265b, kj1Var.f9266c);
    }
}
