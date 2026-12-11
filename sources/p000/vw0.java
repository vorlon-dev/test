package p000;

import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vw0 implements cl1 {
    public static final C2935a Companion = new C2935a(null);

    /* JADX INFO: renamed from: a */
    public final yw0 f17903a;

    public vw0(il1 il1Var) {
        il1Var.getClass();
        this.f17903a = new yw0(new bx0(il1Var));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m10749a(String str, z80 z80Var) {
        xw0 xw0Var;
        String strM7961a;
        Object objM11797a;
        int iIntValue;
        if (z80Var instanceof xw0) {
            xw0Var = (xw0) z80Var;
            int i = xw0Var.f19241f;
            if ((i & Integer.MIN_VALUE) != 0) {
                xw0Var.f19241f = i - Integer.MIN_VALUE;
            } else {
                xw0Var = new xw0(this, z80Var);
            }
        } else {
            xw0Var = new xw0(this, z80Var);
        }
        Object obj = xw0Var.f19239d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = xw0Var.f19241f;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            qd2.m9187b(gc2.DEBUG, "FeatureFlagsBackendService.fetchRemoteFeatureFlags(appId=" + str + ')');
            o53.f11607a.getClass();
            strM7961a = o53.m7961a();
            xw0Var.f19236a = this;
            xw0Var.f19237b = str;
            xw0Var.f19238c = strM7961a;
            xw0Var.f19241f = 1;
            objM11797a = this.f17903a.m11797a(str, "android", strM7961a, xw0Var);
            if (objM11797a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str2 = xw0Var.f19238c;
            str = xw0Var.f19237b;
            vw0 vw0Var = xw0Var.f19236a;
            AbstractC2425a.m6890b(obj);
            strM7961a = str2;
            this = vw0Var;
            objM11797a = obj;
        }
        hn3 hn3Var = (hn3) objM11797a;
        if (!hn3Var.f6724a) {
            this.getClass();
            jn3 jn3Var = hn3Var.f6726c;
            String str3 = hn3Var.f6728e;
            Integer num = hn3Var.f6727d;
            int i3 = jn3Var == null ? -1 : ww0.f18576a[jn3Var.ordinal()];
            if (i3 == -1) {
                qd2.m9189d("FeatureFlagsBackendService: unavailable without reason");
            } else {
                if (i3 == 1) {
                    qd2.m9189d("FeatureFlagsBackendService: app id not usable for Turbine path: '" + str + '\'');
                    return hn3Var;
                }
                if (i3 == 2) {
                    qd2.m9189d("FeatureFlagsBackendService: sdk version not usable for Turbine path (expected 6-digit label optional -suffix, e.g. 050801 or 050801-beta): '" + strM7961a + '\'');
                    return hn3Var;
                }
                if (i3 == 3) {
                    String str4 = "FeatureFlagsBackendService: non-success status=" + num + " body=" + str3;
                    if (num != null && 400 <= (iIntValue = num.intValue()) && iIntValue < 500) {
                        qd2.m9189d(str4);
                        return hn3Var;
                    }
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, str4, null);
                    return hn3Var;
                }
                if (i3 == 4) {
                    qd2.m9189d("FeatureFlagsBackendService: empty body for success status=" + num);
                    return hn3Var;
                }
                if (i3 == 5) {
                    qd2.m9189d("FeatureFlagsBackendService: response body is not valid Turbine feature-flags JSON: " + str3);
                    return hn3Var;
                }
            }
        }
        return hn3Var;
    }

    /* JADX INFO: renamed from: vw0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2935a {
        public /* synthetic */ C2935a(si0 si0Var) {
            this();
        }

        private C2935a() {
        }
    }
}
