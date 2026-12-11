package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qa3 {

    /* JADX INFO: renamed from: a */
    public final ko3 f14014a;

    /* JADX INFO: renamed from: b */
    public final lo1 f14015b;

    public qa3(ko3 ko3Var, lo1 lo1Var) {
        ko3Var.getClass();
        lo1Var.getClass();
        this.f14014a = ko3Var;
        this.f14015b = lo1Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX INFO: renamed from: a */
    public final void m9178a(ka3 ka3Var, boolean z, Boolean bool, boolean z2) {
        boolean z3;
        Unit unit;
        String str = ka3Var.f9048b;
        boolean z4 = false;
        if (str == null) {
            z3 = false;
        } else {
            lo1 lo1Var = this.f14015b;
            if (z) {
                ((jf3) lo1Var).m6472c("OneSignal", "USER_RESOLVED_PERMISSION_".concat(str), Boolean.TRUE);
            } else {
                boolean z5 = ka3Var.f9049c;
                boolean z6 = ka3Var.f9050d;
                if (z5) {
                    String strConcat = "USER_RESOLVED_PERMISSION_".concat(str);
                    Boolean bool2 = Boolean.FALSE;
                    jf3 jf3Var = (jf3) lo1Var;
                    Class cls = Boolean.TYPE;
                    Boolean bool3 = (Boolean) jf3Var.m6470a("OneSignal", strConcat, cls, bool2);
                    boolean zBooleanValue = bool3 != null ? bool3.booleanValue() : false;
                    if (bool == null) {
                        z4 = zBooleanValue;
                    } else if (!z6 || bool.booleanValue()) {
                        Boolean bool4 = (Boolean) jf3Var.m6470a("OneSignal", "PROMPTED_PERMISSION_".concat(str), cls, bool2);
                        if (!(bool4 != null ? bool4.booleanValue() : false) || z6 || bool.booleanValue()) {
                            z4 = zBooleanValue;
                        } else {
                            jf3Var.m6472c("OneSignal", strConcat, Boolean.TRUE);
                            z4 = true;
                        }
                    } else {
                        jf3Var.m6472c("OneSignal", strConcat, Boolean.TRUE);
                    }
                }
            }
            if (z2) {
                ((jf3) lo1Var).m6472c("OneSignal", "PROMPTED_PERMISSION_".concat(str), Boolean.TRUE);
            }
            z3 = z4;
            z4 = z;
        }
        String str2 = ka3Var.f9047a;
        if (str2 != null) {
            vo1 vo1Var = (vo1) this.f14014a.f9365e.get(str2);
            if (vo1Var == null) {
                gu0.m4315f("Missing handler for permissionRequestType: ".concat(str2));
                return;
            }
            if (z4) {
                vo1Var.mo5804a();
            } else {
                vo1Var.mo5805b(z3);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "PermissionsResultHandler: Cannot resolve callback because permissionRequestType is null. Ending permission flow.", null);
        }
    }
}
