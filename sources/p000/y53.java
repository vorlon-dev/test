package p000;

import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y53 extends lm2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y53(lo1 lo1Var) {
        super("operations", lo1Var);
        lo1Var.getClass();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.om1
    /* JADX INFO: renamed from: g */
    public final fm2 mo7073g(JSONObject jSONObject) throws Exception {
        fm2 sl0Var;
        if (jSONObject == null) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "null jsonObject sent to OperationModelStore.create", null);
            return null;
        }
        if (!jSONObject.has("name")) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "jsonObject must have 'name' attribute", null);
            return null;
        }
        String string = jSONObject.getString("name");
        Set setM4789u = i15.m4789u("login-user", "login-user-from-subscription");
        if (!jSONObject.has("onesignalId") && !setM4789u.contains(string)) {
            String strM1374m = ba0.m1374m(string, " jsonObject must have 'onesignalId' attribute");
            qd2 qd2Var3 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, strM1374m, null);
            return null;
        }
        String string2 = jSONObject.getString("name");
        if (string2 != null) {
            switch (string2.hashCode()) {
                case -1865677906:
                    if (string2.equals("delete-alias")) {
                        sl0Var = new sl0();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case -1793763409:
                    if (string2.equals("login-user")) {
                        sl0Var = new be2();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case -1606689981:
                    if (string2.equals("track-purchase")) {
                        sl0Var = new yj4();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case -1188793632:
                    if (string2.equals("set-property")) {
                        sl0Var = new uz3();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case -1080179201:
                    if (string2.equals("delete-subscription")) {
                        sl0Var = new tl0();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case -828599391:
                    if (string2.equals("update-subscription")) {
                        sl0Var = new yo4();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case -713885378:
                    if (string2.equals("custom-event")) {
                        sl0Var = new vj4();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case -516221659:
                    if (string2.equals("set-alias")) {
                        sl0Var = new rz3();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case -92337283:
                    if (string2.equals("refresh-user")) {
                        sl0Var = new im3();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case 532599746:
                    if (string2.equals("login-user-from-subscription")) {
                        sl0Var = new xd2();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case 846157390:
                    if (string2.equals("create-subscription")) {
                        sl0Var = new ld0();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case 1707031487:
                    if (string2.equals("transfer-subscription")) {
                        sl0Var = new fk4();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case 1763437688:
                    if (string2.equals("delete-tag")) {
                        sl0Var = new ul0();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case 1852485538:
                    if (string2.equals("track-session-end")) {
                        sl0Var = new zj4();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case 1983836079:
                    if (string2.equals("set-tag")) {
                        sl0Var = new vz3();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
                case 2135250281:
                    if (string2.equals("track-session-start")) {
                        sl0Var = new ak4();
                        sl0Var.m3697q(jSONObject);
                        return sl0Var;
                    }
                    break;
            }
        }
        throw new Exception(n32.m7632h("Unrecognized operation: ", string2));
    }
}
