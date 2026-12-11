package io.flutter.plugins.firebase.auth;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.GenericIdpActivity;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import p000.AbstractC2744rg;
import p000.C0522cg;
import p000.C2771s;
import p000.InterfaceC2792sg;
import p000.b41;
import p000.ba0;
import p000.bm0;
import p000.c13;
import p000.d41;
import p000.f41;
import p000.g41;
import p000.h10;
import p000.hc1;
import p000.i01;
import p000.i95;
import p000.jf4;
import p000.k95;
import p000.kx4;
import p000.l76;
import p000.lh0;
import p000.m21;
import p000.m75;
import p000.m95;
import p000.n91;
import p000.nc5;
import p000.o74;
import p000.p95;
import p000.s95;
import p000.se3;
import p000.si0;
import p000.up4;
import p000.vp4;
import p000.wa3;
import p000.xk5;
import p000.za5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseAuthUser implements FirebaseAuthUserHostApi {
    public static final Companion Companion = new Companion(null);
    private Activity activity;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void delete$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } else {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getIdToken$lambda$0(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var, boolean z) {
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
            return;
        }
        try {
            hc1 hc1Var = (hc1) Tasks.await(FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c)).m2230p(currentUserFromPigeon, z));
            PigeonParser pigeonParser = PigeonParser.INSTANCE;
            hc1Var.getClass();
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseTokenResult(hc1Var))));
        } catch (Exception e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.parserExceptionToFlutter(e)))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void linkWithCredential$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        PigeonParser pigeonParser = PigeonParser.INSTANCE;
        Object result = task.getResult();
        result.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseAuthResult((InterfaceC2792sg) result))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void linkWithProvider$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        PigeonParser pigeonParser = PigeonParser.INSTANCE;
        Object result = task.getResult();
        result.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseAuthResult((InterfaceC2792sg) result))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reauthenticateWithCredential$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        PigeonParser pigeonParser = PigeonParser.INSTANCE;
        Object result = task.getResult();
        result.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseAuthResult((InterfaceC2792sg) result))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reauthenticateWithProvider$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        PigeonParser pigeonParser = PigeonParser.INSTANCE;
        Object result = task.getResult();
        result.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseAuthResult((InterfaceC2792sg) result))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reload$lambda$0(n91 n91Var, m21 m21Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        InternalUserDetails firebaseUser = PigeonParser.INSTANCE.parseFirebaseUser(m21Var);
        firebaseUser.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(firebaseUser)));
    }

    private final void reloadAfterUserUpdate(m21 m21Var, n91 n91Var, n91 n91Var2) {
        if (m21Var == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
        } else {
            ((Task) n91Var2.invoke(m21Var)).addOnCompleteListener(new g41(m21Var, n91Var));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reloadAfterUserUpdate$lambda$0(m21 m21Var, n91 n91Var, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            m21Var.m7367k().addOnCompleteListener(new g41(n91Var, m21Var, 1));
        } else {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reloadAfterUserUpdate$lambda$0$0(n91 n91Var, m21 m21Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        InternalUserDetails firebaseUser = PigeonParser.INSTANCE.parseFirebaseUser(m21Var);
        firebaseUser.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(firebaseUser)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendEmailVerification$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } else {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unlink$lambda$0(n91 n91Var, Task task) {
        String message;
        task.getClass();
        if (task.isSuccessful()) {
            PigeonParser pigeonParser = PigeonParser.INSTANCE;
            Object result = task.getResult();
            result.getClass();
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseAuthResult((InterfaceC2792sg) result))));
            return;
        }
        Exception exception = task.getException();
        if (exception == null || (message = exception.getMessage()) == null || !o74.m7975V0(message, "User was not linked to an account with the given provider.", false)) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.parserExceptionToFlutter(exception)))));
        } else {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noSuchProvider()))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task updateEmail$lambda$0(String str, m21 m21Var) {
        m21Var.getClass();
        lh0.m7225h(str);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) m21Var).f7080c));
        firebaseAuth.getClass();
        lh0.m7225h(str);
        kx4 kx4Var = firebaseAuth.f2659e;
        C0618a c0618a = firebaseAuth.f2655a;
        i01 i01Var = new i01(firebaseAuth, 0);
        kx4Var.getClass();
        p95 p95Var = new p95(str, 4);
        p95Var.m11241e(c0618a);
        p95Var.f18864d = m21Var;
        p95Var.f18865e = i01Var;
        p95Var.m11242g(i01Var);
        Task taskM6982B = kx4Var.m6982B(p95Var);
        taskM6982B.getClass();
        return taskM6982B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task updatePassword$lambda$0(String str, m21 m21Var) {
        m21Var.getClass();
        lh0.m7225h(str);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) m21Var).f7080c));
        firebaseAuth.getClass();
        lh0.m7225h(str);
        kx4 kx4Var = firebaseAuth.f2659e;
        C0618a c0618a = firebaseAuth.f2655a;
        i01 i01Var = new i01(firebaseAuth, 0);
        kx4Var.getClass();
        p95 p95Var = new p95(str, 3);
        p95Var.m11241e(c0618a);
        p95Var.f18864d = m21Var;
        p95Var.f18865e = i01Var;
        p95Var.m11242g(i01Var);
        Task taskM6982B = kx4Var.m6982B(p95Var);
        taskM6982B.getClass();
        return taskM6982B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task updatePhoneNumber$lambda$0(wa3 wa3Var, m21 m21Var) {
        m21Var.getClass();
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) m21Var).f7080c));
        firebaseAuth.getClass();
        lh0.m7228k(wa3Var);
        kx4 kx4Var = firebaseAuth.f2659e;
        C0618a c0618a = firebaseAuth.f2655a;
        wa3 wa3Var2 = (wa3) wa3Var.clone();
        i01 i01Var = new i01(firebaseAuth, 0);
        kx4Var.getClass();
        nc5.m7719a();
        s95 s95Var = new s95(wa3Var2, 1);
        s95Var.m11241e(c0618a);
        s95Var.f18864d = m21Var;
        s95Var.f18865e = i01Var;
        s95Var.m11242g(i01Var);
        Task taskM6982B = kx4Var.m6982B(s95Var);
        taskM6982B.getClass();
        return taskM6982B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Task updateProfile$lambda$1(up4 up4Var, m21 m21Var) {
        m21Var.getClass();
        String str = up4Var.f17113a;
        Uri uri = up4Var.f17114b;
        vp4 vp4Var = new vp4(str, uri == null ? null : uri.toString(), up4Var.f17115c, up4Var.f17116d);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) m21Var).f7080c));
        firebaseAuth.getClass();
        kx4 kx4Var = firebaseAuth.f2659e;
        C0618a c0618a = firebaseAuth.f2655a;
        i01 i01Var = new i01(firebaseAuth, 0);
        kx4Var.getClass();
        k95 k95Var = new k95(vp4Var);
        k95Var.m11241e(c0618a);
        k95Var.f18864d = m21Var;
        k95Var.f18865e = i01Var;
        k95Var.m11242g(i01Var);
        Task taskM6982B = kx4Var.m6982B(k95Var);
        taskM6982B.getClass();
        return taskM6982B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyBeforeUpdateEmail$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } else {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void delete(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
            return;
        }
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c));
        kx4 kx4Var = firebaseAuth.f2659e;
        l76 l76Var = new l76(firebaseAuth, currentUserFromPigeon);
        kx4Var.getClass();
        m95 m95Var = new m95(5, 0);
        m95Var.f18864d = currentUserFromPigeon;
        m95Var.f18865e = l76Var;
        m95Var.m11242g(l76Var);
        kx4Var.m6982B(m95Var).addOnCompleteListener(new d41(8, n91Var));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void getIdToken(AuthPigeonFirebaseApp authPigeonFirebaseApp, boolean z, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b41(authPigeonFirebaseApp, n91Var, z));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void linkWithCredential(AuthPigeonFirebaseApp authPigeonFirebaseApp, Map<String, ? extends Object> map, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        map.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        AbstractC2744rg credential = PigeonParser.INSTANCE.getCredential(map);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
        } else if (credential == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.invalidCredential()))));
        } else {
            FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c)).m2229o(currentUserFromPigeon, credential).addOnCompleteListener(new d41(3, n91Var));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void linkWithProvider(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalSignInProvider internalSignInProvider, n91 n91Var) {
        Task task;
        authPigeonFirebaseApp.getClass();
        internalSignInProvider.getClass();
        n91Var.getClass();
        Companion companion = Companion;
        m21 currentUserFromPigeon = companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        c13 c13VarBuildOAuthProvider = companion.buildOAuthProvider(internalSignInProvider);
        currentUserFromPigeon.getClass();
        Activity activity = this.activity;
        if (activity == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        lh0.m7228k(c13VarBuildOAuthProvider);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c));
        firebaseAuth.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (firebaseAuth.f2674t.f9354b.m2248d(activity, taskCompletionSource, firebaseAuth, currentUserFromPigeon)) {
            xk5.m11344c(activity.getApplicationContext(), firebaseAuth, currentUserFromPigeon);
            Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
            intent.setClass(activity, GenericIdpActivity.class);
            intent.setPackage(activity.getPackageName());
            intent.putExtras(c13VarBuildOAuthProvider.f1950a);
            activity.startActivity(intent);
            task = taskCompletionSource.getTask();
        } else {
            task = Tasks.forException(za5.m11906a(new Status(17057, null, null, null)));
        }
        task.addOnCompleteListener(new d41(5, n91Var));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void reauthenticateWithCredential(AuthPigeonFirebaseApp authPigeonFirebaseApp, Map<String, ? extends Object> map, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        map.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        AbstractC2744rg credential = PigeonParser.INSTANCE.getCredential(map);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
        } else if (credential == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.invalidCredential()))));
        } else {
            FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c)).m2232w(currentUserFromPigeon, credential).addOnCompleteListener(new d41(10, n91Var));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void reauthenticateWithProvider(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalSignInProvider internalSignInProvider, n91 n91Var) {
        Task task;
        authPigeonFirebaseApp.getClass();
        internalSignInProvider.getClass();
        n91Var.getClass();
        Companion companion = Companion;
        m21 currentUserFromPigeon = companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        c13 c13VarBuildOAuthProvider = companion.buildOAuthProvider(internalSignInProvider);
        currentUserFromPigeon.getClass();
        Activity activity = this.activity;
        if (activity == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        lh0.m7228k(c13VarBuildOAuthProvider);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c));
        firebaseAuth.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (firebaseAuth.f2674t.f9354b.m2248d(activity, taskCompletionSource, firebaseAuth, currentUserFromPigeon)) {
            xk5.m11344c(activity.getApplicationContext(), firebaseAuth, currentUserFromPigeon);
            Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
            intent.setClass(activity, GenericIdpActivity.class);
            intent.setPackage(activity.getPackageName());
            intent.putExtras(c13VarBuildOAuthProvider.f1950a);
            activity.startActivity(intent);
            task = taskCompletionSource.getTask();
        } else {
            task = Tasks.forException(za5.m11906a(new Status(17057, null, null, null)));
        }
        task.addOnCompleteListener(new d41(7, n91Var));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void reload(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
        } else {
            currentUserFromPigeon.m7367k().addOnCompleteListener(new g41(n91Var, currentUserFromPigeon, 2));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void sendEmailVerification(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalActionCodeSettings internalActionCodeSettings, n91 n91Var) {
        Task taskContinueWithTask;
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
            return;
        }
        boolean z = false;
        if (internalActionCodeSettings == null) {
            taskContinueWithTask = FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c)).m2230p(currentUserFromPigeon, false).continueWithTask(new m75(currentUserFromPigeon, 2));
        } else {
            taskContinueWithTask = FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c)).m2230p(currentUserFromPigeon, false).continueWithTask(new se3(currentUserFromPigeon, PigeonParser.INSTANCE.getActionCodeSettings(internalActionCodeSettings), 19, z));
        }
        taskContinueWithTask.getClass();
        taskContinueWithTask.addOnCompleteListener(new d41(6, n91Var));
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void unlink(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        Task taskM6982B;
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
            return;
        }
        lh0.m7225h(str);
        i95 i95Var = (i95) currentUserFromPigeon;
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(i95Var.f7080c));
        firebaseAuth.getClass();
        lh0.m7225h(str);
        kx4 kx4Var = firebaseAuth.f2659e;
        C0618a c0618a = firebaseAuth.f2655a;
        i01 i01Var = new i01(firebaseAuth, 0);
        kx4Var.getClass();
        lh0.m7228k(c0618a);
        lh0.m7225h(str);
        ArrayList arrayList = i95Var.f7083f;
        if ((arrayList == null || arrayList.contains(str)) && !currentUserFromPigeon.mo4876j()) {
            int i = 2;
            if (str.equals("password")) {
                m95 m95Var = new m95(i, i);
                m95Var.f18863c = c0618a;
                m95Var.f18864d = currentUserFromPigeon;
                m95Var.f18865e = i01Var;
                m95Var.m11242g(i01Var);
                taskM6982B = kx4Var.m6982B(m95Var);
            } else {
                p95 p95Var = new p95(i);
                lh0.m7226i(str, "provider cannot be null or empty");
                p95Var.f13267v = str;
                p95Var.f18863c = c0618a;
                p95Var.f18864d = currentUserFromPigeon;
                p95Var.f18865e = i01Var;
                p95Var.m11242g(i01Var);
                taskM6982B = kx4Var.m6982B(p95Var);
            }
        } else {
            taskM6982B = Tasks.forException(za5.m11906a(new Status(17016, str, null, null)));
        }
        taskM6982B.addOnCompleteListener(new d41(4, n91Var));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void updateEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        reloadAfterUserUpdate(Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp), n91Var, new f41(str, 1));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void updatePassword(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        reloadAfterUserUpdate(Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp), n91Var, new f41(str, 0));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void updatePhoneNumber(AuthPigeonFirebaseApp authPigeonFirebaseApp, Map<String, ? extends Object> map, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        map.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
            return;
        }
        AbstractC2744rg credential = PigeonParser.INSTANCE.getCredential(map);
        wa3 wa3Var = credential instanceof wa3 ? (wa3) credential : null;
        if (wa3Var == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.invalidCredential()))));
        } else {
            reloadAfterUserUpdate(currentUserFromPigeon, n91Var, new C2771s(wa3Var, 10));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void updateProfile(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalUserProfile internalUserProfile, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        internalUserProfile.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
            return;
        }
        up4 up4Var = new up4();
        if (internalUserProfile.getDisplayNameChanged()) {
            String displayName = internalUserProfile.getDisplayName();
            if (displayName == null) {
                up4Var.f17115c = true;
            } else {
                up4Var.f17113a = displayName;
            }
        }
        if (internalUserProfile.getPhotoUrlChanged()) {
            String photoUrl = internalUserProfile.getPhotoUrl();
            Uri uri = photoUrl != null ? Uri.parse(photoUrl) : null;
            if (uri == null) {
                up4Var.f17116d = true;
            } else {
                up4Var.f17114b = uri;
            }
        }
        reloadAfterUserUpdate(currentUserFromPigeon, n91Var, new C2771s(up4Var, 9));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthUserHostApi
    public void verifyBeforeUpdateEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, InternalActionCodeSettings internalActionCodeSettings, n91 n91Var) {
        Task taskContinueWithTask;
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        m21 currentUserFromPigeon = Companion.getCurrentUserFromPigeon(authPigeonFirebaseApp);
        if (currentUserFromPigeon == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.noUser()))));
            return;
        }
        if (internalActionCodeSettings == null) {
            taskContinueWithTask = FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c)).m2230p(currentUserFromPigeon, false).continueWithTask(new jf4(currentUserFromPigeon, str, null, 18, false));
        } else {
            taskContinueWithTask = FirebaseAuth.getInstance(C0618a.m2197f(((i95) currentUserFromPigeon).f7080c)).m2230p(currentUserFromPigeon, false).continueWithTask(new jf4(currentUserFromPigeon, str, PigeonParser.INSTANCE.getActionCodeSettings(internalActionCodeSettings), 18, false));
        }
        taskContinueWithTask.getClass();
        taskContinueWithTask.addOnCompleteListener(new d41(9, n91Var));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final c13 buildOAuthProvider(InternalSignInProvider internalSignInProvider) {
            internalSignInProvider.getClass();
            bm0 bm0VarM1769a = c13.m1769a(internalSignInProvider.getProviderId(), FirebaseAuth.getInstance());
            Bundle bundle = (Bundle) bm0VarM1769a.f1636b;
            List<String> scopes = internalSignInProvider.getScopes();
            if (scopes != null) {
                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(h10.m4360B0(scopes)));
            }
            Map<String, String> customParameters = internalSignInProvider.getCustomParameters();
            if (customParameters != null) {
                HashMap map = new HashMap();
                for (Map.Entry<String, String> entry : customParameters.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (key != null && value != null) {
                        map.put(key, value);
                    }
                }
                bm0VarM1769a.m1551f(map);
            }
            return new c13(bundle);
        }

        public final m21 getCurrentUserFromPigeon(AuthPigeonFirebaseApp authPigeonFirebaseApp) {
            authPigeonFirebaseApp.getClass();
            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(authPigeonFirebaseApp.getAppName()));
            firebaseAuth.getClass();
            String tenantId = authPigeonFirebaseApp.getTenantId();
            if (tenantId != null) {
                firebaseAuth.m2224j(tenantId);
            }
            return firebaseAuth.m2218d();
        }

        private Companion() {
        }
    }
}
