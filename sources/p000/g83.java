package p000;

import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g83 {

    /* JADX INFO: renamed from: a */
    public JSONArray f5692a;

    /* JADX INFO: renamed from: b */
    public JSONArray f5693b;

    public /* synthetic */ g83(JSONArray jSONArray, JSONArray jSONArray2, int i, si0 si0Var) {
        this((i & 1) != 0 ? new JSONArray() : jSONArray, (i & 2) != 0 ? new JSONArray() : jSONArray2);
    }

    public final String toString() {
        return "OutcomeSourceBody{notificationIds=" + this.f5692a + ", inAppMessagesIds=" + this.f5693b + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g83(JSONArray jSONArray) {
        this(jSONArray, null, 2, 0 == true ? 1 : 0);
    }

    public g83(JSONArray jSONArray, JSONArray jSONArray2) {
        this.f5692a = jSONArray;
        this.f5693b = jSONArray2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g83() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
