package io.flutter.plugins.sharedpreferences;

import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p000.bb4;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class MessagesAsyncPigeonEngineKeys {
    public static final long NO_KEY = Long.MIN_VALUE;
    public static final MessagesAsyncPigeonEngineKeys INSTANCE = new MessagesAsyncPigeonEngineKeys();
    private static final w52 getEngineIdMethod$delegate = new bb4(new C1784a(0));
    private static final WeakHashMap<Object, Long> messengerKeys = new WeakHashMap<>();
    private static final WeakHashMap<FlutterPlugin.FlutterPluginBinding, Long> bindingKeys = new WeakHashMap<>();
    private static long nextSyntheticKey = -1;

    private MessagesAsyncPigeonEngineKeys() {
    }

    private final long computeKey(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Method getEngineIdMethod = getGetEngineIdMethod();
        if (getEngineIdMethod != null) {
            try {
                Object objInvoke = getEngineIdMethod.invoke(flutterPluginBinding, null);
                objInvoke.getClass();
                long jLongValue = ((Long) objInvoke).longValue();
                if (jLongValue != 0) {
                    return jLongValue;
                }
            } catch (Exception unused) {
            }
        }
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        binaryMessenger.getClass();
        return keyOfMessenger(binaryMessenger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method getEngineIdMethod_delegate$lambda$0() {
        try {
            return FlutterPlugin.FlutterPluginBinding.class.getMethod("getEngineId", null);
        } catch (Exception unused) {
            return null;
        }
    }

    private final Method getGetEngineIdMethod() {
        return (Method) getEngineIdMethod$delegate.getValue();
    }

    private final synchronized long keyOfMessenger(Object obj) {
        Long lValueOf;
        try {
            WeakHashMap<Object, Long> weakHashMap = messengerKeys;
            lValueOf = weakHashMap.get(obj);
            if (lValueOf == null) {
                long j = nextSyntheticKey;
                nextSyntheticKey = (-1) + j;
                lValueOf = Long.valueOf(j);
                weakHashMap.put(obj, lValueOf);
            }
        } catch (Throwable th) {
            throw th;
        }
        return lValueOf.longValue();
    }

    public final synchronized long keyOf(FlutterEngine flutterEngine) {
        flutterEngine.getClass();
        long engineId = flutterEngine.getEngineId();
        if (engineId != 0) {
            messengerKeys.put(flutterEngine.getDartExecutor(), Long.valueOf(engineId));
            return engineId;
        }
        DartExecutor dartExecutor = flutterEngine.getDartExecutor();
        dartExecutor.getClass();
        return keyOfMessenger(dartExecutor);
    }

    public final synchronized long keyOf(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Long lValueOf;
        try {
            flutterPluginBinding.getClass();
            WeakHashMap<FlutterPlugin.FlutterPluginBinding, Long> weakHashMap = bindingKeys;
            lValueOf = weakHashMap.get(flutterPluginBinding);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(INSTANCE.computeKey(flutterPluginBinding));
                weakHashMap.put(flutterPluginBinding, lValueOf);
            }
        } catch (Throwable th) {
            throw th;
        }
        return lValueOf.longValue();
    }
}
