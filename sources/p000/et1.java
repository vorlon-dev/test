package p000;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class et1 {
    public static final C1401a Companion = new C1401a(null);

    /* JADX INFO: renamed from: a */
    public String f4570a;

    /* JADX INFO: renamed from: b */
    public final boolean f4571b;

    /* JADX INFO: renamed from: c */
    public final boolean f4572c;

    /* JADX INFO: renamed from: d */
    public final boolean f4573d;

    /* JADX INFO: renamed from: e */
    public ju4.EnumC2386c f4574e;

    /* JADX INFO: renamed from: f */
    public final Double f4575f;

    /* JADX INFO: renamed from: g */
    public int f4576g;

    public et1(JSONObject jSONObject) {
        Boolean boolM4221y;
        Boolean boolM4221y2;
        jSONObject.getClass();
        this.f4571b = true;
        this.f4572c = true;
        this.f4570a = gk5.m4190D("html", jSONObject);
        this.f4575f = gk5.m4222z("display_duration", jSONObject);
        JSONObject jSONObjectM4188B = gk5.m4188B("styles", jSONObject);
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (jSONObjectM4188B == null || (boolM4221y2 = gk5.m4221y("remove_height_margin", jSONObjectM4188B)) == null) ? false : boolM4221y2.booleanValue();
        this.f4571b = !zBooleanValue2;
        if (jSONObjectM4188B != null && (boolM4221y = gk5.m4221y("remove_width_margin", jSONObjectM4188B)) != null) {
            zBooleanValue = boolM4221y.booleanValue();
        }
        this.f4572c = !zBooleanValue;
        this.f4573d = zBooleanValue2;
    }

    /* JADX INFO: renamed from: et1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1401a {
        public /* synthetic */ C1401a(si0 si0Var) {
            this();
        }

        private C1401a() {
        }
    }
}
