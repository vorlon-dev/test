package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class it1 {
    public static final C2129a Companion = new C2129a(null);

    /* JADX INFO: renamed from: a */
    public final String f7522a;

    /* JADX INFO: renamed from: b */
    public final float f7523b;

    /* JADX INFO: renamed from: c */
    public final boolean f7524c;

    public it1(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("name");
        string.getClass();
        this.f7522a = string;
        this.f7523b = jSONObject.has("weight") ? (float) jSONObject.getDouble("weight") : 0.0f;
        this.f7524c = jSONObject.has("unique") && jSONObject.getBoolean("unique");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSInAppMessageOutcome{name='");
        sb.append(this.f7522a);
        sb.append("', weight=");
        sb.append(this.f7523b);
        sb.append(", unique=");
        return n32.m7637m(sb, this.f7524c, '}');
    }

    /* JADX INFO: renamed from: it1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2129a {
        public /* synthetic */ C2129a(si0 si0Var) {
            this();
        }

        private C2129a() {
        }
    }
}
