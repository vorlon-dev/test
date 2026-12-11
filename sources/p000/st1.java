package p000;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class st1 {
    public static final C2808a Companion = new C2808a(null);

    /* JADX INFO: renamed from: a */
    public final JSONObject f15686a;

    /* JADX INFO: renamed from: b */
    public final JSONArray f15687b;

    public st1(JSONObject jSONObject) {
        jSONObject.getClass();
        this.f15686a = jSONObject.has("adds") ? jSONObject.getJSONObject("adds") : null;
        this.f15687b = jSONObject.has("removes") ? jSONObject.getJSONArray("removes") : null;
    }

    public final String toString() {
        return "OSInAppMessageTag{adds=" + this.f15686a + ", removes=" + this.f15687b + '}';
    }

    /* JADX INFO: renamed from: st1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2808a {
        public /* synthetic */ C2808a(si0 si0Var) {
            this();
        }

        private C2808a() {
        }
    }
}
