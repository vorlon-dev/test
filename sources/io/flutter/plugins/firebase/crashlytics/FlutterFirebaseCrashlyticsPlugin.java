package io.flutter.plugins.firebase.crashlytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.crashlytics.generated.CrashlyticsStackFrame;
import io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi;
import io.flutter.plugins.firebase.crashlytics.generated.RecordErrorRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import p000.RunnableC0473bd;
import p000.RunnableC1395eo;
import p000.RunnableC2554n7;
import p000.RunnableC2780s6;
import p000.b41;
import p000.j41;
import p000.k41;
import p000.l41;
import p000.m41;
import p000.mb0;
import p000.n91;
import p000.nz1;
import p000.ob0;
import p000.pb0;
import p000.qb0;
import p000.si0;
import p000.tb0;
import p000.tu0;
import p000.w01;
import p000.z31;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FlutterFirebaseCrashlyticsPlugin implements FlutterFirebasePlugin, FlutterPlugin, FirebaseCrashlyticsHostApi, EventChannel.StreamHandler {
    private static final String CHANNEL_NAME = "plugins.flutter.io/firebase_crashlytics";
    public static final Companion Companion = new Companion(null);
    private static final String FIREBASE_CRASHLYTICS_COLLECTION_ENABLED = "firebase_crashlytics_collection_enabled";
    public static final String TAG = "FLTFirebaseCrashlytics";
    private static final String TEST_EVENT_CHANNEL_NAME = "plugins.flutter.io/firebase_crashlytics_test_stream";
    private Context applicationContext;
    private BinaryMessenger binaryMessenger;
    private String elfBuildId;
    private EventChannel testEventChannel;
    private EventChannel.EventSink testEventSink;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkForUnsentReports$lambda$0(n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        Task task;
        try {
            mb0 mb0Var = w01.m10790a().f18002a.f16007h;
            if (mb0Var.f10457s.compareAndSet(false, true)) {
                task = mb0Var.f10454p.getTask();
            } else {
                Log.w("FirebaseCrashlytics", "checkForUnsentReports should only be called once per execution.", null);
                task = Tasks.forResult(Boolean.FALSE);
            }
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl((Boolean) Tasks.await(task))));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void crash$lambda$0() {
        throw new FirebaseCrashlyticsTestCrash();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteUnsentReports$lambda$0(n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            mb0 mb0Var = w01.m10790a().f18002a.f16007h;
            mb0Var.f10455q.trySetResult(Boolean.FALSE);
            mb0Var.f10456r.getTask();
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didCrashOnPreviousExecution$lambda$0(n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Boolean.valueOf(w01.m10790a().f18002a.f16006g))));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didReinitializeFirebaseCore$lambda$0(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final StackTraceElement generateStackTraceElement(CrashlyticsStackFrame crashlyticsStackFrame) {
        try {
            String className = crashlyticsStackFrame.getClassName();
            if (className == null) {
                className = "";
            }
            return new StackTraceElement(className, crashlyticsStackFrame.getMethod(), crashlyticsStackFrame.getFile(), Integer.parseInt(crashlyticsStackFrame.getLine()));
        } catch (Exception unused) {
            Log.e(TAG, "Unable to generate stack trace element from Dart error.");
            return null;
        }
    }

    private final SharedPreferences getCrashlyticsSharedPrefs(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPluginConstantsForFirebaseApp$lambda$0(C0618a c0618a, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, TaskCompletionSource taskCompletionSource) {
        try {
            HashMap map = new HashMap();
            if (nz1.m7903b(c0618a.getName(), "[DEFAULT]")) {
                map.put(Constants.IS_CRASHLYTICS_COLLECTION_ENABLED, Boolean.valueOf(flutterFirebaseCrashlyticsPlugin.isCrashlyticsCollectionEnabled(C0618a.m2196e())));
            }
            taskCompletionSource.setResult(map);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private final <T> void handleFailure(n91 n91Var, Exception exc) {
        String message;
        if (exc == null || (message = exc.getMessage()) == null) {
            message = "An unknown error occurred";
        }
        n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(new Result.Failure(new io.flutter.plugins.firebase.crashlytics.generated.FlutterError("firebase_crashlytics", message, null)))));
    }

    private final void initInstance(BinaryMessenger binaryMessenger) {
        FlutterFirebasePluginRegistry.registerPlugin(CHANNEL_NAME, this);
        this.binaryMessenger = binaryMessenger;
        FirebaseCrashlyticsHostApi.Companion.setUp$default(FirebaseCrashlyticsHostApi.Companion, binaryMessenger, this, null, 4, null);
        EventChannel eventChannel = new EventChannel(binaryMessenger, TEST_EVENT_CHANNEL_NAME);
        eventChannel.setStreamHandler(this);
        this.testEventChannel = eventChannel;
    }

    private final boolean isCrashlyticsCollectionEnabled(C0618a c0618a) {
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        context.getClass();
        SharedPreferences crashlyticsSharedPrefs = getCrashlyticsSharedPrefs(context);
        if (crashlyticsSharedPrefs.contains(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED)) {
            return crashlyticsSharedPrefs.getBoolean(FIREBASE_CRASHLYTICS_COLLECTION_ENABLED, true);
        }
        Companion companion = Companion;
        c0618a.m2200a();
        context.getClass();
        boolean crashlyticsDataCollectionEnabledFromManifest = companion.readCrashlyticsDataCollectionEnabledFromManifest(context);
        w01.m10790a().m10791b(crashlyticsDataCollectionEnabledFromManifest);
        return crashlyticsDataCollectionEnabledFromManifest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log$lambda$0(String str, n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            tb0 tb0Var = w01.m10790a().f18002a;
            tb0Var.f16015p.f5782a.m3048e(new qb0(tb0Var, System.currentTimeMillis() - tb0Var.f16003d, str));
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recordError$lambda$0(RecordErrorRequest recordErrorRequest, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin, n91 n91Var, Handler handler) {
        FlutterError flutterError;
        try {
            tb0 tb0Var = w01.m10790a().f18002a;
            String exception = recordErrorRequest.getException();
            String reason = recordErrorRequest.getReason();
            String information = recordErrorRequest.getInformation();
            boolean fatal = recordErrorRequest.getFatal();
            String buildId = recordErrorRequest.getBuildId();
            List<String> loadingUnits = recordErrorRequest.getLoadingUnits();
            String str = flutterFirebaseCrashlyticsPlugin.elfBuildId;
            if (str != null) {
                buildId = str;
            }
            if (buildId.length() > 0) {
                k41.Companion.getClass();
                tb0 tb0Var2 = w01.m10790a().f18002a;
                tb0Var2.f16015p.f5782a.m3047d(new pb0(tb0Var2, "com.crashlytics.flutter.build-id.0", buildId, 1));
            }
            k41.Companion.getClass();
            j41.m6246b(loadingUnits);
            int i = 0;
            if (reason != null) {
                String strConcat = "thrown ".concat(reason);
                EventChannel.EventSink eventSink = flutterFirebaseCrashlyticsPlugin.testEventSink;
                if (eventSink != null) {
                    handler.post(new tu0(10, eventSink, strConcat));
                }
                tb0Var.f16015p.f5782a.m3047d(new pb0(tb0Var, Constants.FLUTTER_ERROR_REASON, strConcat, i));
                flutterError = new FlutterError(exception + ". Error thrown " + reason + ".");
            } else {
                flutterError = new FlutterError(exception);
            }
            tb0Var.f16015p.f5782a.m3047d(new pb0(tb0Var, Constants.FLUTTER_ERROR_EXCEPTION, exception, i));
            List<CrashlyticsStackFrame> stackTraceElements = recordErrorRequest.getStackTraceElements();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = stackTraceElements.iterator();
            while (it.hasNext()) {
                StackTraceElement stackTraceElementGenerateStackTraceElement = flutterFirebaseCrashlyticsPlugin.generateStackTraceElement((CrashlyticsStackFrame) it.next());
                if (stackTraceElementGenerateStackTraceElement != null) {
                    arrayList.add(stackTraceElementGenerateStackTraceElement);
                }
            }
            flutterError.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
            if (information.length() > 0) {
                tb0Var.f16015p.f5782a.m3048e(new qb0(tb0Var, System.currentTimeMillis() - tb0Var.f16003d, information));
            }
            if (fatal) {
                k41.Companion.getClass();
                j41.m6245a(flutterError);
            } else {
                Map map = Collections.EMPTY_MAP;
                tb0Var.f16015p.f5782a.m3047d(new ob0(tb0Var, flutterError, i));
            }
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendUnsentReports$lambda$0(n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            mb0 mb0Var = w01.m10790a().f18002a.f16007h;
            mb0Var.f10455q.trySetResult(Boolean.TRUE);
            mb0Var.f10456r.getTask();
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCrashlyticsCollectionEnabled$lambda$0(boolean z, n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            w01.m10790a().m10791b(z);
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Boolean.valueOf(flutterFirebaseCrashlyticsPlugin.isCrashlyticsCollectionEnabled(C0618a.m2196e())))));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomKey$lambda$0(String str, String str2, n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            tb0 tb0Var = w01.m10790a().f18002a;
            tb0Var.f16015p.f5782a.m3047d(new pb0(tb0Var, str, str2, 0));
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserIdentifier$lambda$0(String str, n91 n91Var, FlutterFirebaseCrashlyticsPlugin flutterFirebaseCrashlyticsPlugin) {
        try {
            tb0 tb0Var = w01.m10790a().f18002a;
            tb0Var.f16015p.f5782a.m3047d(new RunnableC2780s6(18, tb0Var, str));
            n91Var.invoke(Result.m12272boximpl(Result.m12273constructorimpl(Unit.INSTANCE)));
        } catch (Exception e) {
            flutterFirebaseCrashlyticsPlugin.handleFailure(n91Var, e);
        }
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void checkForUnsentReports(n91 n91Var) {
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new m41(n91Var, this, 1));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void crash(n91 n91Var) {
        n91Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        new Handler(looperMyLooper).postDelayed(new RunnableC2554n7(2), 50L);
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void deleteUnsentReports(n91 n91Var) {
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new m41(n91Var, this, 3));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void didCrashOnPreviousExecution(n91 n91Var) {
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new m41(n91Var, this, 2));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Void> didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new z31(2, taskCompletionSource));
        Task<Void> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Map<String, Object>> getPluginConstantsForFirebaseApp(C0618a c0618a) {
        c0618a.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0473bd(c0618a, this, taskCompletionSource, 20));
        Task<Map<String, Object>> task = taskCompletionSource.getTask();
        task.getClass();
        return task;
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void log(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new l41(str, n91Var, this, 1));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        applicationContext.getClass();
        this.applicationContext = applicationContext;
        this.elfBuildId = ElfBuildIdReader.Companion.readBuildId(applicationContext);
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger.getClass();
        initInstance(binaryMessenger);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.testEventSink = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        FirebaseCrashlyticsHostApi.Companion companion = FirebaseCrashlyticsHostApi.Companion;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger.getClass();
        FirebaseCrashlyticsHostApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.binaryMessenger = null;
        EventChannel eventChannel = this.testEventChannel;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
        }
        this.testEventChannel = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        eventSink.getClass();
        this.testEventSink = eventSink;
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void recordError(RecordErrorRequest recordErrorRequest, n91 n91Var) {
        recordErrorRequest.getClass();
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1395eo(recordErrorRequest, this, n91Var, new Handler(Looper.getMainLooper()), 6));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void sendUnsentReports(n91 n91Var) {
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new m41(n91Var, this, 0));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void setCrashlyticsCollectionEnabled(boolean z, n91 n91Var) {
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new b41(z, n91Var, this));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void setCustomKey(String str, String str2, n91 n91Var) {
        str.getClass();
        str2.getClass();
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1395eo(str, str2, n91Var, this, 5));
    }

    @Override // io.flutter.plugins.firebase.crashlytics.generated.FirebaseCrashlyticsHostApi
    public void setUserIdentifier(String str, n91 n91Var) {
        str.getClass();
        n91Var.getClass();
        FlutterFirebasePlugin.cachedThreadPool.execute(new l41(str, n91Var, this, 0));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean readCrashlyticsDataCollectionEnabledFromManifest(Context context) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                applicationInfo.getClass();
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(FlutterFirebaseCrashlyticsPlugin.FIREBASE_CRASHLYTICS_COLLECTION_ENABLED)) {
                    return true;
                }
                return bundle.getBoolean(FlutterFirebaseCrashlyticsPlugin.FIREBASE_CRASHLYTICS_COLLECTION_ENABLED);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e);
                return true;
            }
        }

        private Companion() {
        }
    }
}
