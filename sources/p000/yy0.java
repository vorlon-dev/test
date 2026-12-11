package p000;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.webkit.MimeTypeMap;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yy0 implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware {
    public static final vy0 Companion = new vy0();

    /* JADX INFO: renamed from: a */
    public ActivityPluginBinding f20137a;

    /* JADX INFO: renamed from: b */
    public uy0 f20138b;

    /* JADX INFO: renamed from: c */
    public Application f20139c;

    /* JADX INFO: renamed from: d */
    public FlutterPlugin.FlutterPluginBinding f20140d;

    /* JADX INFO: renamed from: e */
    public w62 f20141e;

    /* JADX INFO: renamed from: f */
    public wy0 f20142f;

    /* JADX INFO: renamed from: v */
    public Activity f20143v;

    /* JADX INFO: renamed from: w */
    public MethodChannel f20144w;

    /* JADX INFO: renamed from: x */
    public EventChannel f20145x;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.getClass();
        this.f20137a = activityPluginBinding;
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding = this.f20140d;
        if (flutterPluginBinding != null) {
            BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
            binaryMessenger.getClass();
            Context applicationContext = flutterPluginBinding.getApplicationContext();
            applicationContext.getClass();
            ActivityPluginBinding activityPluginBinding2 = this.f20137a;
            activityPluginBinding2.getClass();
            Activity activity = activityPluginBinding2.getActivity();
            activity.getClass();
            ActivityPluginBinding activityPluginBinding3 = this.f20137a;
            activityPluginBinding3.getClass();
            this.f20143v = activity;
            this.f20139c = (Application) applicationContext;
            this.f20138b = new uy0(activity);
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, "miguelruivo.flutter.plugins.filepicker");
            this.f20144w = methodChannel;
            methodChannel.setMethodCallHandler(this);
            uy0 uy0Var = this.f20138b;
            if (uy0Var != null) {
                EventChannel eventChannel = new EventChannel(binaryMessenger, "miguelruivo.flutter.plugins.filepickerevent");
                this.f20145x = eventChannel;
                eventChannel.setStreamHandler(new xy0(uy0Var));
                this.f20142f = new wy0(activity);
                activityPluginBinding3.addActivityResultListener(uy0Var);
                ComponentCallbacks2 activity2 = activityPluginBinding3.getActivity();
                f72 f72Var = activity2 instanceof f72 ? (f72) activity2 : null;
                w62 lifecycle = f72Var != null ? f72Var.getLifecycle() : null;
                this.f20141e = lifecycle;
                wy0 wy0Var = this.f20142f;
                if (wy0Var == null || lifecycle == null) {
                    return;
                }
                lifecycle.mo4828a(wy0Var);
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        this.f20140d = flutterPluginBinding;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding;
        uy0 uy0Var = this.f20138b;
        if (uy0Var != null && (activityPluginBinding = this.f20137a) != null) {
            activityPluginBinding.removeActivityResultListener(uy0Var);
        }
        this.f20137a = null;
        wy0 wy0Var = this.f20142f;
        if (wy0Var != null) {
            w62 w62Var = this.f20141e;
            if (w62Var != null) {
                w62Var.mo4829b(wy0Var);
            }
            Application application = this.f20139c;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(wy0Var);
            }
        }
        this.f20142f = null;
        this.f20141e = null;
        EventChannel eventChannel = this.f20145x;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
        }
        this.f20145x = null;
        uy0 uy0Var2 = this.f20138b;
        if (uy0Var2 != null) {
            uy0Var2.f17354v = null;
        }
        this.f20138b = null;
        MethodChannel methodChannel = this.f20144w;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.f20144w = null;
        this.f20143v = null;
        this.f20139c = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        this.f20140d = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        ArrayList arrayList;
        Context applicationContext;
        ContentResolver contentResolver;
        String strGuessContentTypeFromStream;
        Context applicationContext2;
        methodCall.getClass();
        result.getClass();
        if (this.f20143v == null) {
            result.error("no_activity", "file picker plugin requires a foreground activity", null);
            return;
        }
        wl2 wl2Var = new wl2(result);
        Object obj = methodCall.arguments;
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1349088399:
                    if (str.equals("custom")) {
                        ArrayList arrayList2 = (ArrayList) (map != null ? map.get("allowedExtensions") : null);
                        if (arrayList2 == null || arrayList2.isEmpty()) {
                            arrayList = new ArrayList(jd1.m6413S("*/*"));
                        } else {
                            arrayList = new ArrayList();
                            Iterator it = arrayList2.iterator();
                            it.getClass();
                            while (it.hasNext()) {
                                Object next = it.next();
                                next.getClass();
                                String str2 = (String) next;
                                Locale locale = Locale.ROOT;
                                locale.getClass();
                                String lowerCase = str2.toLowerCase(locale);
                                lowerCase.getClass();
                                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                                if (mimeTypeFromExtension == null) {
                                    Log.w("FilePickerUtils", "Custom file type '" + str2 + "' has no known mime type and will not be filtered by the system picker.");
                                } else {
                                    arrayList.add(mimeTypeFromExtension);
                                    if (lowerCase.equals("csv")) {
                                        arrayList.add("text/csv");
                                    }
                                }
                            }
                            if (arrayList.isEmpty()) {
                                Log.w("FilePickerUtils", "None of the custom file types " + arrayList2 + " have a known mime type, falling back to */*.");
                                arrayList = new ArrayList(jd1.m6413S("*/*"));
                            } else {
                                Log.d("FilePickerUtils", "Custom file types are " + arrayList2 + ". The mime types were detected as " + arrayList + ".");
                            }
                        }
                        ArrayList arrayList3 = arrayList;
                        Object obj2 = map != null ? map.get("androidSafOptions") : null;
                        HashMap map2 = obj2 instanceof HashMap ? (HashMap) obj2 : null;
                        uy0 uy0Var = this.f20138b;
                        if (uy0Var != null) {
                            qz0.m9430j(uy0Var, vy0.m10787a(Companion, str), (Boolean) (map != null ? map.get("allowMultipleSelection") : null), arrayList3, (Integer) (map != null ? map.get("compressionQuality") : null), map2, wl2Var);
                            return;
                        }
                        return;
                    }
                    break;
                case -626896565:
                    if (str.equals("releaseSafGrant")) {
                        Object obj3 = map != null ? map.get("uri") : null;
                        String str3 = obj3 instanceof String ? (String) obj3 : null;
                        if (str3 == null) {
                            wl2Var.success(null);
                            return;
                        }
                        try {
                            Uri uri = Uri.parse(str3);
                            Activity activity = this.f20143v;
                            if (activity != null && (applicationContext = activity.getApplicationContext()) != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                                contentResolver.releasePersistableUriPermission(uri, 3);
                            }
                            break;
                        } catch (SecurityException e) {
                            Log.e("FilePicker", "Failed to release SAF permission for ".concat(str3), e);
                        }
                        wl2Var.success(null);
                        return;
                    }
                    break;
                case 3522941:
                    if (str.equals("save")) {
                        vy0 vy0Var = Companion;
                        Object obj4 = map != null ? map.get("fileType") : null;
                        obj4.getClass();
                        String strM10787a = vy0.m10787a(vy0Var, (String) obj4);
                        String str4 = (String) (map != null ? map.get("initialDirectory") : null);
                        byte[] bArr = (byte[]) (map != null ? map.get("bytes") : null);
                        String strValueOf = String.valueOf(map != null ? map.get("fileName") : null);
                        if (strValueOf.length() > 0 && !o74.m7975V0(strValueOf, ".", false)) {
                            if (bArr == null || bArr.length == 0) {
                                strGuessContentTypeFromStream = null;
                            } else {
                                try {
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                    try {
                                        strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(byteArrayInputStream);
                                        byteArrayInputStream.close();
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            AbstractC3062yw.m11776e(byteArrayInputStream, th);
                                            throw th2;
                                        }
                                    }
                                } catch (IOException unused) {
                                    strGuessContentTypeFromStream = null;
                                }
                            }
                            if (strGuessContentTypeFromStream == null) {
                                strGuessContentTypeFromStream = "application/octet-stream";
                            }
                            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(strGuessContentTypeFromStream);
                            if (extensionFromMimeType == null) {
                                extensionFromMimeType = o74.m7968A1(strGuessContentTypeFromStream, "/", strGuessContentTypeFromStream);
                            }
                            strValueOf = ba0.m1375n(strValueOf, ".", extensionFromMimeType);
                        }
                        uy0 uy0Var2 = this.f20138b;
                        if (uy0Var2 != null) {
                            if (uy0Var2.f17349b != null) {
                                uy0.Companion.getClass();
                                wl2Var.error("already_active", "File picker is already active", null);
                                return;
                            }
                            uy0Var2.f17349b = wl2Var;
                            Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                            intent.addCategory("android.intent.category.OPENABLE");
                            if (strValueOf.length() != 0) {
                                intent.putExtra("android.intent.extra.TITLE", strValueOf);
                            }
                            uy0Var2.f17355w = bArr;
                            uy0Var2.f17356x = strValueOf;
                            if (!"dir".equals(strM10787a)) {
                                try {
                                    intent.setType(qz0.m9427g(strValueOf, bArr));
                                    uy0Var2.f17357y = intent.getType();
                                } catch (Throwable th3) {
                                    intent.setType("*/*");
                                    uy0Var2.f17357y = intent.getType();
                                    Log.e("FilePickerDelegate", "Failed to detect mime type. " + th3);
                                }
                            }
                            if (str4 != null && str4.length() != 0 && Build.VERSION.SDK_INT >= 26) {
                                intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str4));
                            }
                            try {
                                uy0Var2.f17348a.startActivityForResult(intent, 20305);
                                return;
                            } catch (ActivityNotFoundException e2) {
                                Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.", e2);
                                uy0Var2.m10533b("explorer_not_found", "Can't find a valid activity to handle the request. Make sure you have a file explorer installed.");
                                return;
                            }
                        }
                        return;
                    }
                    break;
                case 94746189:
                    if (str.equals("clear")) {
                        Activity activity2 = this.f20143v;
                        if (activity2 != null && (applicationContext2 = activity2.getApplicationContext()) != null) {
                            try {
                                qz0.m9429i(new File(applicationContext2.getCacheDir().toString() + "/file_picker/"));
                            } catch (Exception e3) {
                                Log.e("FilePickerUtils", "There was an error while clearing cached files: " + e3);
                            }
                            break;
                        }
                        wl2Var.success(null);
                        return;
                    }
                    break;
                case 96248138:
                    if (str.equals("retrieveLostData")) {
                        Activity activity3 = this.f20143v;
                        Context applicationContext3 = activity3 != null ? activity3.getApplicationContext() : null;
                        if (applicationContext3 == null) {
                            wl2Var.success(null);
                            return;
                        }
                        synchronized (ze2.f20459a) {
                            try {
                                if (ze2.f20460b) {
                                    ze2.f20461c = wl2Var;
                                } else {
                                    wl2Var.success(ze2.m11971d(applicationContext3));
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                        return;
                    }
                    break;
            }
        }
        vy0 vy0Var2 = Companion;
        str.getClass();
        String strM10787a2 = vy0.m10787a(vy0Var2, str);
        if (strM10787a2 == null) {
            wl2Var.notImplemented();
            return;
        }
        Object obj5 = map != null ? map.get("androidSafOptions") : null;
        HashMap map3 = obj5 instanceof HashMap ? (HashMap) obj5 : null;
        uy0 uy0Var3 = this.f20138b;
        if (uy0Var3 != null) {
            qz0.m9430j(uy0Var3, strM10787a2, (Boolean) (map != null ? map.get("allowMultipleSelection") : null), new ArrayList(), (Integer) (map != null ? map.get("compressionQuality") : null), map3, wl2Var);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        activityPluginBinding.getClass();
        onAttachedToActivity(activityPluginBinding);
    }
}
