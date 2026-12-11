package io.flutter.plugins.firebase.auth;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.GenericIdpActivity;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import p000.AbstractC2744rg;
import p000.C0522cg;
import p000.C1508h5;
import p000.InterfaceC1426f5;
import p000.InterfaceC2792sg;
import p000.an2;
import p000.b26;
import p000.b95;
import p000.ba0;
import p000.bb3;
import p000.bg5;
import p000.bm0;
import p000.bn2;
import p000.c13;
import p000.c41;
import p000.d41;
import p000.e41;
import p000.gu0;
import p000.h10;
import p000.i95;
import p000.j01;
import p000.k75;
import p000.k95;
import p000.kx4;
import p000.lh0;
import p000.m21;
import p000.mr0;
import p000.n91;
import p000.nz1;
import p000.o60;
import p000.p95;
import p000.rl5;
import p000.se3;
import p000.si0;
import p000.tu0;
import p000.u30;
import p000.wa3;
import p000.wc6;
import p000.wy5;
import p000.xk5;
import p000.yi5;
import p000.ym2;
import p000.za5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseAuthPlugin implements FlutterFirebasePlugin, FlutterPlugin, ActivityAware, FirebaseAuthHostApi {
    private static final String METHOD_CHANNEL_NAME = "plugins.flutter.io/firebase_auth";
    private Activity activity;
    private MethodChannel channel;
    private BinaryMessenger messenger;
    public static final Companion Companion = new Companion(null);
    private static final HashMap<Integer, AbstractC2744rg> authCredentials = new HashMap<>();
    private final Map<EventChannel, EventChannel.StreamHandler> streamHandlers = new HashMap();
    private final FlutterFirebaseAuthUser firebaseAuthUser = new FlutterFirebaseAuthUser();
    private final FlutterFirebaseMultiFactor firebaseMultiFactor = new FlutterFirebaseMultiFactor();
    private final FlutterFirebaseTotpMultiFactor firebaseTotpMultiFactor = new FlutterFirebaseTotpMultiFactor();
    private final FlutterFirebaseTotpSecret firebaseTotpSecret = new FlutterFirebaseTotpSecret();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyActionCode$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeVoid(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkActionCode$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        PigeonParser pigeonParser = PigeonParser.INSTANCE;
        Object result = task.getResult();
        result.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseActionCodeResult((InterfaceC1426f5) result))));
    }

    private final void completeAuthResult(Task<InterfaceC2792sg> task, n91 n91Var) {
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        PigeonParser pigeonParser = PigeonParser.INSTANCE;
        InterfaceC2792sg result = task.getResult();
        result.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(pigeonParser.parseAuthResult(result))));
    }

    private final void completeVoid(Task<?> task, n91 n91Var) {
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } else {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmPasswordReset$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeVoid(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createUserWithEmailAndPassword$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeAuthResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, TaskCompletionSource taskCompletionSource) {
        try {
            flutterFirebaseAuthPlugin.removeEventListeners();
            authCredentials.clear();
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchSignInMethodsForEmail$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
        } else {
            List list = ((yi5) task.getResult()).f19778a;
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(list != null ? h10.m4360B0(list) : mr0.f10746a)));
        }
    }

    private final Activity getActivity() {
        return this.activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$0(C0618a c0618a, TaskCompletionSource taskCompletionSource) {
        try {
            HashMap map = new HashMap();
            c0618a.getClass();
            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(c0618a);
            firebaseAuth.getClass();
            m21 m21VarM2218d = firebaseAuth.m2218d();
            String strM2219e = firebaseAuth.m2219e();
            PigeonParser pigeonParser = PigeonParser.INSTANCE;
            InternalUserDetails firebaseUser = pigeonParser.parseFirebaseUser(m21VarM2218d);
            if (strM2219e != null) {
                map.put("APP_LANGUAGE_CODE", strM2219e);
            }
            if (firebaseUser != null) {
                map.put("APP_CURRENT_USER", pigeonParser.manuallyToList(firebaseUser));
            }
            taskCompletionSource.setResult(map);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final void initInstance(BinaryMessenger binaryMessenger) {
        FlutterFirebasePluginRegistry.registerPlugin(METHOD_CHANNEL_NAME, this);
        this.channel = new MethodChannel(binaryMessenger, METHOD_CHANNEL_NAME);
        FirebaseAuthHostApi.Companion.setUp$default(FirebaseAuthHostApi.Companion, binaryMessenger, this, null, 4, null);
        FirebaseAuthUserHostApi.Companion.setUp$default(FirebaseAuthUserHostApi.Companion, binaryMessenger, this.firebaseAuthUser, null, 4, null);
        MultiFactorUserHostApi.Companion.setUp$default(MultiFactorUserHostApi.Companion, binaryMessenger, this.firebaseMultiFactor, null, 4, null);
        MultiFactoResolverHostApi.Companion.setUp$default(MultiFactoResolverHostApi.Companion, binaryMessenger, this.firebaseMultiFactor, null, 4, null);
        MultiFactorTotpHostApi.Companion.setUp$default(MultiFactorTotpHostApi.Companion, binaryMessenger, this.firebaseTotpMultiFactor, null, 4, null);
        MultiFactorTotpSecretHostApi.Companion.setUp$default(MultiFactorTotpSecretHostApi.Companion, binaryMessenger, this.firebaseTotpSecret, null, 4, null);
        this.messenger = binaryMessenger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeRecaptchaConfig$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeVoid(task, n91Var);
    }

    private final void removeEventListeners() {
        for (Map.Entry<EventChannel, EventChannel.StreamHandler> entry : this.streamHandlers.entrySet()) {
            EventChannel key = entry.getKey();
            entry.getValue().onCancel(null);
            key.setStreamHandler(null);
        }
        this.streamHandlers.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void revokeAccessToken$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeVoid(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendPasswordResetEmail$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeVoid(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendSignInLinkToEmail$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeVoid(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signInAnonymously$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeAuthResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signInWithCredential$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeAuthResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signInWithCustomToken$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeAuthResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signInWithEmailAndPassword$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeAuthResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signInWithEmailLink$lambda$0(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeAuthResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signInWithProvider$lambda$2(FlutterFirebaseAuthPlugin flutterFirebaseAuthPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAuthPlugin.completeAuthResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyPasswordResetCode$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (!task.isSuccessful()) {
            ba0.m1386y(task, FlutterFirebaseAuthPluginException.INSTANCE, n91Var);
            return;
        }
        String str = (String) task.getResult();
        if (str == null) {
            str = "";
        }
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyPhoneNumber$lambda$0(wa3 wa3Var) {
        wa3Var.getClass();
        authCredentials.put(Integer.valueOf(wa3Var.hashCode()), wa3Var);
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void applyActionCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        kx4 kx4Var = authFromPigeon.f2659e;
        C0618a c0618a = authFromPigeon.f2655a;
        String str2 = authFromPigeon.f2665k;
        kx4Var.getClass();
        b95 b95Var = new b95(str, str2, 1);
        b95Var.m11241e(c0618a);
        kx4Var.m6982B(b95Var).addOnCompleteListener(new c41(this, n91Var, 1));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void checkActionCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        kx4 kx4Var = authFromPigeon.f2659e;
        C0618a c0618a = authFromPigeon.f2655a;
        String str2 = authFromPigeon.f2665k;
        kx4Var.getClass();
        b95 b95Var = new b95(str, str2, 0);
        b95Var.m11241e(c0618a);
        kx4Var.m6982B(b95Var).addOnCompleteListener(new d41(1, n91Var));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void confirmPasswordReset(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        lh0.m7225h(str2);
        kx4 kx4Var = authFromPigeon.f2659e;
        C0618a c0618a = authFromPigeon.f2655a;
        String str3 = authFromPigeon.f2665k;
        kx4Var.getClass();
        k95 k95Var = new k95(0, str, str2, str3);
        k95Var.m11241e(c0618a);
        kx4Var.m6982B(k95Var).addOnCompleteListener(new c41(this, n91Var, 12));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void createUserWithEmailAndPassword(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        lh0.m7225h(str2);
        new wy5(authFromPigeon, str, str2, 1).m11796B(authFromPigeon, authFromPigeon.f2665k, authFromPigeon.f2669o).addOnCompleteListener(new c41(this, n91Var, 6));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Void> didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new tu0(8, this, taskCompletionSource));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void fetchSignInMethodsForEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        kx4 kx4Var = authFromPigeon.f2659e;
        C0618a c0618a = authFromPigeon.f2655a;
        String str2 = authFromPigeon.f2665k;
        kx4Var.getClass();
        b95 b95Var = new b95(str, str2, 2);
        b95Var.m11241e(c0618a);
        kx4Var.m6982B(b95Var).addOnCompleteListener(new d41(0, n91Var));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Map<String, Object>> getPluginConstantsForFirebaseApp(C0618a c0618a) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e41(c0618a, taskCompletionSource, 0));
        Task<Map<String, Object>> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void initializeRecaptchaConfig(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        Companion.getAuthFromPigeon(authPigeonFirebaseApp).m2221g().addOnCompleteListener(new c41(this, n91Var, 11));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.getClass();
        Activity activity = activityPluginBinding.getActivity();
        this.activity = activity;
        this.firebaseAuthUser.setActivity(activity);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger.getClass();
        initInstance(binaryMessenger);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.activity = null;
        this.firebaseAuthUser.setActivity(null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.activity = null;
        this.firebaseAuthUser.setActivity(null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        BinaryMessenger binaryMessenger = this.messenger;
        if (binaryMessenger == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        FirebaseAuthHostApi.Companion.setUp$default(FirebaseAuthHostApi.Companion, binaryMessenger, null, null, 4, null);
        FirebaseAuthUserHostApi.Companion.setUp$default(FirebaseAuthUserHostApi.Companion, binaryMessenger, null, null, 4, null);
        MultiFactorUserHostApi.Companion.setUp$default(MultiFactorUserHostApi.Companion, binaryMessenger, null, null, 4, null);
        MultiFactoResolverHostApi.Companion.setUp$default(MultiFactoResolverHostApi.Companion, binaryMessenger, null, null, 4, null);
        MultiFactorTotpHostApi.Companion.setUp$default(MultiFactorTotpHostApi.Companion, binaryMessenger, null, null, 4, null);
        MultiFactorTotpSecretHostApi.Companion.setUp$default(MultiFactorTotpSecretHostApi.Companion, binaryMessenger, null, null, 4, null);
        this.channel = null;
        this.messenger = null;
        removeEventListeners();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.getClass();
        Activity activity = activityPluginBinding.getActivity();
        this.activity = activity;
        this.firebaseAuthUser.setActivity(activity);
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void registerAuthStateListener(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        try {
            FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
            AuthStateChannelStreamHandler authStateChannelStreamHandler = new AuthStateChannelStreamHandler(authFromPigeon);
            String str = "plugins.flutter.io/firebase_auth/auth-state/" + authFromPigeon.f2655a.getName();
            EventChannel eventChannel = new EventChannel(this.messenger, str);
            eventChannel.setStreamHandler(authStateChannelStreamHandler);
            this.streamHandlers.put(eventChannel, authStateChannelStreamHandler);
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(str)));
        } catch (Exception e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void registerIdTokenListener(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        try {
            FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
            IdTokenChannelStreamHandler idTokenChannelStreamHandler = new IdTokenChannelStreamHandler(authFromPigeon);
            String str = "plugins.flutter.io/firebase_auth/id-token/" + authFromPigeon.f2655a.getName();
            EventChannel eventChannel = new EventChannel(this.messenger, str);
            eventChannel.setStreamHandler(idTokenChannelStreamHandler);
            this.streamHandlers.put(eventChannel, idTokenChannelStreamHandler);
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(str)));
        } catch (Exception e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void revokeAccessToken(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        m21 m21VarM2218d = authFromPigeon.m2218d();
        lh0.m7228k(m21VarM2218d);
        FirebaseAuth.getInstance(C0618a.m2197f(((i95) m21VarM2218d).f7080c)).m2230p(m21VarM2218d, false).continueWithTask(new se3(authFromPigeon, str, 28, false)).addOnCompleteListener(new c41(this, n91Var, 7));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void revokeTokenWithAuthorizationCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void sendPasswordResetEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, InternalActionCodeSettings internalActionCodeSettings, n91 n91Var) {
        Task taskM2222h;
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        if (internalActionCodeSettings == null) {
            authFromPigeon.getClass();
            lh0.m7225h(str);
            taskM2222h = authFromPigeon.m2222h(null, str);
        } else {
            taskM2222h = authFromPigeon.m2222h(PigeonParser.INSTANCE.getActionCodeSettings(internalActionCodeSettings), str);
        }
        taskM2222h.getClass();
        taskM2222h.addOnCompleteListener(new c41(this, n91Var, 2));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void sendSignInLinkToEmail(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, InternalActionCodeSettings internalActionCodeSettings, n91 n91Var) {
        Task taskM11796B;
        authPigeonFirebaseApp.getClass();
        str.getClass();
        internalActionCodeSettings.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        C1508h5 actionCodeSettings = PigeonParser.INSTANCE.getActionCodeSettings(internalActionCodeSettings);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        lh0.m7228k(actionCodeSettings);
        if (actionCodeSettings.f6360v) {
            String str2 = authFromPigeon.f2663i;
            if (str2 != null) {
                actionCodeSettings.f6361w = str2;
            }
            taskM11796B = new b26(authFromPigeon, str, actionCodeSettings, 1).m11796B(authFromPigeon, authFromPigeon.f2665k, authFromPigeon.f2667m);
        } else {
            C0522cg.m1952l("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
            taskM11796B = null;
        }
        taskM11796B.addOnCompleteListener(new c41(this, n91Var, 3));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void setLanguageCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        try {
            FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
            if (str == null) {
                synchronized (authFromPigeon.f2662h) {
                    authFromPigeon.f2663i = u30.m10293n0();
                }
            } else {
                authFromPigeon.getClass();
                lh0.m7225h(str);
                synchronized (authFromPigeon.f2662h) {
                    authFromPigeon.f2663i = str;
                }
            }
            String strM2219e = authFromPigeon.m2219e();
            if (strM2219e == null) {
                strM2219e = "";
            }
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(strM2219e)));
        } catch (Exception e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void setSettings(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalFirebaseAuthSettings internalFirebaseAuthSettings, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        internalFirebaseAuthSettings.getClass();
        n91Var.getClass();
        try {
            FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
            o60 o60Var = authFromPigeon.f2661g;
            o60 o60Var2 = authFromPigeon.f2661g;
            o60Var.f11632a = internalFirebaseAuthSettings.getAppVerificationDisabledForTesting();
            if (internalFirebaseAuthSettings.getForceRecaptchaFlow() != null) {
                Boolean forceRecaptchaFlow = internalFirebaseAuthSettings.getForceRecaptchaFlow();
                forceRecaptchaFlow.getClass();
                o60Var2.f11633b = forceRecaptchaFlow.booleanValue();
            }
            if (internalFirebaseAuthSettings.getPhoneNumber() != null && internalFirebaseAuthSettings.getSmsCode() != null) {
                String phoneNumber = internalFirebaseAuthSettings.getPhoneNumber();
                String smsCode = internalFirebaseAuthSettings.getSmsCode();
                o60Var2.f11634c = phoneNumber;
                o60Var2.f11635d = smsCode;
            }
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(null)));
        } catch (Exception e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void signInAnonymously(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        Task taskM6982B;
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        m21 m21Var = authFromPigeon.f2660f;
        if (m21Var == null || !m21Var.mo4876j()) {
            kx4 kx4Var = authFromPigeon.f2659e;
            C0618a c0618a = authFromPigeon.f2655a;
            j01 j01Var = new j01(authFromPigeon);
            String str = authFromPigeon.f2665k;
            kx4Var.getClass();
            p95 p95Var = new p95(str, 1);
            p95Var.m11241e(c0618a);
            p95Var.f18865e = j01Var;
            taskM6982B = kx4Var.m6982B(p95Var);
        } else {
            i95 i95Var = (i95) authFromPigeon.f2660f;
            i95Var.f7087y = false;
            taskM6982B = Tasks.forResult(new wc6(i95Var));
        }
        taskM6982B.addOnCompleteListener(new c41(this, n91Var, 5));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void signInWithCredential(AuthPigeonFirebaseApp authPigeonFirebaseApp, Map<String, ? extends Object> map, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        map.getClass();
        n91Var.getClass();
        AbstractC2744rg credential = PigeonParser.INSTANCE.getCredential(map);
        if (credential == null) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(AbstractC2425a.m6889a(FlutterFirebaseAuthPluginException.INSTANCE.invalidCredential()))));
        } else {
            Companion.getAuthFromPigeon(authPigeonFirebaseApp).m2225k(credential).addOnCompleteListener(new c41(this, n91Var, 4));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void signInWithCustomToken(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        kx4 kx4Var = authFromPigeon.f2659e;
        C0618a c0618a = authFromPigeon.f2655a;
        String str2 = authFromPigeon.f2665k;
        j01 j01Var = new j01(authFromPigeon);
        kx4Var.getClass();
        k95 k95Var = new k95(str, str2);
        k95Var.m11241e(c0618a);
        k95Var.f18865e = j01Var;
        kx4Var.m6982B(k95Var).addOnCompleteListener(new c41(this, n91Var, 9));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void signInWithEmailAndPassword(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        lh0.m7225h(str2);
        String str3 = authFromPigeon.f2665k;
        new k75(authFromPigeon, str, false, null, str2, str3).m11796B(authFromPigeon, str3, authFromPigeon.f2668n).addOnCompleteListener(new c41(this, n91Var, 0));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void signInWithEmailLink(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        authFromPigeon.m2225k(rl5.m9595n(str, str2)).addOnCompleteListener(new c41(this, n91Var, 10));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void signInWithProvider(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalSignInProvider internalSignInProvider, n91 n91Var) {
        Task task;
        authPigeonFirebaseApp.getClass();
        internalSignInProvider.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        bm0 bm0VarM1769a = c13.m1769a(internalSignInProvider.getProviderId(), authFromPigeon);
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
        Activity activity = getActivity();
        if (activity == null) {
            C0522cg.m1953m("Required value was null.");
            return;
        }
        c13 c13Var = new c13(bundle);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (authFromPigeon.f2674t.f9354b.m2248d(activity, taskCompletionSource, authFromPigeon, null)) {
            xk5.m11343b(activity.getApplicationContext(), authFromPigeon);
            Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
            intent.setClass(activity, GenericIdpActivity.class);
            intent.setPackage(activity.getPackageName());
            intent.putExtras(c13Var.f1950a);
            activity.startActivity(intent);
            task = taskCompletionSource.getTask();
        } else {
            task = Tasks.forException(za5.m11906a(new Status(17057, null, null, null)));
        }
        task.addOnCompleteListener(new c41(this, n91Var, 8));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void signOut(AuthPigeonFirebaseApp authPigeonFirebaseApp, n91 n91Var) {
        Map<String, ym2> map;
        authPigeonFirebaseApp.getClass();
        n91Var.getClass();
        try {
            FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
            if (authFromPigeon.m2218d() != null && (map = FlutterFirebaseMultiFactor.Companion.getMultiFactorUserMap().get(authPigeonFirebaseApp.getAppName())) != null) {
                m21 m21VarM2218d = authFromPigeon.m2218d();
                m21VarM2218d.getClass();
                map.remove(((i95) m21VarM2218d).f7079b.f8444a);
            }
            authFromPigeon.m2226l();
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } catch (Exception e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void useEmulator(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, long j, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        try {
            Companion.getAuthFromPigeon(authPigeonFirebaseApp).m2227m(str, (int) j);
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } catch (Exception e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void verifyPasswordResetCode(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        str.getClass();
        n91Var.getClass();
        FirebaseAuth authFromPigeon = Companion.getAuthFromPigeon(authPigeonFirebaseApp);
        authFromPigeon.getClass();
        lh0.m7225h(str);
        kx4 kx4Var = authFromPigeon.f2659e;
        C0618a c0618a = authFromPigeon.f2655a;
        String str2 = authFromPigeon.f2665k;
        kx4Var.getClass();
        b95 b95Var = new b95(str, str2, 3);
        b95Var.m11241e(c0618a);
        kx4Var.m6982B(b95Var).addOnCompleteListener(new d41(2, n91Var));
    }

    @Override // io.flutter.plugins.firebase.auth.FirebaseAuthHostApi
    public void verifyPhoneNumber(AuthPigeonFirebaseApp authPigeonFirebaseApp, InternalVerifyPhoneNumberRequest internalVerifyPhoneNumberRequest, n91 n91Var) {
        authPigeonFirebaseApp.getClass();
        internalVerifyPhoneNumberRequest.getClass();
        n91Var.getClass();
        try {
            String str = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID();
            EventChannel eventChannel = new EventChannel(this.messenger, str);
            bb3 bb3Var = null;
            bn2 bn2Var = internalVerifyPhoneNumberRequest.getMultiFactorSessionId() != null ? FlutterFirebaseMultiFactor.Companion.getMultiFactorSessionMap().get(internalVerifyPhoneNumberRequest.getMultiFactorSessionId()) : null;
            String multiFactorInfoId = internalVerifyPhoneNumberRequest.getMultiFactorInfoId();
            if (multiFactorInfoId != null) {
                Iterator<bg5> it = FlutterFirebaseMultiFactor.Companion.getMultiFactorResolverMap().values().iterator();
                while (it.hasNext()) {
                    for (an2 an2Var : it.next().m1460i()) {
                        if (nz1.m7903b(an2Var.getUid(), multiFactorInfoId) && (an2Var instanceof bb3)) {
                            bb3Var = (bb3) an2Var;
                            break;
                        }
                    }
                }
            }
            PhoneNumberVerificationStreamHandler phoneNumberVerificationStreamHandler = new PhoneNumberVerificationStreamHandler(getActivity(), authPigeonFirebaseApp, internalVerifyPhoneNumberRequest, bn2Var, bb3Var, new gu0(19));
            eventChannel.setStreamHandler(phoneNumberVerificationStreamHandler);
            this.streamHandlers.put(eventChannel, phoneNumberVerificationStreamHandler);
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(str)));
        } catch (Exception e) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(e))));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final HashMap<Integer, AbstractC2744rg> getAuthCredentials() {
            return FlutterFirebaseAuthPlugin.authCredentials;
        }

        public final FirebaseAuth getAuthFromPigeon(AuthPigeonFirebaseApp authPigeonFirebaseApp) {
            authPigeonFirebaseApp.getClass();
            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(authPigeonFirebaseApp.getAppName()));
            firebaseAuth.getClass();
            String tenantId = authPigeonFirebaseApp.getTenantId();
            if (tenantId != null) {
                firebaseAuth.m2224j(tenantId);
            }
            String str = FlutterFirebasePlugin.customAuthDomain.get(authPigeonFirebaseApp.getAppName());
            if (str != null) {
                firebaseAuth.m2223i(str);
            }
            String customAuthDomain = authPigeonFirebaseApp.getCustomAuthDomain();
            if (customAuthDomain != null) {
                firebaseAuth.m2223i(customAuthDomain);
            }
            return firebaseAuth;
        }

        private Companion() {
        }
    }
}
