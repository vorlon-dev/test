package p000;

import java.util.Locale;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hc2 {

    /* JADX INFO: renamed from: a */
    public static final hc2 f6499a = new hc2();

    private hc2() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX INFO: renamed from: a */
    public static Object m4476a(im1 im1Var, String str, String str2, String str3, String str4, String str5, od2 od2Var) {
        kc2 kc2Var;
        tg2 tg2Var = new tg2();
        tg2Var.put("log.message", str2);
        tg2Var.put("log.level", str);
        if (str3 != null) {
            tg2Var.put("exception.type", str3);
        }
        if (str4 != null) {
            tg2Var.put("exception.message", str4);
        }
        if (str5 != null) {
            tg2Var.put("exception.stacktrace", str5);
        }
        tg2 tg2VarM10025b = tg2Var.m10025b();
        kc2.Companion.getClass();
        str.getClass();
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        switch (upperCase) {
            case "INFO":
                kc2Var = kc2.INFO;
                break;
            case "WARN":
                kc2Var = kc2.WARN;
                break;
            case "DEBUG":
                kc2Var = kc2.DEBUG;
                break;
            case "ERROR":
                kc2Var = kc2.ERROR;
                break;
            case "FATAL":
                kc2Var = kc2.FATAL;
                break;
            case "VERBOSE":
                kc2Var = kc2.TRACE;
                break;
            default:
                kc2Var = kc2.INFO;
                break;
        }
        Object objMo4970a = im1Var.mo4970a(new ic2(kc2Var, str2, tg2VarM10025b, null, null, 24, null), od2Var);
        return objMo4970a == vz1.getCOROUTINE_SUSPENDED() ? objMo4970a : Unit.INSTANCE;
    }
}
