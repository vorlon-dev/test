package io.flutter.plugins.firebase.analytics;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.Unit;
import p000.C0522cg;
import p000.RunnableC0473bd;
import p000.RunnableC1395eo;
import p000.a41;
import p000.ao5;
import p000.b41;
import p000.ck5;
import p000.do5;
import p000.fo5;
import p000.io5;
import p000.n32;
import p000.n91;
import p000.nz1;
import p000.qp5;
import p000.rb0;
import p000.un5;
import p000.wn5;
import p000.wz0;
import p000.x31;
import p000.xz0;
import p000.y31;
import p000.z31;
import p000.zn5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseAnalyticsPlugin implements FlutterFirebasePlugin, FlutterPlugin, FirebaseAnalyticsHostApi {
    private FirebaseAnalytics analytics;
    private MethodChannel channel;
    private BinaryMessenger messenger;

    private final Bundle createBundleFromMap(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                bundle.putString(key, (String) value);
            } else if (value instanceof Integer) {
                bundle.putLong(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                bundle.putLong(key, ((Number) value).longValue());
            } else if (value instanceof Double) {
                bundle.putDouble(key, ((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                bundle.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value == null) {
                bundle.putString(key, null);
            } else if (value instanceof Iterable) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) value) {
                    if (obj instanceof Map) {
                        Bundle bundleCreateBundleFromMap = createBundleFromMap((Map) obj);
                        if (bundleCreateBundleFromMap != null) {
                            arrayList.add(bundleCreateBundleFromMap);
                        }
                    } else if (obj != null) {
                        C0522cg.m1952l(n32.m7634j("Unsupported value type: ", obj.getClass().getCanonicalName(), " in list at key ", key));
                        return null;
                    }
                }
                bundle.putParcelableArray(key, (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            } else {
                if (!(value instanceof Map)) {
                    C0522cg.m1952l(n32.m7632h("Unsupported value type: ", value.getClass().getCanonicalName()));
                    return null;
                }
                bundle.putParcelable(key, createBundleFromMap((Map) value));
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$0(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAppInstanceId$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleTypedTaskResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$0(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(new HashMap());
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSessionId$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleTypedTaskResult(task, n91Var);
    }

    private final Task<String> handleGetAppInstanceId() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a41(taskCompletionSource, this, 0));
        Task<String> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetAppInstanceId$lambda$0(TaskCompletionSource taskCompletionSource, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        Task taskForException;
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            try {
                taskForException = Tasks.call(firebaseAnalytics.m2209b(), new ck5(firebaseAnalytics, 0));
            } catch (RuntimeException e) {
                qp5 qp5Var = firebaseAnalytics.f2652a;
                qp5Var.getClass();
                qp5Var.m9313a(new io5(qp5Var, "Failed to schedule task for getAppInstanceId", (Object) null));
                taskForException = Tasks.forException(e);
            }
            taskCompletionSource.setResult(Tasks.await(taskForException));
        } catch (Exception e2) {
            taskCompletionSource.setException(e2);
        }
    }

    private final Task<Long> handleGetSessionId() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a41(taskCompletionSource, this, 2));
        Task<Long> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleGetSessionId$lambda$0(TaskCompletionSource taskCompletionSource, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin) {
        Task taskForException;
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            try {
                taskForException = Tasks.call(firebaseAnalytics.m2209b(), new ck5(firebaseAnalytics, 1));
            } catch (RuntimeException e) {
                qp5 qp5Var = firebaseAnalytics.f2652a;
                qp5Var.getClass();
                qp5Var.m9313a(new io5(qp5Var, "Failed to schedule task for getSessionId", (Object) null));
                taskForException = Tasks.forException(e);
            }
            taskCompletionSource.setResult(Tasks.await(taskForException));
        } catch (Exception e2) {
            taskCompletionSource.setException(e2);
        }
    }

    private final Task<Void> handleLogEvent(Map<String, ? extends Object> map) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new y31(map, this, taskCompletionSource, 0));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLogEvent$lambda$0(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, TaskCompletionSource taskCompletionSource) {
        try {
            Object obj = map.get(Constants.EVENT_NAME);
            Objects.requireNonNull(obj);
            String str = (String) obj;
            Bundle bundleCreateBundleFromMap = flutterFirebaseAnalyticsPlugin.createBundleFromMap((Map) map.get(Constants.PARAMETERS));
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            qp5 qp5Var = firebaseAnalytics.f2652a;
            qp5Var.getClass();
            qp5Var.m9313a(new un5(qp5Var, (String) null, str, bundleCreateBundleFromMap, false));
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final Task<Void> handleResetAnalyticsData() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a41(taskCompletionSource, this));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleResetAnalyticsData$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, TaskCompletionSource taskCompletionSource) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            qp5 qp5Var = firebaseAnalytics.f2652a;
            qp5Var.getClass();
            qp5Var.m9313a(new do5(qp5Var));
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final Task<Void> handleSetAnalyticsCollectionEnabled(boolean z) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b41(this, z, taskCompletionSource));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetAnalyticsCollectionEnabled$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, boolean z, TaskCompletionSource taskCompletionSource) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            qp5 qp5Var = firebaseAnalytics.f2652a;
            Boolean boolValueOf = Boolean.valueOf(z);
            qp5Var.getClass();
            qp5Var.m9313a(new ao5(qp5Var, boolValueOf));
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final Task<Void> handleSetConsent(Map<String, Boolean> map) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new y31(map, this, taskCompletionSource, 2));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetConsent$lambda$0(Map map, FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, TaskCompletionSource taskCompletionSource) {
        try {
            Boolean bool = (Boolean) map.get(Constants.AD_STORAGE_CONSENT_GRANTED);
            Boolean bool2 = (Boolean) map.get(Constants.ANALYTICS_STORAGE_CONSENT_GRANTED);
            Boolean bool3 = (Boolean) map.get(Constants.AD_PERSONALIZATION_SIGNALS_CONSENT_GRANTED);
            Boolean bool4 = (Boolean) map.get(Constants.AD_USER_DATA_CONSENT_GRANTED);
            HashMap map2 = new HashMap();
            wz0 wz0Var = wz0.f18615b;
            wz0 wz0Var2 = wz0.f18614a;
            if (bool != null) {
                map2.put(xz0.f19284a, bool.booleanValue() ? wz0Var2 : wz0Var);
            }
            if (bool2 != null) {
                map2.put(xz0.f19285b, bool2.booleanValue() ? wz0Var2 : wz0Var);
            }
            if (bool3 != null) {
                map2.put(xz0.f19287d, bool3.booleanValue() ? wz0Var2 : wz0Var);
            }
            if (bool4 != null) {
                xz0 xz0Var = xz0.f19286c;
                if (bool4.booleanValue()) {
                    wz0Var = wz0Var2;
                }
                map2.put(xz0Var, wz0Var);
            }
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            firebaseAnalytics.m2208a(map2);
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final Task<Void> handleSetDefaultEventParameters(Map<String, ? extends Object> map) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new y31(this, map, taskCompletionSource));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetDefaultEventParameters$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, Map map, TaskCompletionSource taskCompletionSource) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            Bundle bundleCreateBundleFromMap = flutterFirebaseAnalyticsPlugin.createBundleFromMap(map);
            if (bundleCreateBundleFromMap != null) {
                bundleCreateBundleFromMap = new Bundle(bundleCreateBundleFromMap);
            }
            qp5 qp5Var = firebaseAnalytics.f2652a;
            qp5Var.getClass();
            qp5Var.m9313a(new wn5(qp5Var, bundleCreateBundleFromMap, 2));
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final Task<Void> handleSetSessionTimeoutDuration(long j) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new rb0(this, j, taskCompletionSource, 1));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetSessionTimeoutDuration$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, long j, TaskCompletionSource taskCompletionSource) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            qp5 qp5Var = firebaseAnalytics.f2652a;
            qp5Var.getClass();
            qp5Var.m9313a(new fo5(qp5Var, j));
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final Task<Void> handleSetUserId(String str) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0473bd(this, str, taskCompletionSource, 18));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetUserId$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, String str, TaskCompletionSource taskCompletionSource) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            qp5 qp5Var = firebaseAnalytics.f2652a;
            qp5Var.getClass();
            qp5Var.m9313a(new zn5(qp5Var, str, 0));
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final Task<Void> handleSetUserProperty(String str, String str2) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1395eo(this, str, str2, taskCompletionSource, 4));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleSetUserProperty$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, String str, String str2, TaskCompletionSource taskCompletionSource) {
        try {
            FirebaseAnalytics firebaseAnalytics = flutterFirebaseAnalyticsPlugin.analytics;
            if (firebaseAnalytics == null) {
                nz1.m7896L("analytics");
                throw null;
            }
            qp5 qp5Var = firebaseAnalytics.f2652a;
            qp5Var.getClass();
            qp5Var.m9313a(new un5(qp5Var, (String) null, str, (Object) str2, false));
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final <T> void handleTypedTaskResult(Task<T> task, n91 n91Var) {
        String message;
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(task.getResult())));
            return;
        }
        Exception exception = task.getException();
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "An unknown error occurred";
        }
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(new FlutterError("firebase_analytics", message, null)))));
    }

    private final void handleVoidTaskResult(Task<Void> task, n91 n91Var) {
        String message;
        if (task.isSuccessful()) {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
            return;
        }
        Exception exception = task.getException();
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "An unknown error occurred";
        }
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(new FlutterError("firebase_analytics", message, null)))));
    }

    private final void initInstance(BinaryMessenger binaryMessenger, Context context) {
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        firebaseAnalytics.getClass();
        this.analytics = firebaseAnalytics;
        this.channel = new MethodChannel(binaryMessenger, "plugins.flutter.io/firebase_analytics");
        FirebaseAnalyticsHostApi.Companion.setUp$default(FirebaseAnalyticsHostApi.Companion, binaryMessenger, this, null, 4, null);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_analytics", this);
        this.messenger = binaryMessenger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logEvent$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resetAnalyticsData$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnalyticsCollectionEnabled$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setConsent$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDefaultEventParameters$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSessionTimeoutDuration$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserId$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, n91Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserProperty$lambda$0(FlutterFirebaseAnalyticsPlugin flutterFirebaseAnalyticsPlugin, n91 n91Var, Task task) {
        task.getClass();
        flutterFirebaseAnalyticsPlugin.handleVoidTaskResult(task, n91Var);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Void> didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new z31(1, taskCompletionSource));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void getAppInstanceId(n91 n91Var) {
        n91Var.getClass();
        handleGetAppInstanceId().addOnCompleteListener(new x31(this, n91Var, 8));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Map<String, Object>> getPluginConstantsForFirebaseApp(C0618a c0618a) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new z31(0, taskCompletionSource));
        Task<Map<String, Object>> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void getSessionId(n91 n91Var) {
        n91Var.getClass();
        handleGetSessionId().addOnCompleteListener(new x31(this, n91Var, 0));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void initiateOnDeviceConversionMeasurement(Map<String, String> map, n91 n91Var) {
        map.getClass();
        n91Var.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(new FlutterError("unimplemented", "initiateOnDeviceConversionMeasurement is only available on iOS.", null)))));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void logEvent(Map<String, ? extends Object> map, n91 n91Var) {
        map.getClass();
        n91Var.getClass();
        handleLogEvent(map).addOnCompleteListener(new x31(this, n91Var, 3));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void logTransaction(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(new FlutterError("unimplemented", "logTransaction is only available on iOS.", null)))));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger.getClass();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        applicationContext.getClass();
        initInstance(binaryMessenger, applicationContext);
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
        FirebaseAnalyticsHostApi.Companion companion = FirebaseAnalyticsHostApi.Companion;
        binaryMessenger.getClass();
        FirebaseAnalyticsHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.channel = null;
        this.messenger = null;
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void resetAnalyticsData(n91 n91Var) {
        n91Var.getClass();
        handleResetAnalyticsData().addOnCompleteListener(new x31(this, n91Var, 2));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setAnalyticsCollectionEnabled(boolean z, n91 n91Var) {
        n91Var.getClass();
        handleSetAnalyticsCollectionEnabled(z).addOnCompleteListener(new x31(this, n91Var, 5));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setConsent(Map<String, Boolean> map, n91 n91Var) {
        map.getClass();
        n91Var.getClass();
        handleSetConsent(map).addOnCompleteListener(new x31(this, n91Var, 9));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setDefaultEventParameters(Map<String, ? extends Object> map, n91 n91Var) {
        n91Var.getClass();
        handleSetDefaultEventParameters(map).addOnCompleteListener(new x31(this, n91Var, 1));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setSessionTimeoutDuration(long j, n91 n91Var) {
        n91Var.getClass();
        handleSetSessionTimeoutDuration(j).addOnCompleteListener(new x31(this, n91Var, 7));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setUserId(String str, n91 n91Var) {
        n91Var.getClass();
        handleSetUserId(str).addOnCompleteListener(new x31(this, n91Var, 6));
    }

    @Override // io.flutter.plugins.firebase.analytics.FirebaseAnalyticsHostApi
    public void setUserProperty(String str, String str2, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        handleSetUserProperty(str, str2).addOnCompleteListener(new x31(this, n91Var, 4));
    }
}
