package p000;

import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sd2 {

    /* JADX INFO: renamed from: a */
    public final mq1 f15372a;

    /* JADX INFO: renamed from: b */
    public final yp4 f15373b;

    /* JADX INFO: renamed from: c */
    public final co1 f15374c;

    /* JADX INFO: renamed from: d */
    public final e60 f15375d;

    /* JADX INFO: renamed from: e */
    public final a42 f15376e;

    /* JADX INFO: renamed from: f */
    public final Object f15377f;

    /* JADX INFO: renamed from: sd2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2788a {

        /* JADX INFO: renamed from: a */
        public final String f15378a;

        /* JADX INFO: renamed from: b */
        public final String f15379b;

        /* JADX INFO: renamed from: c */
        public final String f15380c;

        /* JADX INFO: renamed from: d */
        public final String f15381d;

        public C2788a(String str, String str2, String str3, String str4) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.f15378a = str;
            this.f15379b = str2;
            this.f15380c = str3;
            this.f15381d = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2788a)) {
                return false;
            }
            C2788a c2788a = (C2788a) obj;
            return this.f15378a.equals(c2788a.f15378a) && this.f15379b.equals(c2788a.f15379b) && this.f15380c.equals(c2788a.f15380c) && nz1.m7903b(this.f15381d, c2788a.f15381d);
        }

        public final int hashCode() {
            int iM1367f = ba0.m1367f(ba0.m1367f(this.f15378a.hashCode() * 31, 31, this.f15379b), 31, this.f15380c);
            String str = this.f15381d;
            return iM1367f + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LoginEnqueueContext(appId=");
            sb.append(this.f15378a);
            sb.append(", newIdentityOneSignalId=");
            sb.append(this.f15379b);
            sb.append(", externalId=");
            sb.append(this.f15380c);
            sb.append(", existingOneSignalId=");
            return ba0.m1379r(sb, this.f15381d, ')');
        }
    }

    /* JADX INFO: renamed from: sd2$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2789b {

        /* JADX INFO: renamed from: a */
        public final C2788a f15382a;

        /* JADX INFO: renamed from: b */
        public final String f15383b;

        public C2789b(C2788a c2788a, String str) {
            str.getClass();
            this.f15382a = c2788a;
            this.f15383b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2789b)) {
                return false;
            }
            C2789b c2789b = (C2789b) obj;
            return nz1.m7903b(this.f15382a, c2789b.f15382a) && this.f15383b.equals(c2789b.f15383b);
        }

        public final int hashCode() {
            C2788a c2788a = this.f15382a;
            return this.f15383b.hashCode() + ((c2788a == null ? 0 : c2788a.hashCode()) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LoginSwitchResult(context=");
            sb.append(this.f15382a);
            sb.append(", onesignalId=");
            return ba0.m1379r(sb, this.f15383b, ')');
        }
    }

    public sd2(mq1 mq1Var, yp4 yp4Var, co1 co1Var, e60 e60Var, a42 a42Var, Object obj, c94 c94Var) {
        mq1Var.getClass();
        yp4Var.getClass();
        co1Var.getClass();
        e60Var.getClass();
        a42Var.getClass();
        obj.getClass();
        c94Var.getClass();
        this.f15372a = mq1Var;
        this.f15373b = yp4Var;
        this.f15374c = co1Var;
        this.f15375d = e60Var;
        this.f15376e = a42Var;
        this.f15377f = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m9811a(C2788a c2788a, z80 z80Var) {
        td2 td2Var;
        String str;
        if (z80Var instanceof td2) {
            td2Var = (td2) z80Var;
            int i = td2Var.f16043d;
            if ((i & Integer.MIN_VALUE) != 0) {
                td2Var.f16043d = i - Integer.MIN_VALUE;
            } else {
                td2Var = new td2(this, z80Var);
            }
        } else {
            td2Var = new td2(this, z80Var);
        }
        Object objM11887e = td2Var.f16041b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = td2Var.f16043d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM11887e);
            be2 be2Var = new be2(c2788a.f15378a, c2788a.f15379b, c2788a.f15380c, c2788a.f15381d, null);
            td2Var.f16040a = c2788a;
            td2Var.f16043d = 1;
            objM11887e = ((z53) this.f15374c).m11887e(be2Var, td2Var);
            if (objM11887e == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c2788a = td2Var.f16040a;
            AbstractC2425a.m6890b(objM11887e);
        }
        s63 s63Var = (s63) objM11887e;
        if (!s63Var.f15212a) {
            Integer num = s63Var.f15213b;
            if (num != null) {
                str = "HTTP " + num.intValue() + ' ' + s63Var.f15214c;
            } else {
                str = "wait timed out";
            }
            StringBuilder sbM7642r = n32.m7642r("Could not login user: ", str, ". Local identity is already ");
            sbM7642r.append(c2788a.f15380c);
            sbM7642r.append('.');
            qd2.m9189d(sbM7642r.toString());
        }
        return s63Var;
    }
}
