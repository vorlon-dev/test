package p000;

import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class op0 {

    /* JADX INFO: renamed from: a */
    public static final op0 f12826a = new op0();

    private op0() {
    }

    /* JADX INFO: renamed from: a */
    public static void m8555a(np0 np0Var, String str, long j) {
        str.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "scheduleTrigger: " + str + " delay: " + j, null);
        new Timer("trigger_timer:".concat(str)).schedule(np0Var, j);
    }
}
