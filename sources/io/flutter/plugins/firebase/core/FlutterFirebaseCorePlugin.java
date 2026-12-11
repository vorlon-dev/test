package io.flutter.plugins.firebase.core;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import p000.ComponentCallbacks2C3052ym;
import p000.RunnableC0473bd;
import p000.d41;
import p000.h41;
import p000.i41;
import p000.lh0;
import p000.n91;
import p000.nr0;
import p000.tu0;
import p000.x11;
import p000.xt0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseCorePlugin implements FlutterPlugin, FirebaseCoreHostApi, FirebaseAppHostApi {
    private Context applicationContext;
    private boolean coreInitialized;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void delete$lambda$0(String str, TaskCompletionSource taskCompletionSource) {
        try {
            C0618a.m2197f(str).m2201b();
            taskCompletionSource.setResult(Unit.INSTANCE);
        } catch (IllegalStateException unused) {
            taskCompletionSource.setResult(Unit.INSTANCE);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final Task<CoreInitializeResponse> firebaseAppToPigeon(C0618a c0618a) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0473bd(c0618a, taskCompletionSource, this, 19));
        Task<CoreInitializeResponse> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void firebaseAppToPigeon$lambda$0(C0618a c0618a, TaskCompletionSource taskCompletionSource, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin) {
        try {
            Map map = (Map) Tasks.await(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(c0618a));
            if (map == null) {
                map = nr0.f11321a;
            }
            HashMap map2 = new HashMap(map.size());
            for (Map.Entry entry : map.entrySet()) {
                map2.put((String) entry.getKey(), entry.getValue());
            }
            String name = c0618a.getName();
            name.getClass();
            c0618a.m2200a();
            x11 x11Var = c0618a.f2643c;
            x11Var.getClass();
            taskCompletionSource.setResult(new CoreInitializeResponse(name, flutterFirebaseCorePlugin.firebaseOptionsToPigeon(x11Var), Boolean.valueOf(c0618a.m2205k()), map2));
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final CoreFirebaseOptions firebaseOptionsToPigeon(x11 x11Var) {
        String str = x11Var.f18660a;
        if (str == null) {
            str = "";
        }
        String str2 = x11Var.f18661b;
        str2.getClass();
        String str3 = x11Var.f18664e;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = x11Var.f18667h;
        return new CoreFirebaseOptions(str, str2, str3, str4 != null ? str4 : "", null, x11Var.f18662c, x11Var.f18665f, null, x11Var.f18663d, null, null, null, null, null, 16016, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeApp$lambda$0(Context context, CoreFirebaseOptions coreFirebaseOptions, String str, TaskCompletionSource taskCompletionSource, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin) {
        try {
            if (context == null) {
                throw new IllegalStateException("FlutterFirebaseCorePlugin is not attached to an engine");
            }
            String apiKey = coreFirebaseOptions.getApiKey();
            lh0.m7226i(apiKey, "ApiKey must be set.");
            String appId = coreFirebaseOptions.getAppId();
            lh0.m7226i(appId, "ApplicationId must be set.");
            String databaseURL = coreFirebaseOptions.getDatabaseURL();
            String messagingSenderId = coreFirebaseOptions.getMessagingSenderId();
            String projectId = coreFirebaseOptions.getProjectId();
            x11 x11Var = new x11(appId, apiKey, databaseURL, coreFirebaseOptions.getTrackingId(), messagingSenderId, coreFirebaseOptions.getStorageBucket(), null, projectId);
            try {
                Looper.prepare();
            } catch (Exception unused) {
            }
            String authDomain = coreFirebaseOptions.getAuthDomain();
            if (authDomain != null) {
                Map<String, String> map = FlutterFirebasePlugin.customAuthDomain;
                map.getClass();
                map.put(str, authDomain);
            }
            taskCompletionSource.setResult(Tasks.await(flutterFirebaseCorePlugin.firebaseAppToPigeon(C0618a.m2198i(x11Var, context, str))));
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeCore$lambda$0(Context context, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin, TaskCompletionSource taskCompletionSource) {
        try {
            if (context == null) {
                throw new IllegalStateException("FlutterFirebaseCorePlugin is not attached to an engine");
            }
            if (flutterFirebaseCorePlugin.coreInitialized) {
                Tasks.await(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
            } else {
                flutterFirebaseCorePlugin.coreInitialized = true;
            }
            List<C0618a> apps = C0618a.getApps(context);
            apps.getClass();
            ArrayList arrayList = new ArrayList(apps.size());
            for (C0618a c0618a : apps) {
                c0618a.getClass();
                arrayList.add(Tasks.await(flutterFirebaseCorePlugin.firebaseAppToPigeon(c0618a)));
            }
            taskCompletionSource.setResult(arrayList);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final <T> void listenToResponse(TaskCompletionSource<T> taskCompletionSource, n91 n91Var) {
        taskCompletionSource.getTask().addOnCompleteListener(new d41(11, n91Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenToResponse$lambda$0(n91 n91Var, Task task) {
        task.getClass();
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(task.getResult())));
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            exception = new Exception("Unknown error");
        }
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(exception))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void optionsFromResource$lambda$0(Context context, TaskCompletionSource taskCompletionSource, FlutterFirebaseCorePlugin flutterFirebaseCorePlugin) {
        try {
            if (context == null) {
                throw new IllegalStateException("FlutterFirebaseCorePlugin is not attached to an engine");
            }
            x11 x11VarM11153a = x11.m11153a(context);
            if (x11VarM11153a == null) {
                taskCompletionSource.setException(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
            } else {
                taskCompletionSource.setResult(flutterFirebaseCorePlugin.firebaseOptionsToPigeon(x11VarM11153a));
            }
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAutomaticDataCollectionEnabled$lambda$0(String str, boolean z, TaskCompletionSource taskCompletionSource) {
        try {
            C0618a.m2197f(str).m2207m(z);
            taskCompletionSource.setResult(Unit.INSTANCE);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAutomaticResourceManagementEnabled$lambda$0(String str, boolean z, TaskCompletionSource taskCompletionSource) {
        try {
            C0618a c0618aM2197f = C0618a.m2197f(str);
            c0618aM2197f.m2200a();
            if (c0618aM2197f.f2645e.compareAndSet(!z, z)) {
                boolean z2 = ComponentCallbacks2C3052ym.f19833e.f19834a.get();
                if (z && z2) {
                    c0618aM2197f.m2206l(true);
                } else if (!z && z2) {
                    c0618aM2197f.m2206l(false);
                }
            }
            taskCompletionSource.setResult(Unit.INSTANCE);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseAppHostApi
    public void delete(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new tu0(9, str, taskCompletionSource));
        listenToResponse(taskCompletionSource, n91Var);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseCoreHostApi
    public void initializeApp(String str, CoreFirebaseOptions coreFirebaseOptions, n91 n91Var) {
        str.getClass();
        coreFirebaseOptions.getClass();
        n91Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new xt0(this.applicationContext, coreFirebaseOptions, str, taskCompletionSource, this, 2));
        listenToResponse(taskCompletionSource, n91Var);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseCoreHostApi
    public void initializeCore(n91 n91Var) {
        n91Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new i41(this.applicationContext, this, taskCompletionSource));
        listenToResponse(taskCompletionSource, n91Var);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        FirebaseCoreHostApi.Companion companion = FirebaseCoreHostApi.Companion;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger.getClass();
        FirebaseCoreHostApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        FirebaseAppHostApi.Companion companion2 = FirebaseAppHostApi.Companion;
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger2.getClass();
        FirebaseAppHostApi.Companion.setUp$default(companion2, binaryMessenger2, this, null, 4, null);
        this.applicationContext = flutterPluginBinding.getApplicationContext();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        this.applicationContext = null;
        FirebaseCoreHostApi.Companion companion = FirebaseCoreHostApi.Companion;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger.getClass();
        FirebaseCoreHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        FirebaseAppHostApi.Companion companion2 = FirebaseAppHostApi.Companion;
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger2.getClass();
        FirebaseAppHostApi.Companion.setUp$default(companion2, binaryMessenger2, null, null, 4, null);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseCoreHostApi
    public void optionsFromResource(n91 n91Var) {
        n91Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new i41(this.applicationContext, taskCompletionSource, this));
        listenToResponse(taskCompletionSource, n91Var);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseAppHostApi
    public void setAutomaticDataCollectionEnabled(String str, boolean z, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new h41(str, z, taskCompletionSource, 1));
        listenToResponse(taskCompletionSource, n91Var);
    }

    @Override // io.flutter.plugins.firebase.core.FirebaseAppHostApi
    public void setAutomaticResourceManagementEnabled(String str, boolean z, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new h41(str, z, taskCompletionSource, 0));
        listenToResponse(taskCompletionSource, n91Var);
    }
}
