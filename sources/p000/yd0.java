package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p008j$.util.DesugarTimeZone;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yd0 implements mk1 {

    /* JADX INFO: renamed from: a */
    public final il1 f19595a;

    public yd0(il1 il1Var) {
        il1Var.getClass();
        this.f19595a = il1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: a */
    public final Object m11589a(String str, String str2, String str3, long j, String str4, String str5, ae0 ae0Var, String str6, z80 z80Var) throws JSONException, C2924vm {
        xd0 xd0Var;
        if (z80Var instanceof xd0) {
            xd0Var = (xd0) z80Var;
            int i = xd0Var.f18909c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xd0Var.f18909c = i - Integer.MIN_VALUE;
            } else {
                xd0Var = new xd0(this, z80Var);
            }
        } else {
            xd0Var = new xd0(this, z80Var);
        }
        Object objM10691g = xd0Var.f18907a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = xd0Var.f18909c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10691g);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", str4);
            jSONObject.put("onesignal_id", str2);
            if (str3 != null) {
                jSONObject.put("external_id", str3);
            }
            hh0.f6607a.getClass();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            Unit unit = Unit.INSTANCE;
            jSONObject.put(Constants.TIMESTAMP, simpleDateFormat.format(new Long(j)));
            JSONObject jSONObject2 = str5 != null ? new JSONObject(str5) : new JSONObject();
            jSONObject2.put("os_sdk", ae0Var.m341a());
            jSONObject.put("payload", jSONObject2);
            JSONObject jSONObjectPut = new JSONObject().put("events", new JSONArray().put(jSONObject));
            jSONObjectPut.getClass();
            u63 u63Var = new u63(null, null, null, null, str6, 15, null);
            xd0Var.f18909c = 1;
            objM10691g = ((vi1) this.f19595a).m10691g("apps/" + str + "/custom_events", jSONObjectPut, u63Var, xd0Var);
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
        if (kj1Var.m6828a()) {
            return new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
        }
        throw new C2924vm(kj1Var.f9264a, kj1Var.f9265b, kj1Var.f9266c);
    }
}
