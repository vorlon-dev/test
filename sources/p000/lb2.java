package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lb2 implements fm1 {
    private static final C2455a Companion = new C2455a(null);

    /* JADX INFO: renamed from: a */
    public final jm1 f9765a;

    public lb2(jm1 jm1Var, lm1 lm1Var) {
        jm1Var.getClass();
        lm1Var.getClass();
        this.f9765a = jm1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m7119a(xa0 xa0Var, kc2 kc2Var, boolean z) throws Exception {
        String str = z ? "crash report" : "non-fatal report";
        StringBuilder sbM7642r = n32.m7642r("LogCrashReporter: saving ", str, " for ");
        String str2 = xa0Var.f18830b;
        String str3 = xa0Var.f18831c;
        sbM7642r.append(str2);
        String string = sbM7642r.toString();
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.INFO;
        qd2.m9188c(gc2Var, string, null);
        String str4 = o74.m7986g1(str3) ? str2 : str3;
        Map mapM6506L = jh2.m6506L(new c93("exception.message", str3), new c93("exception.stacktrace", xa0Var.f18832d), new c93("exception.type", str2), new c93("ossdk.exception.thread.name", xa0Var.f18829a));
        Map mapSingletonMap = Collections.singletonMap("ossdk.crash.fatal", Boolean.valueOf(z));
        mapSingletonMap.getClass();
        try {
            ym4.m11670C(new mb2(this, new ic2(kc2Var, str4, mapM6506L, mapSingletonMap, null, 16, null), null));
            qd2.m9188c(gc2Var, "LogCrashReporter: " + str + " saved and flushed", null);
        } catch (Exception e) {
            StringBuilder sbM7642r2 = n32.m7642r("LogCrashReporter: failed to save ", str, ": ");
            sbM7642r2.append(e.getMessage());
            qd2.m9188c(gc2.ERROR, sbM7642r2.toString(), null);
            throw e;
        }
    }

    /* JADX INFO: renamed from: lb2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2455a {
        public /* synthetic */ C2455a(si0 si0Var) {
            this();
        }

        private C2455a() {
        }
    }
}
