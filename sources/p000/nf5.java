package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nf5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f11136a;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            this.f11136a = n74.m7678a(new JSONObject(str).optString("sessionInfo", null));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "nf5", str);
        }
    }
}
