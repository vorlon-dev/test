package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ae0 {
    public static final C0021a Companion = new C0021a(null);

    /* JADX INFO: renamed from: a */
    public final String f224a;

    /* JADX INFO: renamed from: b */
    public final String f225b;

    /* JADX INFO: renamed from: c */
    public final String f226c;

    /* JADX INFO: renamed from: d */
    public final String f227d;

    /* JADX INFO: renamed from: e */
    public final String f228e;

    /* JADX INFO: renamed from: f */
    public final String f229f;

    public ae0(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f224a = str;
        this.f225b = str2;
        this.f226c = str3;
        this.f227d = str4;
        this.f228e = str5;
        this.f229f = str6;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m341a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f225b;
        if (str != null) {
            jSONObject.put("sdk", str);
        }
        String str2 = this.f226c;
        if (str2 != null) {
            jSONObject.put("app_version", str2);
        }
        String str3 = this.f227d;
        if (str3 != null) {
            jSONObject.put("type", str3);
        }
        String str4 = this.f224a;
        if (str4 != null) {
            jSONObject.put("device_type", str4);
        }
        String str5 = this.f228e;
        if (str5 != null) {
            jSONObject.put("device_model", str5);
        }
        String str6 = this.f229f;
        if (str6 != null) {
            jSONObject.put("device_os", str6);
        }
        return jSONObject;
    }

    public final String toString() {
        String string = m341a().toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: ae0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0021a {
        public /* synthetic */ C0021a(si0 si0Var) {
            this();
        }

        private C0021a() {
        }
    }
}
