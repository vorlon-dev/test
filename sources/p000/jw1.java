package p000;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jw1 {
    public static final C2389a Companion = new C2389a(null);

    /* JADX INFO: renamed from: a */
    public qw1 f8750a;

    /* JADX INFO: renamed from: b */
    public final kw1 f8751b;

    /* JADX INFO: renamed from: c */
    public JSONArray f8752c;

    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    public jw1(String str) throws JSONException {
        kw1 kw1Var;
        str.getClass();
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("influence_channel");
        String string2 = jSONObject.getString("influence_type");
        String string3 = jSONObject.getString("influence_ids");
        kw1.Companion.getClass();
        if (string != null) {
            kw1[] kw1VarArrValues = kw1.values();
            int length = kw1VarArrValues.length - 1;
            if (length < 0) {
                kw1Var = null;
                break;
            }
            while (true) {
                int i = length - 1;
                kw1Var = kw1VarArrValues[length];
                if (kw1Var.m6938a(string)) {
                    break;
                }
                if (i < 0) {
                    kw1Var = null;
                    break;
                }
                length = i;
            }
            kw1Var = kw1Var == null ? kw1.NOTIFICATION : kw1Var;
        }
        this.f8751b = kw1Var;
        qw1.Companion.getClass();
        this.f8750a = qw1.C2719a.m9408a(string2);
        string3.getClass();
        this.f8752c = string3.length() != 0 ? new JSONArray(string3) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jw1.class.equals(obj.getClass())) {
            jw1 jw1Var = (jw1) obj;
            if (this.f8751b == jw1Var.f8751b && this.f8750a == jw1Var.f8750a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8750a.hashCode() + (this.f8751b.hashCode() * 31);
    }

    public final String toString() {
        return "SessionInfluence{influenceChannel=" + this.f8751b + ", influenceType=" + this.f8750a + ", ids=" + this.f8752c + '}';
    }

    /* JADX INFO: renamed from: jw1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2389a {
        public /* synthetic */ C2389a(si0 si0Var) {
            this();
        }

        private C2389a() {
        }
    }

    public jw1(kw1 kw1Var, qw1 qw1Var, JSONArray jSONArray) {
        kw1Var.getClass();
        qw1Var.getClass();
        this.f8751b = kw1Var;
        this.f8750a = qw1Var;
        this.f8752c = jSONArray;
    }
}
