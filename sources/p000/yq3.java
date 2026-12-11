package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yq3 {

    /* JADX INFO: renamed from: a */
    public static final kl5 f19930a;

    static {
        o22 o22Var = new o22();
        C3004xi c3004xi = C3004xi.f18988a;
        o22Var.m7944a(yq3.class, c3004xi);
        o22Var.m7944a(C2923vl.class, c3004xi);
        f19930a = new kl5(o22Var, 16);
    }

    /* JADX INFO: renamed from: a */
    public static C2923vl m11735a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new C2923vl(string, string2, string3, string4, j);
    }
}
