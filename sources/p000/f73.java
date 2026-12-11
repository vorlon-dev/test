package p000;

import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f73 {
    public static final C1429a Companion = new C1429a(null);

    /* JADX INFO: renamed from: a */
    public final qw1 f4866a;

    /* JADX INFO: renamed from: b */
    public final JSONArray f4867b;

    /* JADX INFO: renamed from: c */
    public final String f4868c;

    /* JADX INFO: renamed from: d */
    public final long f4869d;

    /* JADX INFO: renamed from: e */
    public final long f4870e;

    /* JADX INFO: renamed from: f */
    public final float f4871f;

    public f73(qw1 qw1Var, JSONArray jSONArray, String str, long j, long j2, float f) {
        qw1Var.getClass();
        str.getClass();
        this.f4866a = qw1Var;
        this.f4867b = jSONArray;
        this.f4868c = str;
        this.f4869d = j;
        this.f4870e = j2;
        this.f4871f = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f73.class.equals(obj.getClass())) {
            return false;
        }
        f73 f73Var = (f73) obj;
        return this.f4866a == f73Var.f4866a && nz1.m7903b(this.f4867b, f73Var.f4867b) && this.f4868c.equals(f73Var.f4868c) && this.f4869d == f73Var.f4869d && this.f4870e == f73Var.f4870e && this.f4871f == f73Var.f4871f;
    }

    public final int hashCode() {
        Object[] objArr = {this.f4866a, this.f4867b, this.f4868c, Long.valueOf(this.f4869d), Long.valueOf(this.f4870e), Float.valueOf(this.f4871f)};
        int iHashCode = 1;
        for (int i = 0; i < 6; i++) {
            Object obj = objArr[i];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final String toString() {
        return "OutcomeEvent{session=" + this.f4866a + ", notificationIds=" + this.f4867b + ", name='" + this.f4868c + "', timestamp=" + this.f4869d + ", sessionTime=" + this.f4870e + ", weight=" + this.f4871f + '}';
    }

    /* JADX INFO: renamed from: f73$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1429a {
        public /* synthetic */ C1429a(si0 si0Var) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002b  */
        /* JADX WARN: Code duplicated, block: B:19:0x004b  */
        /* JADX INFO: renamed from: a */
        public static f73 m3567a(g73 g73Var) {
            JSONArray jSONArray;
            g83 g83Var;
            g73Var.getClass();
            qw1 qw1Var = qw1.UNATTRIBUTED;
            f83 f83Var = g73Var.f5674b;
            if (f83Var == null) {
                jSONArray = null;
            } else {
                g83 g83Var2 = f83Var.f4882a;
                if (g83Var2 == null || g83Var2.f5692a == null) {
                    g83Var = f83Var.f4883b;
                    if (g83Var != null || g83Var.f5692a == null) {
                        jSONArray = null;
                    } else {
                        g83Var.getClass();
                        JSONArray jSONArray2 = g83Var.f5692a;
                        jSONArray2.getClass();
                        if (jSONArray2.length() > 0) {
                            qw1Var = qw1.INDIRECT;
                            g83 g83Var3 = f83Var.f4883b;
                            g83Var3.getClass();
                            jSONArray = g83Var3.f5692a;
                        } else {
                            jSONArray = null;
                        }
                    }
                } else {
                    g83Var2.getClass();
                    JSONArray jSONArray3 = g83Var2.f5692a;
                    jSONArray3.getClass();
                    if (jSONArray3.length() > 0) {
                        qw1Var = qw1.DIRECT;
                        g83 g83Var4 = f83Var.f4882a;
                        g83Var4.getClass();
                        jSONArray = g83Var4.f5692a;
                    } else {
                        g83Var = f83Var.f4883b;
                        if (g83Var != null) {
                            jSONArray = null;
                        } else {
                            jSONArray = null;
                        }
                    }
                }
            }
            return new f73(qw1Var, jSONArray, g73Var.f5673a, g73Var.f5677e, g73Var.f5676d, g73Var.f5675c);
        }

        private C1429a() {
        }
    }
}
