package p000;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class g54 implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: A */
    public static fh0 f5633A;

    /* JADX INFO: renamed from: w */
    public static String f5640w;

    /* JADX INFO: renamed from: a */
    public Context f5644a;

    /* JADX INFO: renamed from: b */
    public MethodChannel f5645b;

    /* JADX INFO: renamed from: c */
    public static final HashMap f5635c = new HashMap();

    /* JADX INFO: renamed from: d */
    public static final HashMap f5636d = new HashMap();

    /* JADX INFO: renamed from: e */
    public static final Object f5637e = new Object();

    /* JADX INFO: renamed from: f */
    public static final Object f5638f = new Object();

    /* JADX INFO: renamed from: v */
    public static int f5639v = 0;

    /* JADX INFO: renamed from: x */
    public static int f5641x = 0;

    /* JADX INFO: renamed from: y */
    public static int f5642y = 1;

    /* JADX INFO: renamed from: z */
    public static int f5643z = 0;

    /* JADX INFO: renamed from: B */
    public static int f5634B = 0;

    /* JADX INFO: renamed from: a */
    public static void m4050a(g54 g54Var, zg0 zg0Var) {
        try {
            if (zg0Var.f20497d >= 1) {
                Log.d("Sqflite", zg0Var.m11986j().concat("closing database "));
            }
            zg0Var.m11979b();
        } catch (Exception e) {
            Log.e("Sqflite", "error " + e + " while closing database " + f5643z);
        }
    }

    /* JADX INFO: renamed from: b */
    public static zg0 m4051b(MethodCall methodCall, MethodChannel.Result result) {
        Integer num = (Integer) methodCall.argument(TtmlNode.ATTR_ID);
        int iIntValue = num.intValue();
        zg0 zg0Var = (zg0) f5636d.get(num);
        if (zg0Var != null) {
            return zg0Var;
        }
        result.error("sqlite_error", "database_closed " + iIntValue, null);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static HashMap m4052c(int i, boolean z, boolean z2) {
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, Integer.valueOf(i));
        if (z) {
            map.put("recovered", Boolean.TRUE);
        }
        if (z2) {
            map.put("recoveredInTransaction", Boolean.TRUE);
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    public static void m4053d(zg0 zg0Var, Runnable runnable) {
        synchronized (f5637e) {
            m4054e(zg0Var);
            f5634B++;
            f5633A.m3615b(zg0Var, new ul2(11, runnable, zg0Var));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m4054e(zg0 zg0Var) {
        if (f5633A == null) {
            int i = f5642y;
            int i2 = f5641x;
            fh0 c1474gb = i == 1 ? new C1474gb(i2) : new gh0(i, i2);
            f5633A = c1474gb;
            c1474gb.start();
            if (zg0Var == null || zg0Var.f20497d < 1) {
                return;
            }
            Log.d("Sqflite", zg0Var.m11986j() + "starting worker pool with priority " + f5641x);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m4055f(zg0 zg0Var) {
        if (f5636d.isEmpty() && f5634B == 0 && f5633A != null) {
            if (zg0Var != null && zg0Var.f20497d >= 1) {
                Log.d("Sqflite", zg0Var.m11986j().concat("stopping thread"));
            }
            f5633A.mo3616c();
            f5633A = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        this.f5644a = applicationContext;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.tekartik.sqflite", StandardMethodCodec.INSTANCE, binaryMessenger.makeBackgroundTaskQueue());
        this.f5645b = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f5644a = null;
        this.f5645b.setMethodCallHandler(null);
        this.f5645b = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final int i;
        zg0 zg0Var;
        String str = methodCall.method;
        str.getClass();
        int i2 = 5;
        int i3 = 4;
        int i4 = 2;
        int i5 = 1;
        boolean zExists = false;
        Object[] objArr = 0;
        byte b = -1;
        switch (str.hashCode()) {
            case -1319569547:
                if (str.equals("execute")) {
                    b = 0;
                }
                break;
            case -1253581933:
                if (str.equals("closeDatabase")) {
                    b = 1;
                }
                break;
            case -1249474914:
                if (str.equals("options")) {
                    b = 2;
                }
                break;
            case -1183792455:
                if (str.equals("insert")) {
                    b = 3;
                }
                break;
            case -838846263:
                if (str.equals("update")) {
                    b = 4;
                }
                break;
            case -396289107:
                if (str.equals("androidSetLocale")) {
                    b = 5;
                }
                break;
            case -263511994:
                if (str.equals("deleteDatabase")) {
                    b = 6;
                }
                break;
            case -198450538:
                if (str.equals("debugMode")) {
                    b = 7;
                }
                break;
            case -17190427:
                if (str.equals("openDatabase")) {
                    b = 8;
                }
                break;
            case 93509434:
                if (str.equals("batch")) {
                    b = 9;
                }
                break;
            case 95458899:
                if (str.equals("debug")) {
                    b = 10;
                }
                break;
            case 107944136:
                if (str.equals("query")) {
                    b = 11;
                }
                break;
            case 956410295:
                if (str.equals("databaseExists")) {
                    b = 12;
                }
                break;
            case 1193546321:
                if (str.equals("queryCursorNext")) {
                    b = 13;
                }
                break;
            case 1385449135:
                if (str.equals("getPlatformVersion")) {
                    b = 14;
                }
                break;
            case 1863829223:
                if (str.equals("getDatabasesPath")) {
                    b = 15;
                }
                break;
        }
        zg0 zg0Var2 = null;
        switch (b) {
            case 0:
                zg0 zg0VarM4051b = m4051b(methodCall, result);
                if (zg0VarM4051b == null) {
                    return;
                }
                f5633A.m3615b(zg0VarM4051b, new c54(methodCall, result, zg0VarM4051b, i3));
                return;
            case 1:
                Integer num = (Integer) methodCall.argument(TtmlNode.ATTR_ID);
                int iIntValue = num.intValue();
                zg0 zg0VarM4051b2 = m4051b(methodCall, result);
                if (zg0VarM4051b2 == null) {
                    return;
                }
                if (zg0VarM4051b2.f20497d >= 1) {
                    Log.d("Sqflite", zg0VarM4051b2.m11986j() + "closing " + iIntValue + ServerSentEventKt.SPACE + zg0VarM4051b2.f20495b);
                }
                String str2 = zg0VarM4051b2.f20495b;
                synchronized (f5637e) {
                    try {
                        f5636d.remove(num);
                        if (zg0VarM4051b2.f20494a) {
                            f5635c.remove(str2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                m4053d(zg0VarM4051b2, new e54(this, zg0VarM4051b2, result));
                return;
            case 2:
                Object objArgument = methodCall.argument("androidThreadPriority");
                if (objArgument != null) {
                    f5641x = ((Integer) objArgument).intValue();
                }
                Object objArgument2 = methodCall.argument("androidThreadCount");
                if (objArgument2 != null && !objArgument2.equals(Integer.valueOf(f5642y))) {
                    f5642y = ((Integer) objArgument2).intValue();
                    fh0 fh0Var = f5633A;
                    if (fh0Var != null) {
                        fh0Var.mo3616c();
                        f5633A = null;
                    }
                }
                Integer num2 = (Integer) methodCall.argument("logLevel");
                if (num2 != null) {
                    f5639v = num2.intValue();
                }
                result.success(null);
                return;
            case 3:
                zg0 zg0VarM4051b3 = m4051b(methodCall, result);
                if (zg0VarM4051b3 == null) {
                    return;
                }
                f5633A.m3615b(zg0VarM4051b3, new c54(methodCall, result, zg0VarM4051b3, i5));
                return;
            case 4:
                zg0 zg0VarM4051b4 = m4051b(methodCall, result);
                if (zg0VarM4051b4 == null) {
                    return;
                }
                f5633A.m3615b(zg0VarM4051b4, new c54(methodCall, result, zg0VarM4051b4, i2));
                return;
            case 5:
                zg0 zg0VarM4051b5 = m4051b(methodCall, result);
                if (zg0VarM4051b5 == null) {
                    return;
                }
                f5633A.m3615b(zg0VarM4051b5, new c54(methodCall, zg0VarM4051b5, result));
                return;
            case 6:
                String str3 = (String) methodCall.argument("path");
                synchronized (f5637e) {
                    try {
                        if (vx5.m10768g(f5639v)) {
                            Log.d("Sqflite", "Look for " + str3 + " in " + f5635c.keySet());
                        }
                        HashMap map = f5635c;
                        Integer num3 = (Integer) map.get(str3);
                        if (num3 != null) {
                            HashMap map2 = f5636d;
                            zg0 zg0Var3 = (zg0) map2.get(num3);
                            if (zg0Var3 != null && zg0Var3.f20502i.isOpen()) {
                                if (vx5.m10768g(f5639v)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(zg0Var3.m11986j());
                                    sb.append("found single instance ");
                                    sb.append(zg0Var3.m11989m() ? "(in transaction) " : "");
                                    sb.append(num3);
                                    sb.append(ServerSentEventKt.SPACE);
                                    sb.append(str3);
                                    Log.d("Sqflite", sb.toString());
                                }
                                map2.remove(num3);
                                map.remove(str3);
                                zg0Var2 = zg0Var3;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                f54 f54Var = new f54(this, zg0Var2, str3, result);
                if (f5633A != null) {
                    m4053d(zg0Var2, f54Var);
                    return;
                } else {
                    f54Var.run();
                    return;
                }
            case 7:
                boolean zEquals = Boolean.TRUE.equals(methodCall.arguments());
                if (!zEquals) {
                    f5639v = 0;
                } else if (zEquals) {
                    f5639v = 1;
                }
                result.success(null);
                return;
            case 8:
                final String str4 = (String) methodCall.argument("path");
                final Boolean bool = (Boolean) methodCall.argument("readOnly");
                boolean z = str4 == null || str4.equals(":memory:");
                boolean z2 = (Boolean.FALSE.equals(methodCall.argument("singleInstance")) || z) ? false : true;
                if (z2) {
                    synchronized (f5637e) {
                        try {
                            if (vx5.m10768g(f5639v)) {
                                Log.d("Sqflite", "Look for " + str4 + " in " + f5635c.keySet());
                            }
                            Integer num4 = (Integer) f5635c.get(str4);
                            if (num4 != null && (zg0Var = (zg0) f5636d.get(num4)) != null) {
                                if (zg0Var.f20502i.isOpen()) {
                                    if (vx5.m10768g(f5639v)) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(zg0Var.m11986j());
                                        sb2.append("re-opened single instance ");
                                        sb2.append(zg0Var.m11989m() ? "(in transaction) " : "");
                                        sb2.append(num4);
                                        sb2.append(ServerSentEventKt.SPACE);
                                        sb2.append(str4);
                                        Log.d("Sqflite", sb2.toString());
                                    }
                                    result.success(m4052c(num4.intValue(), true, zg0Var.m11989m()));
                                    return;
                                }
                                if (vx5.m10768g(f5639v)) {
                                    Log.d("Sqflite", zg0Var.m11986j() + "single instance database of " + str4 + " not opened");
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                Object obj = f5637e;
                synchronized (obj) {
                    i = f5643z + 1;
                    f5643z = i;
                    break;
                }
                final zg0 zg0Var4 = new zg0(this.f5644a, str4, i, f5639v, z2);
                synchronized (obj) {
                    try {
                        m4054e(zg0Var4);
                        zg0Var4.f20501h = f5633A;
                        if (zg0Var4.f20497d >= 1) {
                            Log.d("Sqflite", zg0Var4.m11986j() + "opened " + i + ServerSentEventKt.SPACE + str4);
                        }
                        final boolean z3 = z;
                        final boolean z4 = z2;
                        m4053d(zg0Var4, new Runnable() { // from class: d54
                            /* JADX WARN: Code duplicated, block: B:21:0x0059 A[Catch: all -> 0x004d, Exception -> 0x00ba, TryCatch #0 {Exception -> 0x00ba, blocks: (B:19:0x0050, B:21:0x0059, B:22:0x0067), top: B:45:0x0050, outer: #2 }] */
                            /* JADX WARN: Code duplicated, block: B:22:0x0067 A[Catch: all -> 0x004d, Exception -> 0x00ba, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ba, blocks: (B:19:0x0050, B:21:0x0059, B:22:0x0067), top: B:45:0x0050, outer: #2 }] */
                            /* JADX WARN: Code duplicated, block: B:25:0x006d A[DONT_INVERT] */
                            /* JADX WARN: Code duplicated, block: B:29:0x007b A[Catch: all -> 0x0079, TryCatch #1 {all -> 0x0079, blocks: (B:26:0x006f, B:29:0x007b, B:30:0x0084), top: B:46:0x006f, outer: #2 }] */
                            /* JADX WARN: Code duplicated, block: B:33:0x0089 A[Catch: all -> 0x004d, TryCatch #2 {, blocks: (B:6:0x0018, B:8:0x0023, B:10:0x002e, B:12:0x0034, B:14:0x003a, B:15:0x004b, B:19:0x0050, B:21:0x0059, B:23:0x006a, B:24:0x006c, B:31:0x0085, B:33:0x0089, B:34:0x00ae, B:38:0x00b9, B:22:0x0067, B:40:0x00bb, B:41:0x00c3, B:26:0x006f, B:29:0x007b, B:30:0x0084), top: B:48:0x0018, inners: #0, #1 }] */
                            /* JADX WARN: Code duplicated, block: B:46:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                            /* JADX WARN: Instruction removed from duplicated block: B:33:0x0089, please report this as an issue */
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z5 = z3;
                                String str5 = str4;
                                MethodChannel.Result result2 = result;
                                Boolean bool2 = bool;
                                zg0 zg0Var5 = zg0Var4;
                                MethodCall methodCall2 = methodCall;
                                boolean z6 = z4;
                                int i6 = i;
                                synchronized (g54.f5638f) {
                                    if (z5) {
                                        if (Boolean.TRUE.equals(bool2)) {
                                            zg0Var5.f20502i = SQLiteDatabase.openDatabase(zg0Var5.f20495b, null, 1, new yg0());
                                        } else {
                                            zg0Var5.m11990n();
                                        }
                                        synchronized (g54.f5637e) {
                                            if (!z6) {
                                                g54.f5636d.put(Integer.valueOf(i6), zg0Var5);
                                                if (zg0Var5.f20497d >= 1) {
                                                    Log.d("Sqflite", zg0Var5.m11986j() + "opened " + i6 + ServerSentEventKt.SPACE + str5);
                                                }
                                                result2.success(g54.m4052c(i6, false, false));
                                                return;
                                            }
                                            g54.f5635c.put(str5, Integer.valueOf(i6));
                                            g54.f5636d.put(Integer.valueOf(i6), zg0Var5);
                                            if (zg0Var5.f20497d >= 1) {
                                                Log.d("Sqflite", zg0Var5.m11986j() + "opened " + i6 + ServerSentEventKt.SPACE + str5);
                                            }
                                            result2.success(g54.m4052c(i6, false, false));
                                            return;
                                        }
                                    }
                                    String parent = new File(str5).getParent();
                                    if (parent != null) {
                                        File file = new File(parent);
                                        if (!file.exists() && !file.mkdirs() && !file.exists()) {
                                            result2.error("sqlite_error", "open_failed " + str5, null);
                                            return;
                                        }
                                    }
                                    try {
                                        if (Boolean.TRUE.equals(bool2)) {
                                            zg0Var5.f20502i = SQLiteDatabase.openDatabase(zg0Var5.f20495b, null, 1, new yg0());
                                        } else {
                                            zg0Var5.m11990n();
                                        }
                                        synchronized (g54.f5637e) {
                                            if (!z6) {
                                                try {
                                                    g54.f5635c.put(str5, Integer.valueOf(i6));
                                                    g54.f5636d.put(Integer.valueOf(i6), zg0Var5);
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            } else {
                                                g54.f5636d.put(Integer.valueOf(i6), zg0Var5);
                                            }
                                        }
                                        if (zg0Var5.f20497d >= 1) {
                                            Log.d("Sqflite", zg0Var5.m11986j() + "opened " + i6 + ServerSentEventKt.SPACE + str5);
                                        }
                                        result2.success(g54.m4052c(i6, false, false));
                                        return;
                                    } catch (Exception e) {
                                        zg0Var5.m11987k(e, new ql2(methodCall2, result2));
                                        return;
                                    }
                                    throw th;
                                }
                            }
                        });
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
            case 9:
                zg0 zg0VarM4051b6 = m4051b(methodCall, result);
                if (zg0VarM4051b6 == null) {
                    return;
                }
                f5633A.m3615b(zg0VarM4051b6, new c54(zg0VarM4051b6, methodCall, result));
                return;
            case 10:
                String str5 = (String) methodCall.argument("cmd");
                HashMap map3 = new HashMap();
                if ("get".equals(str5)) {
                    int i6 = f5639v;
                    if (i6 > 0) {
                        map3.put("logLevel", Integer.valueOf(i6));
                    }
                    HashMap map4 = f5636d;
                    if (!map4.isEmpty()) {
                        HashMap map5 = new HashMap();
                        for (Map.Entry entry : map4.entrySet()) {
                            zg0 zg0Var5 = (zg0) entry.getValue();
                            HashMap map6 = new HashMap();
                            map6.put("path", zg0Var5.f20495b);
                            map6.put("singleInstance", Boolean.valueOf(zg0Var5.f20494a));
                            int i7 = zg0Var5.f20497d;
                            if (i7 > 0) {
                                map6.put("logLevel", Integer.valueOf(i7));
                            }
                            map5.put(((Integer) entry.getKey()).toString(), map6);
                        }
                        map3.put("databases", map5);
                    }
                }
                result.success(map3);
                return;
            case 11:
                zg0 zg0VarM4051b7 = m4051b(methodCall, result);
                if (zg0VarM4051b7 == null) {
                    return;
                }
                f5633A.m3615b(zg0VarM4051b7, new c54(methodCall, result, zg0VarM4051b7, i4));
                return;
            case 12:
                try {
                    zExists = new File((String) methodCall.argument("path")).exists();
                    break;
                } catch (Exception unused) {
                }
                result.success(Boolean.valueOf(zExists));
                return;
            case 13:
                zg0 zg0VarM4051b8 = m4051b(methodCall, result);
                if (zg0VarM4051b8 == null) {
                    return;
                }
                f5633A.m3615b(zg0VarM4051b8, new c54(methodCall, result, zg0VarM4051b8, objArr == true ? 1 : 0));
                return;
            case 14:
                result.success("Android " + Build.VERSION.RELEASE);
                return;
            case 15:
                if (f5640w == null) {
                    f5640w = this.f5644a.getDatabasePath("tekartik_sqflite.db").getParent();
                }
                result.success(f5640w);
                return;
            default:
                result.notImplemented();
                return;
        }
    }
}
