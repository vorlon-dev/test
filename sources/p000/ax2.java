package p000;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ax2 {

    /* JADX INFO: renamed from: a */
    public final JSONArray f1183a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f1184b;

    public ax2(JSONArray jSONArray, JSONObject jSONObject) {
        jSONArray.getClass();
        jSONObject.getClass();
        this.f1183a = jSONArray;
        this.f1184b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax2)) {
            return false;
        }
        ax2 ax2Var = (ax2) obj;
        return this.f1183a.equals(ax2Var.f1183a) && this.f1184b.equals(ax2Var.f1184b);
    }

    public final int hashCode() {
        return this.f1184b.hashCode() + (this.f1183a.hashCode() * 31);
    }

    public final String toString() {
        return "NotificationIntentExtras(dataArray=" + this.f1183a + ", jsonData=" + this.f1184b + ')';
    }
}
