package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i73 implements do1 {

    /* JADX INFO: renamed from: a */
    public final il1 f7031a;

    public i73(il1 il1Var) {
        il1Var.getClass();
        this.f7031a = il1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m4835a(String str, String str2, String str3, String str4, Boolean bool, f73 f73Var, z80 z80Var) throws JSONException, C2924vm {
        h73 h73Var;
        if (z80Var instanceof h73) {
            h73Var = (h73) z80Var;
            int i = h73Var.f6409c;
            if ((i & Integer.MIN_VALUE) != 0) {
                h73Var.f6409c = i - Integer.MIN_VALUE;
            } else {
                h73Var = new h73(this, z80Var);
            }
        } else {
            h73Var = new h73(this, z80Var);
        }
        Object objM10691g = h73Var.f6407a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = h73Var.f6409c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM10691g);
            JSONObject jSONObjectPut = new JSONObject().put("app_id", str).put("onesignal_id", str2).put("subscription", new JSONObject().put(TtmlNode.ATTR_ID, str3).put("type", str4));
            if (bool != null) {
                jSONObjectPut.put("direct", bool.booleanValue());
            }
            JSONArray jSONArray = f73Var.f4867b;
            if (jSONArray != null && jSONArray.length() > 0) {
                jSONObjectPut.put("notification_ids", f73Var.f4867b);
            }
            jSONObjectPut.put(TtmlNode.ATTR_ID, f73Var.f4868c);
            float f = f73Var.f4871f;
            if (f > 0.0f) {
                jSONObjectPut.put("weight", new Float(f));
            }
            long j = f73Var.f4869d;
            if (j > 0) {
                jSONObjectPut.put(Constants.TIMESTAMP, j);
            }
            long j2 = f73Var.f4870e;
            if (j2 > 0) {
                jSONObjectPut.put("session_time", j2);
            }
            h73Var.f6409c = 1;
            objM10691g = ((vi1) this.f7031a).m10691g("outcomes/measure", jSONObjectPut, null, h73Var);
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
            return Unit.INSTANCE;
        }
        throw new C2924vm(kj1Var.f9264a, kj1Var.f9265b, kj1Var.f9266c);
    }
}
