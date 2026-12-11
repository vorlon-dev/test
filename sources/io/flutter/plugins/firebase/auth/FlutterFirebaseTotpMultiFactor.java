package io.flutter.plugins.firebase.auth;

import com.google.android.gms.tasks.Task;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import p000.C0522cg;
import p000.ba0;
import p000.bn2;
import p000.d41;
import p000.jm5;
import p000.k95;
import p000.kx4;
import p000.m75;
import p000.n91;
import p000.pi5;
import p000.rj4;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseTotpMultiFactor implements MultiFactorTotpHostApi {
    public static final Companion Companion = new Companion(null);
    private static final Map<String, jm5> multiFactorSecret = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateSecret$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        jm5 jm5Var = (jm5) task.getResult();
        multiFactorSecret.put(jm5Var.f8568a, jm5Var);
        long j = jm5Var.f8571d;
        long j2 = jm5Var.f8570c;
        String str = jm5Var.f8568a;
        str.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new InternalTotpSecret(Long.valueOf(j), Long.valueOf(j2), Long.valueOf(jm5Var.f8572e), jm5Var.f8569b, str))));
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorTotpHostApi
    public void generateSecret(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        bn2 bn2Var = FlutterFirebaseMultiFactor.Companion.getMultiFactorSessionMap().get(str);
        if (bn2Var == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        pi5 pi5Var = (pi5) bn2Var;
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(pi5Var.f13477e.f7080c));
        firebaseAuth.getClass();
        kx4 kx4Var = firebaseAuth.f2659e;
        String str2 = firebaseAuth.f2665k;
        kx4Var.getClass();
        kx4Var.m6982B(new k95(pi5Var, str2)).continueWithTask(new m75(firebaseAuth, 13)).addOnCompleteListener(new d41(17, n91Var));
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorTotpHostApi
    public void getAssertionForEnrollment(String str, String str2, n91 n91Var) {
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        jm5 jm5Var = multiFactorSecret.get(str);
        if (jm5Var == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        rj4 rj4Var = new rj4(str2, jm5Var, null);
        String string = UUID.randomUUID().toString();
        string.getClass();
        FlutterFirebaseMultiFactor.Companion.getMultiFactorAssertionMap().put(string, rj4Var);
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(string)));
    }

    @Override // io.flutter.plugins.firebase.auth.MultiFactorTotpHostApi
    public void getAssertionForSignIn(String str, String str2, n91 n91Var) {
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        rj4 rj4Var = new rj4(str2, null, str);
        String string = UUID.randomUUID().toString();
        string.getClass();
        FlutterFirebaseMultiFactor.Companion.getMultiFactorAssertionMap().put(string, rj4Var);
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(string)));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Map<String, jm5> getMultiFactorSecret() {
            return FlutterFirebaseTotpMultiFactor.multiFactorSecret;
        }

        private Companion() {
        }
    }
}
