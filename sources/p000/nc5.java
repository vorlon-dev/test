package p000;

import android.app.Activity;
import io.flutter.plugins.firebase.auth.PhoneNumberVerificationStreamHandler$onListen$callbacks$1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nc5 {

    /* JADX INFO: renamed from: a */
    public static final C1478ge f11101a = new C1478ge(0);

    /* JADX INFO: renamed from: a */
    public static void m7719a() {
        f11101a.clear();
    }

    /* JADX INFO: renamed from: b */
    public static void m7720b(String str, xb5 xb5Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        oc5 oc5Var = new oc5();
        oc5Var.f11732a = xb5Var;
        oc5Var.f11733b = jCurrentTimeMillis;
        f11101a.put(str, oc5Var);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7721c(String str, PhoneNumberVerificationStreamHandler$onListen$callbacks$1 phoneNumberVerificationStreamHandler$onListen$callbacks$1, Activity activity, Executor executor) {
        C1478ge c1478ge = f11101a;
        if (!c1478ge.containsKey(str)) {
            m7720b(str, null);
            return false;
        }
        oc5 oc5Var = (oc5) c1478ge.get(str);
        if (System.currentTimeMillis() - oc5Var.f11733b >= 120000) {
            m7720b(str, null);
            return false;
        }
        xb5 xb5Var = oc5Var.f11732a;
        if (xb5Var == null) {
            return true;
        }
        xb5Var.m11239b(phoneNumberVerificationStreamHandler$onListen$callbacks$1, activity, executor, str);
        return true;
    }
}
