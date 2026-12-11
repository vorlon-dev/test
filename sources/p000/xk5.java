package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xk5 {

    /* JADX INFO: renamed from: c */
    public static final dj5 f19039c;

    /* JADX INFO: renamed from: d */
    public static final xk5 f19040d;

    /* JADX INFO: renamed from: a */
    public Task f19041a;

    /* JADX INFO: renamed from: b */
    public long f19042b;

    static {
        Object[] objArr = {"firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", Constants.TIMESTAMP};
        zf5 zf5Var = id5.f7147d;
        for (int i = 0; i < 8; i++) {
            if (objArr[i] == null) {
                C0522cg.m1954n(n32.m7629e(i, "at index "));
                return;
            }
        }
        f19039c = new dj5(8, objArr);
        xk5 xk5Var = new xk5();
        xk5Var.f19042b = 0L;
        f19040d = xk5Var;
    }

    /* JADX INFO: renamed from: a */
    public static void m11342a(Context context, Status status) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putInt("statusCode", status.f2424a);
        editorEdit.putString("statusMessage", status.f2425b);
        editorEdit.putLong(Constants.TIMESTAMP, System.currentTimeMillis());
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    public static void m11343b(Context context, FirebaseAuth firebaseAuth) {
        lh0.m7228k(context);
        lh0.m7228k(firebaseAuth);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putString("firebaseAppName", firebaseAuth.f2655a.getName());
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: c */
    public static void m11344c(Context context, FirebaseAuth firebaseAuth, m21 m21Var) {
        lh0.m7228k(context);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putString("firebaseAppName", firebaseAuth.f2655a.getName());
        editorEdit.putString("firebaseUserUid", ((i95) m21Var).f7079b.f8444a);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: d */
    public static void m11345d(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        dj5 dj5Var = f19039c;
        int i = dj5Var.f3744f;
        int i2 = 0;
        while (i2 < i) {
            Object obj = dj5Var.get(i2);
            i2++;
            editorEdit.remove((String) obj);
        }
        editorEdit.commit();
    }
}
