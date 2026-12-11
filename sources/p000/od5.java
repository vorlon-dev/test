package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class od5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public ArrayList f11757a;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("authUri", null);
            jSONObject.optBoolean("registered", false);
            jSONObject.optString(Constants.PROVIDER_ID, null);
            jSONObject.optBoolean("forExistingProvider", false);
            if (jSONObject.has("allProviders")) {
                ArrayList arrayListM10172J = tx3.m10172J(jSONObject.optJSONArray("allProviders"));
                if (arrayListM10172J.isEmpty()) {
                    List list = Collections.EMPTY_LIST;
                } else {
                    for (int i = 0; i < arrayListM10172J.size(); i++) {
                        arrayListM10172J.set(i, n74.m7678a((String) arrayListM10172J.get(i)));
                    }
                    Collections.unmodifiableList(arrayListM10172J);
                }
            } else {
                new ArrayList();
            }
            this.f11757a = tx3.m10172J(jSONObject.optJSONArray("signinMethods"));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "od5", str);
        }
    }
}
