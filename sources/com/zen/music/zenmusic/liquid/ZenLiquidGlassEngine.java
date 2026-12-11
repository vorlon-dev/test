package com.zen.music.zenmusic.liquid;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.Build;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p000.a34;
import p000.c93;
import p000.h10;
import p000.jh2;
import p000.l91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ZenLiquidGlassEngine {
    public static final String CHANNEL = "zenmusic/liquid_glass";
    public static final String VIEW_TYPE = "zen_liquid_glass";
    private static MethodChannel channel;
    private static volatile boolean enabled;
    private static volatile int revision;
    public static final ZenLiquidGlassEngine INSTANCE = new ZenLiquidGlassEngine();
    private static volatile boolean dark = true;
    private static volatile int accentArgb = -8614664;
    private static volatile String tier = "mid";
    private static final List<l91> listeners = new ArrayList();

    private ZenLiquidGlassEngine() {
    }

    private final void bump() {
        List<l91> list = listeners;
        synchronized (list) {
            try {
                revision++;
                Iterator it = h10.m4386b1(list).iterator();
                while (it.hasNext()) {
                    ((l91) it.next()).invoke();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void register$lambda$0$0(MethodCall methodCall, MethodChannel.Result result) {
        methodCall.getClass();
        result.getClass();
        String str = methodCall.method;
        if (!nz1.m7903b(str, "setTheme")) {
            if (nz1.m7903b(str, "getProfile")) {
                result.success(jh2.m6506L(new c93("tier", tier), new c93("api", Integer.valueOf(Build.VERSION.SDK_INT))));
                return;
            } else {
                result.notImplemented();
                return;
            }
        }
        Boolean bool = (Boolean) methodCall.argument("enabled");
        enabled = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) methodCall.argument("dark");
        dark = bool2 != null ? bool2.booleanValue() : true;
        Object obj = methodCall.arguments;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("accent") : null;
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        if (number != null && number.intValue() != 0) {
            accentArgb = number.intValue();
        }
        INSTANCE.bump();
        result.success(null);
    }

    public final void addListener(l91 l91Var) {
        l91Var.getClass();
        List<l91> list = listeners;
        synchronized (list) {
            list.add(l91Var);
        }
    }

    public final void computeTier(Activity activity) {
        String str;
        int i;
        activity.getClass();
        Object systemService = activity.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        boolean z = false;
        if (activityManager != null && activityManager.isLowRamDevice()) {
            z = true;
        }
        int memoryClass = activityManager != null ? activityManager.getMemoryClass() : 96;
        if (z || (i = Build.VERSION.SDK_INT) < 28 || memoryClass <= 128) {
            str = "low";
        } else {
            str = (i < 33 || memoryClass < 256) ? "mid" : "high";
        }
        tier = str;
    }

    public final int getAccentArgb() {
        return accentArgb;
    }

    public final boolean getDark() {
        return dark;
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public final int getRevision() {
        return revision;
    }

    public final String getTier() {
        return tier;
    }

    public final void register(FlutterEngine flutterEngine, Activity activity) {
        flutterEngine.getClass();
        activity.getClass();
        computeTier(activity);
        MethodChannel methodChannel = new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL);
        methodChannel.setMethodCallHandler(new a34(24));
        channel = methodChannel;
    }

    public final void removeListener(l91 l91Var) {
        l91Var.getClass();
        List<l91> list = listeners;
        synchronized (list) {
            list.remove(l91Var);
        }
    }
}
