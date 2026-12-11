package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rt1 {
    public static final C2760a Companion = new C2760a(null);

    /* JADX INFO: renamed from: a */
    public final mp1 f14998a;

    /* JADX INFO: renamed from: b */
    public long f14999b;

    /* JADX INFO: renamed from: c */
    public int f15000c;

    /* JADX INFO: renamed from: d */
    public final int f15001d;

    /* JADX INFO: renamed from: e */
    public final long f15002e;

    /* JADX INFO: renamed from: f */
    public final boolean f15003f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rt1(JSONObject jSONObject, mp1 mp1Var) throws JSONException {
        this(mp1Var);
        jSONObject.getClass();
        mp1Var.getClass();
        this.f15003f = true;
        Object obj = jSONObject.get("limit");
        Object obj2 = jSONObject.get("delay");
        if (obj instanceof Integer) {
            this.f15001d = ((Number) obj).intValue();
        }
        if (obj2 instanceof Long) {
            this.f15002e = ((Number) obj2).longValue();
        } else if (obj2 instanceof Integer) {
            this.f15002e = ((Number) obj2).intValue();
        }
    }

    public final String toString() {
        return "OSInAppMessageDisplayStats{lastDisplayTime=" + this.f14999b + ", displayQuantity=" + this.f15000c + ", displayLimit=" + this.f15001d + ", displayDelay=" + this.f15002e + '}';
    }

    /* JADX INFO: renamed from: rt1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2760a {
        public /* synthetic */ C2760a(si0 si0Var) {
            this();
        }

        private C2760a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rt1(int i, long j, mp1 mp1Var) {
        this(mp1Var);
        mp1Var.getClass();
        this.f15000c = i;
        this.f14999b = j;
    }

    public rt1(mp1 mp1Var) {
        mp1Var.getClass();
        this.f14998a = mp1Var;
        this.f14999b = -1L;
        this.f15001d = 1;
    }
}
