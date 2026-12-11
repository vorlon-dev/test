package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class je5 {

    /* JADX INFO: renamed from: a */
    public List f8380a;

    public je5(int i, ArrayList arrayList) {
        switch (i) {
            case 1:
                if (!arrayList.isEmpty()) {
                    this.f8380a = Collections.unmodifiableList(arrayList);
                } else {
                    this.f8380a = Collections.EMPTY_LIST;
                }
                break;
            default:
                this.f8380a = Collections.unmodifiableList(arrayList);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static je5 m6463a(JSONArray jSONArray) throws JSONException {
        af5 af5Var;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new je5(1, new ArrayList());
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject == null) {
                af5Var = new af5();
            } else {
                String strM7678a = n74.m7678a(jSONObject.optString("federatedId"));
                String strM7678a2 = n74.m7678a(jSONObject.optString("displayName"));
                String strM7678a3 = n74.m7678a(jSONObject.optString("photoUrl"));
                String strM7678a4 = n74.m7678a(jSONObject.optString(Constants.PROVIDER_ID));
                String strM7678a5 = n74.m7678a(jSONObject.optString("phoneNumber"));
                String strM7678a6 = n74.m7678a(jSONObject.optString(Constants.EMAIL));
                af5 af5Var2 = new af5();
                af5Var2.f267a = strM7678a;
                af5Var2.f268b = strM7678a2;
                af5Var2.f269c = strM7678a3;
                af5Var2.f270d = strM7678a4;
                af5Var2.f271e = null;
                af5Var2.f272f = strM7678a5;
                af5Var2.f273g = strM7678a6;
                af5Var = af5Var2;
            }
            arrayList.add(af5Var);
        }
        return new je5(1, arrayList);
    }

    public je5() {
        this.f8380a = new ArrayList();
    }
}
