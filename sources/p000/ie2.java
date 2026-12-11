package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ie2 {

    /* JADX INFO: renamed from: a */
    public final mq1 f7158a;

    /* JADX INFO: renamed from: b */
    public final yp4 f7159b;

    /* JADX INFO: renamed from: c */
    public final co1 f7160c;

    /* JADX INFO: renamed from: d */
    public final e60 f7161d;

    /* JADX INFO: renamed from: e */
    public final c94 f7162e;

    /* JADX INFO: renamed from: f */
    public final rq1 f7163f;

    /* JADX INFO: renamed from: g */
    public final Object f7164g;

    /* JADX INFO: renamed from: ie2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1568a {

        /* JADX INFO: renamed from: a */
        public final String f7165a;

        /* JADX INFO: renamed from: b */
        public final String f7166b;

        public C1568a(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.f7165a = str;
            this.f7166b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1568a)) {
                return false;
            }
            C1568a c1568a = (C1568a) obj;
            return this.f7165a.equals(c1568a.f7165a) && this.f7166b.equals(c1568a.f7166b);
        }

        public final int hashCode() {
            return this.f7166b.hashCode() + (this.f7165a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LogoutEnqueueContext(appId=");
            sb.append(this.f7165a);
            sb.append(", newOnesignalId=");
            return ba0.m1379r(sb, this.f7166b, ')');
        }
    }

    public ie2(mq1 mq1Var, yp4 yp4Var, co1 co1Var, e60 e60Var, c94 c94Var, rq1 rq1Var, Object obj) {
        mq1Var.getClass();
        yp4Var.getClass();
        co1Var.getClass();
        e60Var.getClass();
        c94Var.getClass();
        rq1Var.getClass();
        obj.getClass();
        this.f7158a = mq1Var;
        this.f7159b = yp4Var;
        this.f7160c = co1Var;
        this.f7161d = e60Var;
        this.f7162e = c94Var;
        this.f7163f = rq1Var;
        this.f7164g = obj;
    }
}
